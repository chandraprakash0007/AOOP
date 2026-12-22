package com.lifelink.model;
public final class HospitalStaff extends User {
 private final String hospitalName;
 public HospitalStaff(String id,String name,String email,String password,String hospitalName) {
  super(id,name,email,password);
  if(hospitalName==null || hospitalName.isBlank()) throw new IllegalArgumentException("Hospital name blank");
  this.hospitalName=hospitalName.trim();
 }
 public String getHospitalName(){return hospitalName;}
 public String getRole(){return "HOSPITAL_STAFF";}
}
