package com.ametium;

public record GlyphInfo() {
   private final int jg;
   private final int jW;
   private final int jP;
   private final int jN;

   GlyphInfo(int var1, int var2, int var3, int var4) {
      this.jg = var1;
      this.jW = var2;
      this.jP = var3;
      this.jN = var4;
   }
}
