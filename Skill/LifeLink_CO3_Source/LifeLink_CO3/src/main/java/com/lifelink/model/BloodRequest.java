package com.lifelink.model;
import java.util.Objects;
public final class BloodRequest {
 private final RequestId id; private final HospitalStaff requestedBy; private final BloodGroup bloodGroup; private final int unitsNeeded; private final boolean urgent;
 public BloodRequest(RequestId id,HospitalStaff by,BloodGroup group,int units,boolean urgent) {
  this.id=Objects.requireNonNull(id); this.requestedBy=Objects.requireNonNull(by); this.bloodGroup=Objects.requireNonNull(group);
  if(units<=0) throw new IllegalArgumentException("Units needed must be positive"); this.unitsNeeded=units; this.urgent=urgent;
 }
 public RequestId getId(){return id;} public HospitalStaff getRequestedBy(){return requestedBy;}
 public BloodGroup getBloodGroup(){return bloodGroup;} public int getUnitsNeeded(){return unitsNeeded;} public boolean isUrgent(){return urgent;}
}
