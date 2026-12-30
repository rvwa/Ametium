package com.ametium;

public class FPSHud extends TextHudElement {
   public FPSHud() {
      super("FPS", 0, 0, 0, D(0), true);
   }

   @Override
   protected String O() {
      return "FPS";
   }

   @Override
   protected String Z(boolean var1) {
      return String.valueOf(v.getFps());
   }
}
