package com.ametium;

import net.minecraft.world.Difficulty;

// $VF: synthetic class
public class DamageCalculatorSwitchMap {
   static final int[] m = new int[Difficulty.values().length];

   static {
      try {
         m[Difficulty.PEACEFUL.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         m[Difficulty.EASY.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         m[Difficulty.HARD.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
