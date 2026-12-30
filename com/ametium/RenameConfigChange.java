package com.ametium;

public non-sealed record RenameConfigChange() implements ConfigChange {
   private final String e;
   private final String v;
   private final String o;
   private final String p;

   public RenameConfigChange(String var1, String var2, String var3, String var4) {
      this.e = var1;
      this.v = var2;
      this.o = var3;
      this.p = var4;
   }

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
