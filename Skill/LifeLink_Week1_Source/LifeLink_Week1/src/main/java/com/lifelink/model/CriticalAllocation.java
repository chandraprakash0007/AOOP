package com.lifelink.model;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public final class CriticalAllocation implements AllocationStrategy {
    @Override
    public Optional<BloodUnit> pick(BloodGroup requestedGroup, List<BloodUnit> units, LocalDate date) {
        return units.stream()
                .filter(u -> u.getBloodGroup() == requestedGroup)
                .filter(u -> u.getQuantity() > 0 && !u.isExpiredOn(date))
                .min(Comparator.comparing(BloodUnit::getCollectedOn));
    }
}
