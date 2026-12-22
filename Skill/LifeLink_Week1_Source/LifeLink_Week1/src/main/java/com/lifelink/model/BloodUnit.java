package com.lifelink.model;

import java.time.LocalDate;
import java.util.Objects;

public abstract class BloodUnit {
    private final BloodUnitId id;
    private final BloodGroup bloodGroup;
    private int quantity;
    private final LocalDate collectedOn;

    protected BloodUnit(BloodUnitId id, BloodGroup bloodGroup,
                        int quantity, LocalDate collectedOn) {
        this.id = Objects.requireNonNull(id);
        this.bloodGroup = Objects.requireNonNull(bloodGroup);
        if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be negative");
        this.quantity = quantity;
        this.collectedOn = Objects.requireNonNull(collectedOn);
    }

    public BloodUnitId getId() { return id; }
    public BloodGroup getBloodGroup() { return bloodGroup; }
    public int getQuantity() { return quantity; }
    public LocalDate getCollectedOn() { return collectedOn; }

    public boolean isExpiredOn(LocalDate date) {
        Objects.requireNonNull(date);
        return date.isAfter(collectedOn.plusDays(getShelfLifeDays()));
    }

    public void add(int units) {
        if (units <= 0) throw new IllegalArgumentException("Added quantity must be positive");
        quantity = Math.addExact(quantity, units);
    }

    public void issue(int units) {
        if (units <= 0) throw new IllegalArgumentException("Issue quantity must be positive");
        if (units > quantity) throw new InsufficientStockException("Not enough blood stock");
        quantity -= units;
    }

    public abstract int getShelfLifeDays();
    public abstract String getComponentType();
}
