package com.ametium;

public enum AutoLoginPage {
   General("General"),
   Servers("Servers");

   private final String Y;

   private AutoLoginPage(String var3) {
      this.Y = var3;
   }

   @Override
   public String toString() {
      return this.Y;
   }
}
