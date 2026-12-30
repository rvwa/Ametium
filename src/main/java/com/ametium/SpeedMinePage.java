package com.ametium;

public enum SpeedMinePage {
   General("General"),
   Swap("Swap"),
   Render("Render");

   private final String z;

   private SpeedMinePage(String var3) {
      this.z = var3;
   }

   @Override
   public String toString() {
      return this.z;
   }
}
