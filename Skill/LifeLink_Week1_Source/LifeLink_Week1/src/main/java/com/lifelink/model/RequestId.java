package com.lifelink.model;

import java.util.Objects;

public record RequestId(String value) {
    public RequestId {
        Objects.requireNonNull(value, "Request ID cannot be null");
        value = value.trim();
        if (value.isBlank()) throw new IllegalArgumentException("Request ID cannot be blank");
    }
}
