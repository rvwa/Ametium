package com.ametium;

public enum BlockESPPage {
   General("General"),
   Render("Render");

   private final String S;

   private BlockESPPage(String var3) {
      this.S = var3;
   }

   @Override
   public String toString() {
      return this.S;
   }
}
