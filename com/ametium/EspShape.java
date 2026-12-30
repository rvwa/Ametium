package com.ametium;

public enum EspShape {
   Sides,
   Lines,
   Both;

   private static String[] V;

   public boolean g() {
      return this != Lines;
   }

   public boolean V() {
      return this != Sides;
   }

   public static String[] f() {
      return V;
   }
}
