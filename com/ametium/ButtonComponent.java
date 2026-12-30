package com.ametium;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public class ButtonComponent extends SettingComponent {
   private final ButtonSetting h;
   private static final long b = 8459163394865426672L;

   ButtonComponent(ButtonSetting var1) {
      this.h = var1;
   }

   public ButtonSetting E() {
      return this.h;
   }

   @Override
   protected void X(GuiGraphicsExtractor var1, int var2, int var3) {
      UiRenderer.s(var1, this.h.f(), this.N, this.I, (int)b);
   }

   @Override
   public boolean S(double var1, double var3, int var5, boolean var6) {
      if (var5 != 0) {
         return false;
      } else {
         this.h.a();
         return true;
      }
   }

   @Override
   public Setting U() {
      return this.E();
   }
}
