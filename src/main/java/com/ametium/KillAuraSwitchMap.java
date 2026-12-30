package com.ametium;

// $VF: synthetic class
public class KillAuraSwitchMap {
   static final int[] u = new int[KillAuraPriority.values().length];

   static {
      try {
         u[KillAuraPriority.Distance.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         u[KillAuraPriority.Health.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         u[KillAuraPriority.Angle.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
