package com.ametium;

public enum SpeedMineAnimation {
   Static("Static"),
   Shrink("Shrink"),
   Grow("Grow"),
   Pulse("Pulse");

   private final String l;

   private SpeedMineAnimation(String var3) {
      this.l = var3;
   }

   @Override
   public String toString() {
      return this.l;
   }
}
