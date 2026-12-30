package com.ametium;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public class BooleanComponent extends SettingComponent {
   private final BooleanSetting C;
   private static final long b = 5335440784354020749L;

   BooleanComponent(BooleanSetting var1) {
      this.C = var1;
   }

   public BooleanSetting k() {
      return this.C;
   }

   @Override
   protected void X(GuiGraphicsExtractor var1, int var2, int var3) {
      UiRenderer.s(var1, this.C.f(), this.N, this.I, this.C.v() ? -1 : (int)b);
   }

   @Override
   public boolean S(double var1, double var3, int var5, boolean var6) {
      if (var5 != 0) {
         return false;
      } else {
         this.C.y();
         return true;
      }
   }

   @Override
   public Setting U() {
      return this.k();
   }
}
