package com.ametium;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeStorage;

public interface NametagTextRenderer {
   float W(String var1, float var2);

   float L();

   void z(SubmitNodeStorage var1, PoseStack var2, String var3, float var4, float var5, int var6, float var7);

   static NametagTextRenderer v() {
      CustomFont var0 = AmetiumFonts.w();
      return (NametagTextRenderer)(var0 != null ? new CustomFontNametagRenderer(var0) : new VanillaNametagRenderer());
   }

   static int p(int var0) {
      return var0 & 0xFF000000 | (var0 & 16579836) >> 2;
   }
}
