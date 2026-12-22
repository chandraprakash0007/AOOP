package com.lifelink.model;
public enum BloodGroup {
 O_NEGATIVE, O_POSITIVE, A_NEGATIVE, A_POSITIVE, B_NEGATIVE, B_POSITIVE, AB_NEGATIVE, AB_POSITIVE;
 public boolean canDonateTo(BloodGroup r) {
  return switch(this) {
   case O_NEGATIVE -> true;
   case O_POSITIVE -> r==O_POSITIVE || r==A_POSITIVE || r==B_POSITIVE || r==AB_POSITIVE;
   case A_NEGATIVE -> r==A_NEGATIVE || r==A_POSITIVE || r==AB_NEGATIVE || r==AB_POSITIVE;
   case A_POSITIVE -> r==A_POSITIVE || r==AB_POSITIVE;
   case B_NEGATIVE -> r==B_NEGATIVE || r==B_POSITIVE || r==AB_NEGATIVE || r==AB_POSITIVE;
   case B_POSITIVE -> r==B_POSITIVE || r==AB_POSITIVE;
   case AB_NEGATIVE -> r==AB_NEGATIVE || r==AB_POSITIVE;
   case AB_POSITIVE -> r==AB_POSITIVE;
  };
 }
}
