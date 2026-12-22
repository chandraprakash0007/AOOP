package com.lifelink.model;

public enum BloodGroup {
    O_NEGATIVE, O_POSITIVE, A_NEGATIVE, A_POSITIVE,
    B_NEGATIVE, B_POSITIVE, AB_NEGATIVE, AB_POSITIVE;

    // Red-cell donation compatibility.
    public boolean canDonateTo(BloodGroup recipient) {
        return switch (this) {
            case O_NEGATIVE -> true;
            case O_POSITIVE -> recipient == O_POSITIVE || recipient == A_POSITIVE
                    || recipient == B_POSITIVE || recipient == AB_POSITIVE;
            case A_NEGATIVE -> recipient == A_NEGATIVE || recipient == A_POSITIVE
                    || recipient == AB_NEGATIVE || recipient == AB_POSITIVE;
            case A_POSITIVE -> recipient == A_POSITIVE || recipient == AB_POSITIVE;
            case B_NEGATIVE -> recipient == B_NEGATIVE || recipient == B_POSITIVE
                    || recipient == AB_NEGATIVE || recipient == AB_POSITIVE;
            case B_POSITIVE -> recipient == B_POSITIVE || recipient == AB_POSITIVE;
            case AB_NEGATIVE -> recipient == AB_NEGATIVE || recipient == AB_POSITIVE;
            case AB_POSITIVE -> recipient == AB_POSITIVE;
        };
    }
}
