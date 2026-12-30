package com.ametium;

public enum AimAssistPage {
   General("General"),
   Targets("Targets");

   private final String v;

   private AimAssistPage(String var3) {
      this.v = var3;
   }

   @Override
   public String toString() {
      return this.v;
   }
}
