package com.ametium;

public non-sealed record DeleteConfigChange() implements ConfigChange {
   private final String m;
   private final String l;

   public DeleteConfigChange(String var1, String var2) {
      this.m = var1;
      this.l = var2;
   }

   public String M() {
      return this.m;
   }
}
