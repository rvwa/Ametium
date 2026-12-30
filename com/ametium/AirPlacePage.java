package com.ametium;

public enum AirPlacePage {
   General("General"),
   Render("Render");

   private final String d;

   private AirPlacePage(String var3) {
      this.d = var3;
   }

   @Override
   public String toString() {
      return this.d;
   }
}
