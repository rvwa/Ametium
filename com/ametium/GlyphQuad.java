package com.ametium;

public record GlyphQuad() {
   private final float c2;
   private final float cx;
   private final float co;
   private final float c0;
   private final float cg;
   private final float c8;
   private final float ct;
   private final float ce;
   private final int dL;

   GlyphQuad(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      this.c2 = var1;
      this.cx = var2;
      this.co = var3;
      this.c0 = var4;
      this.cg = var5;
      this.c8 = var6;
      this.ct = var7;
      this.ce = var8;
      this.dL = var9;
   }
}
