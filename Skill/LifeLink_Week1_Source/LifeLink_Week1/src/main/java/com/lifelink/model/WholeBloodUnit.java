package com.lifelink.model;

import java.time.LocalDate;

public final class WholeBloodUnit extends BloodUnit {
    public WholeBloodUnit(BloodUnitId id, BloodGroup group, int quantity, LocalDate collectedOn) {
        super(id, group, quantity, collectedOn);
    }
    @Override public int getShelfLifeDays() { return 35; }
    @Override public String getComponentType() { return "WHOLE_BLOOD"; }
}
