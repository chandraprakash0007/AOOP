package com.lifelink.domain;

import com.lifelink.allocation.BloodAllocator;
import com.lifelink.allocation.BloodReservation;
import com.lifelink.domain.events.BloodRequestPlaced;
import com.lifelink.domain.events.BloodStockReserved;
import com.lifelink.domain.ports.BloodRequestRepository;
import com.lifelink.domain.ports.DomainEvents;
import com.lifelink.model.*;
import java.time.Clock;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * Application/domain use-case service. Depends on abstractions, not JDBC, SMS,
 * payment vendors, web frameworks or other infrastructure details.
 */
public final class BloodRequestService {
    private final BloodAllocator allocator;
    private final BloodRequestRepository requests;
    private final DomainEvents events;
    private final Clock clock;

    public BloodRequestService(BloodAllocator allocator,
                               BloodRequestRepository requests,
                               DomainEvents events,
                               Clock clock) {
        this.allocator = Objects.requireNonNull(allocator);
        this.requests = Objects.requireNonNull(requests);
        this.events = Objects.requireNonNull(events);
        this.clock = Objects.requireNonNull(clock);
    }

    /**
     * Places a hospital request and reserves compatible available stock.
     * Event publication is best-effort: a subscriber failure must not undo
     * an already persisted request or make the caller believe it failed.
     */
    public BloodRequest placeRequest(HospitalStaff staff, BloodGroup group,
                                     int quantity, boolean urgent) {
        Objects.requireNonNull(staff, "Hospital staff is required");
        Objects.requireNonNull(group, "Blood group is required");
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive");

        RequestId id = new RequestId("REQ-" + UUID.randomUUID());
        BloodRequest request = new BloodRequest(id, staff, group, quantity, urgent);

        // Allocate first. If allocation fails, no request is persisted.
        BloodReservation reservation = allocator.allocate(request);
        requests.save(request);

        Instant now = clock.instant();
        publishSafely(new BloodRequestPlaced(id, group, quantity, now));
        publishSafely(new BloodStockReserved(id, reservation.bloodUnit().getId(),
                                             reservation.quantity(), now));
        return request;
    }

    private void publishSafely(Object event) {
        try {
            events.publish(event);
        } catch (RuntimeException ignored) {
            // Notification/event subscriber outages must not break core booking.
            // Production adapters should log and retry asynchronously.
        }
    }
}
