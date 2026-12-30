package com.ametium;

public class MemoryHud extends TextHudElement {
   private static final String e = " MB";

   public MemoryHud() {
      super("Memory", 0, 0, 0, D(7), false);
   }

   @Override
   protected String O() {
      return "RAM";
   }

   @Override
   protected String Z(boolean var1) {
      return GameInfo.g() + "/" + h() + e;
   }

   static long h() {
      return Runtime.getRuntime().maxMemory() >> 20;
   }
}
