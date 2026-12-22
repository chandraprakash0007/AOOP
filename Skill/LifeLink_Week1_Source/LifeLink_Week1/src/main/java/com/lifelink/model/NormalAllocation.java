package com.lifelink.model;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public final class NormalAllocation implements AllocationStrategy {
    @Override
    public Optional<BloodUnit> pick(BloodGroup requestedGroup, List<BloodUnit> units, LocalDate date) {
        return units.stream()
                .filter(u -> u.getBloodGroup().canDonateTo(requestedGroup))
                .filter(u -> u.getQuantity() > 0 && !u.isExpiredOn(date))
                // FEFO: choose the compatible unit whose expiry date comes first.
                .min(Comparator.comparing(
                        u -> u.getCollectedOn().plusDays(u.getShelfLifeDays())));
    }
}
