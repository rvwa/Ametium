package com.ametium;

public enum KillAuraPage {
   General("General"),
   Targets("Targets"),
   Weapons("Weapons"),
   Render("Render");

   private final String v;

   private KillAuraPage(String var3) {
      this.v = var3;
   }

   @Override
   public String toString() {
      return this.v;
   }
}
