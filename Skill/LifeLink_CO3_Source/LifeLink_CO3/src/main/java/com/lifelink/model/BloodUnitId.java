package com.lifelink.model;
import java.util.Objects;
public record BloodUnitId(String value) {
 public BloodUnitId { Objects.requireNonNull(value); value=value.trim(); if(value.isBlank()) throw new IllegalArgumentException("Blank blood unit ID"); }
}
