package com.lifelink;

import com.lifelink.allocation.*;
import com.lifelink.domain.BloodRequestService;
import com.lifelink.domain.ports.BloodRequestRepository;
import com.lifelink.infra.events.ConsoleDomainEvents;
import com.lifelink.infra.memory.InMemoryBloodRequestRepository;
import com.lifelink.model.*;
import java.time.Clock;
import java.time.LocalDate;

/**
 * Composition root: the only place that wires concrete implementations.
 * Replace the in-memory adapters here with JDBC/REST/message-broker adapters
 * without changing the domain service.
 */
public final class CompositionRoot {
    private CompositionRoot() {}
    public static void main(String[] args) {
        BloodInventory inventory = new BloodInventory();
        LocalDate today = LocalDate.now();
        inventory.addUnit(new WholeBloodUnit(new BloodUnitId("WB-O-001"),
                BloodGroup.O_NEGATIVE, 5, today.minusDays(2)));

        BloodAllocator allocator = new NearestExpiryAllocator(inventory, today);
        BloodRequestRepository repository = new InMemoryBloodRequestRepository();
        BloodRequestService service = new BloodRequestService(
                allocator, repository, new ConsoleDomainEvents(), Clock.systemUTC());

        HospitalStaff staff = new HospitalStaff("H-01", "Demo Hospital Staff",
                "staff@hospital.test", "demo-password", "City Hospital");
        BloodRequest request = service.placeRequest(
                staff, BloodGroup.O_NEGATIVE, 2, true);
        System.out.println("Request placed: " + request.getId().value());
        System.out.println("Remaining O-negative stock: "
                + inventory.getUnits().get(0).getQuantity());
    }
}
