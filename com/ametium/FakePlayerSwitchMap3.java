package com.ametium;

// $VF: synthetic class
public class FakePlayerSwitchMap3 {
   static final int[] x = new int[FakeDamageType.values().length];

   static {
      try {
         x[FakeDamageType.MELEE.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         x[FakeDamageType.EXPLOSION.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         x[FakeDamageType.FIRE.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
