package com.lifelink.model;

import java.util.Objects;

public record DonorRegistration(String value) {
    public DonorRegistration {
        Objects.requireNonNull(value, "Registration number cannot be null");
        value = value.trim().toUpperCase();
        if (!value.matches("DON-[A-Z0-9]{4,12}")) {
            throw new IllegalArgumentException(
                    "Registration must look like DON-AB1234");
        }
    }
}
