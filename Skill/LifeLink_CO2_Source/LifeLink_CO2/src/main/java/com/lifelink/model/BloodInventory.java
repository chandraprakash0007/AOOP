package com.lifelink.model;
import java.util.*;
public final class BloodInventory {
 private final List<BloodUnit> units=new ArrayList<>();
 public synchronized void addUnit(BloodUnit u){units.add(Objects.requireNonNull(u));}
 public synchronized List<BloodUnit> getUnits(){return List.copyOf(units);}
}
