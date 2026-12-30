package com.ametium;

public enum TriggerBotPage {
   General("General"),
   Targets("Targets"),
   Render("Render");

   private final String f;

   private TriggerBotPage(String var3) {
      this.f = var3;
   }

   @Override
   public String toString() {
      return this.f;
   }
}
