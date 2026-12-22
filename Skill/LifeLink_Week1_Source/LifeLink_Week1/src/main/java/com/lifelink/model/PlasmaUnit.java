package com.lifelink.model;

import java.time.LocalDate;

public final class PlasmaUnit extends BloodUnit {
    public PlasmaUnit(BloodUnitId id, BloodGroup group, int quantity, LocalDate collectedOn) {
        super(id, group, quantity, collectedOn);
    }
    @Override public int getShelfLifeDays() { return 365; }
    @Override public String getComponentType() { return "PLASMA"; }
}
