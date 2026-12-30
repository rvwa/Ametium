package com.ametium;

public class DirectionHud extends TextHudElement {
   public DirectionHud() {
      super("Direction", 0, 2, 0, w(1), true);
   }

   @Override
   protected String O() {
      return "Facing";
   }

   @Override
   protected String Z(boolean var1) {
      return GameInfo.E(GameInfo.P());
   }
}
