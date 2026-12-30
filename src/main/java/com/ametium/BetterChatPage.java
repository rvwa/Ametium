package com.ametium;

public enum BetterChatPage {
   General("General"),
   Filter("Filter"),
   Hides("Hides");

   private final String l;

   private BetterChatPage(String var3) {
      this.l = var3;
   }

   @Override
   public String toString() {
      return this.l;
   }
}
