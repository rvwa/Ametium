package com.ametium;

public enum AutoCrystalPage {
   Targets("Targets"),
   Place("Place"),
   Break("Break"),
   Damage("Damage"),
   Swap("Swap"),
   Misc("Misc"),
   Render("Render");

   private final String T;

   private AutoCrystalPage(String var3) {
      this.T = var3;
   }

   @Override
   public String toString() {
      return this.T;
   }
}
