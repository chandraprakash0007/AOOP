package com.lifelink.allocation;
import com.lifelink.model.BloodUnit; import java.util.Objects;
public record BloodReservation(BloodUnit bloodUnit,int quantity) {
 public BloodReservation { Objects.requireNonNull(bloodUnit); if(quantity<=0) throw new IllegalArgumentException("Quantity must be positive"); }
}
