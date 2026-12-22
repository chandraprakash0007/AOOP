package com.lifelink.model;

import java.util.Objects;

public record DonorId(String value) {
    public DonorId {
        Objects.requireNonNull(value, "Donor ID cannot be null");
        value = value.trim();
        if (value.isBlank()) throw new IllegalArgumentException("Donor ID cannot be blank");
    }
}
