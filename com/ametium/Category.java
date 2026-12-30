package com.ametium;

public enum Category {
   COMBAT("Combat"),
   MOVEMENT("Movement"),
   PLAYER("Player"),
   RENDER("Render"),
   CLIENT("Client");

   public final String title;

   private Category(String var3) {
      this.title = var3;
   }
}
