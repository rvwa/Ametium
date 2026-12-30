package com.ametium;

public non-sealed record SaveConfigChange() implements ConfigChange {
   private final String y;
   private final String d;
   private final String c;

   public SaveConfigChange(String var1, String var2, String var3) {
      this.y = var1;
      this.d = var2;
      this.c = var3;
   }

   public String C() {
      return this.c;
   }
}
