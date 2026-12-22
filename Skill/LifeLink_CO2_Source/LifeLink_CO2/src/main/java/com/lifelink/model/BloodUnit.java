package com.lifelink.model;
import java.time.LocalDate; import java.util.Objects;
public abstract class BloodUnit {
 private final BloodUnitId id; private final BloodGroup bloodGroup; private int quantity; private final LocalDate collectedOn;
 protected BloodUnit(BloodUnitId id,BloodGroup group,int quantity,LocalDate date) {
  this.id=Objects.requireNonNull(id); this.bloodGroup=Objects.requireNonNull(group); this.collectedOn=Objects.requireNonNull(date);
  if(quantity<0) throw new IllegalArgumentException("Negative quantity"); this.quantity=quantity;
 }
 public BloodUnitId getId(){return id;} public BloodGroup getBloodGroup(){return bloodGroup;}
 public synchronized int getQuantity(){return quantity;} public LocalDate getCollectedOn(){return collectedOn;}
 public boolean isExpiredOn(LocalDate date){return date.isAfter(collectedOn.plusDays(getShelfLifeDays()));}
 public synchronized void add(int n){if(n<=0) throw new IllegalArgumentException("Quantity must be positive"); quantity=Math.addExact(quantity,n);}
 public synchronized void issue(int n){if(n<=0) throw new IllegalArgumentException("Quantity must be positive"); if(n>quantity) throw new IllegalStateException("Insufficient stock"); quantity-=n;}
 public abstract int getShelfLifeDays();
}
