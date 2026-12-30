package com.ametium;

import net.minecraft.core.Direction.Axis;

// $VF: synthetic class
public class AutoCrystalSwitchMap {
   static final int[] k = new int[Axis.values().length];

   static {
      try {
         k[Axis.X.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         k[Axis.Y.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         k[Axis.Z.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
