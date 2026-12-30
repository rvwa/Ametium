package com.ametium;

public class BiomeHud extends TextHudElement {
   public BiomeHud() {
      super("Biome", 0, 0, 0, D(6), false);
   }

   @Override
   protected String O() {
      return "Biome";
   }

   @Override
   protected String Z(boolean var1) {
      return GameInfo.q();
   }
}
