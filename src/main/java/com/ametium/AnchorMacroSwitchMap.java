package com.ametium;

// $VF: synthetic class
public class AnchorMacroSwitchMap {
   static final int[] E = new int[AnchorMacroState.values().length];

   static {
      try {
         E[AnchorMacroState.IDLE.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         E[AnchorMacroState.WAITING.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         E[AnchorMacroState.EXPLODE.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
