package com.lifelink.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class BloodInventory {
    private final List<BloodUnit> units = new ArrayList<>();

    public void addUnit(BloodUnit unit) {
        units.add(Objects.requireNonNull(unit));
    }

    public List<BloodUnit> getUnits() {
        return List.copyOf(units);
    }

    public int totalAvailable(BloodGroup group, LocalDate date) {
        Objects.requireNonNull(group);
        Objects.requireNonNull(date);
        return units.stream()
                .filter(u -> u.getBloodGroup() == group && !u.isExpiredOn(date))
                .mapToInt(BloodUnit::getQuantity)
                .sum();
    }

    public void issue(BloodUnitId id, int quantity, LocalDate date) {
        BloodUnit unit = units.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Blood unit not found: " + id));

        if (unit.isExpiredOn(date)) {
            throw new IllegalStateException("Cannot issue an expired blood unit");
        }
        unit.issue(quantity);
    }
}
