package com.ametium;

public record RenameConfigChange(String e, String v, String o, String p) implements ConfigChange {


   public String E() {
      return this.e;
   }

   public String V() {
      return this.v;
   }

   public String O() {
      return this.o;
   }
}
