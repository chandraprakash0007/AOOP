package com.lifelink.model;

import java.util.Objects;

public record BloodUnitId(String value) {
    public BloodUnitId {
        Objects.requireNonNull(value, "Blood unit ID cannot be null");
        value = value.trim();
        if (value.isBlank()) throw new IllegalArgumentException("Blood unit ID cannot be blank");
    }
}
