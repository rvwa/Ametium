package com.ametium;

// $VF: synthetic class
public class HUDSwitchMap {
   static final int[] W = new int[HudFont.values().length];

   static {
      try {
         W[HudFont.Sync.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         W[HudFont.Minecraft.ordinal()] = 2;
      } catch (NoSuchFieldError var4) {
      }

      try {
         W[HudFont.Inter.ordinal()] = 3;
      } catch (NoSuchFieldError var3) {
      }

      try {
         W[HudFont.Roboto.ordinal()] = 4;
      } catch (NoSuchFieldError var2) {
      }

      try {
         W[HudFont.Arial.ordinal()] = 5;
      } catch (NoSuchFieldError var1) {
      }
   }
}
