package com.ametium;

public enum FrameDupePage {
   General("General"),
   Render("Render");

   private final String L;

   private FrameDupePage(String var3) {
      this.L = var3;
   }

   @Override
   public String toString() {
      return this.L;
   }
}
