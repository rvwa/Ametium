package com.ametium;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public class HudBackground {
   private final BooleanSetting g;
   private final ColorSetting H;

   HudBackground(HudElement var1, boolean var2, int var3) {
      this.g = (BooleanSetting)var1.N(new BooleanSetting("Background", var2));
      this.H = (ColorSetting)var1.N(new ColorSetting("Background Color", var3));
      this.H.m(this.g::v);
   }

   void q(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
      if (this.g.v()) {
         HudText.z(var1, var2, var3, var4, var5, this.H);
      }
   }
}
