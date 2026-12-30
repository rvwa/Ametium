package com.ametium;

public enum BoatNoclipPage {
   General("General"),
   Keys("Keys"),
   AntiKick("Anti Kick");

   private final String K;

   private BoatNoclipPage(String var3) {
      this.K = var3;
   }

   @Override
   public String toString() {
      return this.K;
   }
}
