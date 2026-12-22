package com.lifelink.model;
import java.util.Objects;
public record RequestId(String value) {
 public RequestId { Objects.requireNonNull(value); value=value.trim(); if(value.isBlank()) throw new IllegalArgumentException("Blank request ID"); }
}
