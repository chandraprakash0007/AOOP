package com.lifelink.model;
import java.time.LocalDate;
public final class PlasmaUnit extends BloodUnit {
 public PlasmaUnit(BloodUnitId id,BloodGroup g,int q,LocalDate d){super(id,g,q,d);}
 public int getShelfLifeDays(){return 365;}
}
