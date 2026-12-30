package com.ametium;

// $VF: synthetic class
public class NametagsSwitchMap2 {
   static final int[] O = new int[TextAlignment.values().length];

   static {
      try {
         O[TextAlignment.Center.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         O[TextAlignment.Left.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         O[TextAlignment.Right.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
