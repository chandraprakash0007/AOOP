package com.lifelink.allocation;
import com.lifelink.model.*; import java.time.LocalDate; import java.util.*;
/** Selects the eligible unit with the largest remaining quantity; expiry breaks ties. */
public final class StockBalancingAllocator extends AbstractBloodAllocator {
 public StockBalancingAllocator(BloodInventory i,LocalDate d){super(i,d);}
 protected BloodUnit choose(BloodRequest r,List<BloodUnit> xs){return xs.stream().max(Comparator.comparingInt(BloodUnit::getQuantity).thenComparing(u->u.getCollectedOn().plusDays(u.getShelfLifeDays()),Comparator.reverseOrder())).orElse(null);}
}
