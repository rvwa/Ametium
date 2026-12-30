package com.ametium;

import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

public class GlyphCache {
   private final Font Q;
   private final float W;
   private final List F = new ArrayList();
   private static final long b = -5669147420999548672L;

   GlyphCache(Font var1, float var2) {
      this.Q = var1;
      this.W = var2;
   }

   GlyphInfo n(char var1) {
      return this.A(var1).Y(var1);
   }

   GlyphPage A(char var1) {
      AmetiumFonts.I();

      for (GlyphPage var6 : this.F) {
         if (var6.T(var1)) {
            return var6;
         }
      }

      GlyphPage var7 = new GlyphPage((char)(var1 - var1 % (int)b), this.Q);
      this.F.add(var7);
      return var7;
   }
}
