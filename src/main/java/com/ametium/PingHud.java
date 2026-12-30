package com.ametium;

public class PingHud extends TextHudElement {
   private static final String e = "ms";

   public PingHud() {
      super("Ping", 0, 0, 0, D(1), true);
   }

   @Override
   protected String O() {
      return "Ping";
   }

   @Override
   protected String Z(boolean var1) {
      return GameInfo.U() + e;
   }
}
