package com.ametium;

public enum MaceKillPage {
   General("General"),
   Hits("Hits");

   private final String p;

   private MaceKillPage(String var3) {
      this.p = var3;
   }

   @Override
   public String toString() {
      return this.p;
   }
}
