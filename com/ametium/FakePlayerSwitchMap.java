package com.ametium;

import net.minecraft.world.Difficulty;

// $VF: synthetic class
public class FakePlayerSwitchMap {
   static final int[] q = new int[Difficulty.values().length];

   static {
      try {
         q[Difficulty.PEACEFUL.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         q[Difficulty.EASY.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         q[Difficulty.HARD.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
