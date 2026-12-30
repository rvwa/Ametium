package com.ametium;

public record NametagPart() {
   private final String JC;
   private final int e7;

   NametagPart(String var1, int var2) {
      this.JC = var1;
      this.e7 = var2;
   }

   public int E7() {
      return this.e7;
   }
}
