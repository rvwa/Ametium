package com.ametium;

import net.minecraft.core.Direction;

// $VF: synthetic class
public class AutoMineSwitchMap {
   static final int[] M = new int[Direction.values().length];

   static {
      try {
         M[Direction.NORTH.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         M[Direction.SOUTH.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         M[Direction.EAST.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         M[Direction.WEST.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
