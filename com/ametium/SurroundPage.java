package com.ametium;

public enum SurroundPage {
   General("General"),
   Place("Place"),
   Pause("Pause"),
   Render("Render");

   private final String n;

   private SurroundPage(String var3) {
      this.n = var3;
   }

   @Override
   public String toString() {
      return this.n;
   }
}
