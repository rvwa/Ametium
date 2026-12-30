package com.ametium;

import net.minecraft.world.item.Rarity;

// $VF: synthetic class
public class NametagsSwitchMap3 {
   static final int[] M = new int[Rarity.values().length];

   static {
      try {
         M[Rarity.COMMON.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         M[Rarity.UNCOMMON.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         M[Rarity.RARE.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         M[Rarity.EPIC.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
