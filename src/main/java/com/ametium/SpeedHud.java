package com.ametium;

import java.util.Locale;

public class SpeedHud extends TextHudElement {
   private final EnumSetting S = (EnumSetting)this.k(new EnumSetting("Unit", SpeedUnit.BPS));

   public SpeedHud() {
      super("Speed", 0, 0, 0, D(3), true);
   }

   @Override
   protected String O() {
      return "Speed";
   }

   @Override
   protected String Z(boolean var1) {
      double var4 = GameInfo.S();
      return this.S.n(SpeedUnit.KMH) ? String.format(Locale.ROOT, "%.1f km/h", var4 * 3.6) : String.format(Locale.ROOT, "%.1f b/s", var4);
   }
}
