package com.ametium;

public enum NoSlowPage {
   General("General"),
   Blocks("Blocks");

   private final String W;

   private NoSlowPage(String var3) {
      this.W = var3;
   }

   @Override
   public String toString() {
      return this.W;
   }
}
