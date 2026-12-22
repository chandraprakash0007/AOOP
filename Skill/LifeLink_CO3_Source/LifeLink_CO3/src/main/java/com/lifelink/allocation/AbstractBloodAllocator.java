package com.lifelink.allocation;
import com.lifelink.model.*; import java.time.LocalDate; import java.util.*;
public abstract class AbstractBloodAllocator implements BloodAllocator {
 private final BloodInventory inventory; private final LocalDate date;
 private final Set<BloodReservation> owned=Collections.newSetFromMap(new IdentityHashMap<>());
 private final Set<BloodReservation> released=Collections.newSetFromMap(new IdentityHashMap<>());
 protected AbstractBloodAllocator(BloodInventory i,LocalDate d){inventory=Objects.requireNonNull(i);date=Objects.requireNonNull(d);}
 protected abstract BloodUnit choose(BloodRequest r,List<BloodUnit> eligible);
 @Override public final synchronized BloodReservation allocate(BloodRequest r) {
  Objects.requireNonNull(r,"Request cannot be null");
  List<BloodUnit> eligible=inventory.getUnits().stream()
   .filter(u->u.getBloodGroup().canDonateTo(r.getBloodGroup()))
   .filter(u->!u.isExpiredOn(date) && u.getQuantity()>=r.getUnitsNeeded()).toList();
  BloodUnit chosen=choose(r,eligible);
  if(chosen==null) throw new NoBloodAvailable("No compatible, unexpired unit has enough stock");
  synchronized(chosen) {
   if(chosen.isExpiredOn(date) || !chosen.getBloodGroup().canDonateTo(r.getBloodGroup()) || chosen.getQuantity()<r.getUnitsNeeded())
    throw new NoBloodAvailable("Stock changed before reservation");
   chosen.issue(r.getUnitsNeeded());
  }
  BloodReservation token=new BloodReservation(chosen,r.getUnitsNeeded()); owned.add(token); return token;
 }
 @Override public final synchronized void release(BloodReservation r) {
  Objects.requireNonNull(r,"Reservation cannot be null");
  if(!owned.contains(r)) throw new IllegalArgumentException("Foreign reservation");
  if(released.contains(r)) return;
  r.bloodUnit().add(r.quantity()); released.add(r);
 }
}
