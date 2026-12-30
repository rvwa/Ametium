package com.ametium;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public class ExpandableBooleanComponent extends SettingComponent {
   private final ExpandableBooleanSetting y;
   private static final long b = 7377856948039683469L;

   ExpandableBooleanComponent(ExpandableBooleanSetting var1) {
      this.y = var1;
   }

   public ExpandableBooleanSetting h() {
      return this.y;
   }

   @Override
   protected void X(GuiGraphicsExtractor var1, int var2, int var3) {
      if (this.y.v()) {
         UiRenderer.D(var1, this.N, this.I, this.N + this.D, this.I + this.P(), ClickGuiTheme::d);
      }

      int var7 = this.y.v() ? -1 : (int)b;
      UiRenderer.s(var1, this.y.f(), this.N, this.I, var7);
      UiRenderer.Y(var1, this.N + this.D, this.I, this.y.K(), var7);
   }

   @Override
   public boolean S(double var1, double var3, int var5, boolean var6) {
      if (var5 == 0) {
         this.y.y();
         return true;
      } else if (var5 == 1) {
         this.y.Y();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public Setting U() {
      return this.h();
   }
}
