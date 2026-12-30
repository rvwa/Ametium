package com.ametium;

public record EffectEntry() {
   private final String q_;
   private final String qn;
   private final int aH;
   private final int a7;

   private EffectEntry(String var1, String var2, int var3, int var4) {
      this.q_ = var1;
      this.qn = var2;
      this.aH = var3;
      this.a7 = var4;
   }
}
