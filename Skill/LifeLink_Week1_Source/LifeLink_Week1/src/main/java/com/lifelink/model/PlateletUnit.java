package com.lifelink.model;

import java.time.LocalDate;

public final class PlateletUnit extends BloodUnit {
    public PlateletUnit(BloodUnitId id, BloodGroup group, int quantity, LocalDate collectedOn) {
        super(id, group, quantity, collectedOn);
    }
    @Override public int getShelfLifeDays() { return 5; }
    @Override public String getComponentType() { return "PLATELETS"; }
}
