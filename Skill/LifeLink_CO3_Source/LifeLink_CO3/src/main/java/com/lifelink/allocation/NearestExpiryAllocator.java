package com.lifelink.allocation;
import com.lifelink.model.*; import java.time.LocalDate; import java.util.*;
/** FEFO: first-expiring eligible blood unit is selected first. */
public final class NearestExpiryAllocator extends AbstractBloodAllocator {
 public NearestExpiryAllocator(BloodInventory i,LocalDate d){super(i,d);}
 protected BloodUnit choose(BloodRequest r,List<BloodUnit> xs){return xs.stream().min(Comparator.comparing(u->u.getCollectedOn().plusDays(u.getShelfLifeDays()))).orElse(null);}
}
