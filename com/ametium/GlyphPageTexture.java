package com.ametium;

import java.util.Map;
import net.minecraft.resources.Identifier;

public record GlyphPageTexture() {
   private final Identifier fk;
   private final int i4;
   private final int iq;
   private final int il;
   private final Map g0;

   GlyphPageTexture(Identifier var1, int var2, int var3, int var4, Map var5) {
      this.fk = var1;
      this.i4 = var2;
      this.iq = var3;
      this.il = var4;
      this.g0 = var5;
   }

   public Map G0() {
      return this.g0;
   }
}
