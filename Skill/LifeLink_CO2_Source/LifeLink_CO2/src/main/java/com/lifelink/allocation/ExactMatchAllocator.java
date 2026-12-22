package com.lifelink.allocation;
import com.lifelink.model.*; import java.time.LocalDate; import java.util.*;
/** Exact requested blood group first; compatible blood groups are fallback choices. */
public final class ExactMatchAllocator extends AbstractBloodAllocator {
 public ExactMatchAllocator(BloodInventory i,LocalDate d){super(i,d);}
 protected BloodUnit choose(BloodRequest r,List<BloodUnit> xs){return xs.stream().min(Comparator.comparing((BloodUnit u)->u.getBloodGroup()!=r.getBloodGroup()).thenComparing(u->u.getCollectedOn().plusDays(u.getShelfLifeDays()))).orElse(null);}
}
