package com.lifelink.domain;

import com.lifelink.allocation.*;
import com.lifelink.infra.events.FailingDomainEvents;
import com.lifelink.infra.memory.InMemoryBloodRequestRepository;
import com.lifelink.model.*;
import org.junit.jupiter.api.Test;
import java.time.*;
import static org.junit.jupiter.api.Assertions.*;

class BloodRequestServiceTest {
    private static final LocalDate DAY = LocalDate.of(2026, 3, 1);
    private static final Clock FIXED = Clock.fixed(
            Instant.parse("2026-03-01T10:00:00Z"), ZoneOffset.UTC);

    private HospitalStaff staff() {
        return new HospitalStaff("H1", "Staff", "staff@test.in", "demo", "City Hospital");
    }
    private BloodInventory inventory() {
        BloodInventory i = new BloodInventory();
        i.addUnit(new WholeBloodUnit(new BloodUnitId("WB1"),
                BloodGroup.O_NEGATIVE, 5, DAY.minusDays(1)));
        return i;
    }

    @Test void placesRequestReservesStockAndPersistsIt() {
        BloodInventory i = inventory();
        var repo = new InMemoryBloodRequestRepository();
        var service = new BloodRequestService(
                new NearestExpiryAllocator(i, DAY), repo, event -> {}, FIXED);
        BloodRequest request = service.placeRequest(staff(), BloodGroup.O_NEGATIVE, 2, true);
        assertTrue(repo.byId(request.getId()).isPresent());
        assertEquals(3, i.getUnits().get(0).getQuantity());
    }

    @Test void failingNotifierDoesNotFailTheRequest() {
        BloodInventory i = inventory();
        var repo = new InMemoryBloodRequestRepository();
        var service = new BloodRequestService(
                new NearestExpiryAllocator(i, DAY), repo, new FailingDomainEvents(), FIXED);
        assertDoesNotThrow(() -> {
            BloodRequest r = service.placeRequest(staff(), BloodGroup.O_NEGATIVE, 1, false);
            assertTrue(repo.byId(r.getId()).isPresent());
        });
    }

    @Test void insufficientStockDoesNotPersistARequest() {
        var repo = new InMemoryBloodRequestRepository();
        var service = new BloodRequestService(
                new NearestExpiryAllocator(new BloodInventory(), DAY), repo, event -> {}, FIXED);
        assertThrows(NoBloodAvailable.class,
                () -> service.placeRequest(staff(), BloodGroup.O_NEGATIVE, 1, false));
    }
}
