package com.ametium;

// $VF: synthetic class
public class SpeedSwitchMap {
   static final int[] B = new int[SpeedMode.values().length];

   static {
      try {
         B[SpeedMode.Strafe.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         B[SpeedMode.Vanilla.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
