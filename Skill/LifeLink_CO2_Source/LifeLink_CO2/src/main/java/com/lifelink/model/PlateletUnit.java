package com.lifelink.model;
import java.time.LocalDate;
public final class PlateletUnit extends BloodUnit {
 public PlateletUnit(BloodUnitId id,BloodGroup g,int q,LocalDate d){super(id,g,q,d);}
 public int getShelfLifeDays(){return 5;}
}
