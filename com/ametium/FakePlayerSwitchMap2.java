package com.ametium;

import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;

// $VF: synthetic class
public class FakePlayerSwitchMap2 {
   static final int[] X = new int[Operation.values().length];

   static {
      try {
         X[Operation.ADD_VALUE.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         X[Operation.ADD_MULTIPLIED_BASE.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         X[Operation.ADD_MULTIPLIED_TOTAL.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
