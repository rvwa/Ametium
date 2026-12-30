package com.ametium;

import net.minecraft.world.level.GameType;

// $VF: synthetic class
public class NametagsSwitchMap {
   static final int[] N = new int[GameType.values().length];

   static {
      try {
         N[GameType.SURVIVAL.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         N[GameType.CREATIVE.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         N[GameType.ADVENTURE.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         N[GameType.SPECTATOR.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
