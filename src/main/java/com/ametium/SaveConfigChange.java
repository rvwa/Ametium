package com.ametium;

public record SaveConfigChange(String y, String d, String c) implements ConfigChange {


   public String C() {
      return this.c;
   }
}
