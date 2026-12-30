package com.ametium;

import java.util.Locale;

public class HealthHud extends TextHudElement {
   private final ColorSetting p = (ColorSetting)this.k(new ColorSetting("Absorption Color", -22016));
   private static final String e = "HP";

   public HealthHud() {
      super("Health", 0, 2, 0, w(2), false);
   }

   @Override
   protected String O() {
      return e;
   }

   @Override
   protected String Z(boolean var1) {
      return String.format(Locale.ROOT, "%.1f", GameInfo.s());
   }

   @Override
   protected String Q(boolean var1) {
      float var4 = GameInfo.p();
      return var4 > 0.0F ? String.format(Locale.ROOT, " +%.1f", var4) : "";
   }

   @Override
   protected ColorSetting h() {
      return this.p;
   }
}
