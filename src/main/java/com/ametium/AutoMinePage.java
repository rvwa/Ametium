package com.ametium;

public enum AutoMinePage {
   General("General"),
   Targets("Targets");

   private final String Q;

   private AutoMinePage(String var3) {
      this.Q = var3;
   }

   @Override
   public String toString() {
      return this.Q;
   }
}
