package com.ametium;

public enum FontFamily {
   Inter("Inter"),
   Roboto("Roboto"),
   Arial("Arimo");

   public final String googleName;

   private FontFamily(String var3) {
      this.googleName = var3;
   }
}
