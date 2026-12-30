package com.ametium;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.network.chat.Component;

public record VanillaNametagRenderer() implements NametagTextRenderer {
   private static final long f = -8049330434281045776L;

   @Override
   public float W(String var1, float var2) {
      return Module.K.font.width(var1);
   }

   @Override
   public float L() {
      return 9.0F;
   }

   @Override
   public void z(SubmitNodeStorage var1, PoseStack var2, String var3, float var4, float var5, int var6, float var7) {
      if (!var3.isEmpty()) {
         var1.submitText(var2, var4, var5, Component.literal(var3).getVisualOrderText(), true, DisplayMode.SEE_THROUGH, (int)f, var6, 0, 0);
      }
   }
}
