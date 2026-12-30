package com.ametium;

public enum NoRenderPage {
   World("World"),
   HUD("HUD");

   private final String a;

   private NoRenderPage(String var3) {
      this.a = var3;
   }

   @Override
   public String toString() {
      return this.a;
   }
}
