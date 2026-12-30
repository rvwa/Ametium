package com.ametium;

import java.util.Locale;

public class TPSHud extends TextHudElement {
   public TPSHud() {
      super("TPS", 0, 0, 0, D(2), true);
   }

   @Override
   protected String O() {
      return "TPS";
   }

   @Override
   protected String Z(boolean var1) {
      return String.format(Locale.ROOT, "%.1f", TpsTracker.C());
   }
}
