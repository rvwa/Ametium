package com.ametium;

public record DeleteConfigChange(String m, String l) implements ConfigChange {


   public String M() {
      return this.m;
   }
}
