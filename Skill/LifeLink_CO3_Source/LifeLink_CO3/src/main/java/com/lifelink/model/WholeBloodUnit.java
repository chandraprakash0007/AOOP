package com.lifelink.model;
import java.time.LocalDate;
public final class WholeBloodUnit extends BloodUnit {
 public WholeBloodUnit(BloodUnitId id,BloodGroup g,int q,LocalDate d){super(id,g,q,d);}
 public int getShelfLifeDays(){return 35;}
}
