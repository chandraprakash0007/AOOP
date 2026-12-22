package com.lifelink.model;
import java.util.Objects;
public abstract class User {
 private final String id; private String name,email; private String password;
 protected User(String id,String name,String email,String password) {
  this.id=valid(id,"id"); this.name=valid(name,"name"); this.email=valid(email,"email"); this.password=valid(password,"password");
 }
 private static String valid(String s,String f) { Objects.requireNonNull(s,f); s=s.trim(); if(s.isBlank()) throw new IllegalArgumentException(f+" blank"); return s; }
 public String getId(){return id;} public String getName(){return name;} public String getEmail(){return email;}
 public void updateName(String n){name=valid(n,"name");} public void updateEmail(String e){email=valid(e,"email");}
 public abstract String getRole();
}
