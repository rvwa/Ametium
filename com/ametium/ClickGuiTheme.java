package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

public class ClickGuiTheme {
   private static ClickGuiModule B() {
      return (ClickGuiModule)ModuleManager.O(ClickGuiModule.class);
   }

   public static boolean y() {
      return B().z.c();
   }

   public static int c(int var0, int var1) {
      return B().z.r(var0, var1);
   }

   public static int U(int var0, int var1) {
      return S(c(var0, var1), -15066598, 0.45F);
   }

   public static int d(int var0, int var1) {
      return S(c(var0, var1), -16777216, 0.5F);
   }

   public static int b(int var0, int var1) {
      return S(c(var0, var1), -16777216, 0.8F);
   }

   public static boolean O() {
      return B().h.c();
   }

   public static int q(int var0, int var1) {
      return B().h.r(var0, var1);
   }

   public static boolean J() {
      return B().d.v();
   }

   public static boolean G() {
      return B().R.v();
   }

   public static boolean o() {
      return B().G.v();
   }

   public static boolean p() {
      return B().o.v();
   }

   public static boolean h() {
      return B().y.v();
   }

   public static boolean l() {
      return B().m.v();
   }

   public static void N() {
      if (B().i.v()) {
         Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
      }
   }

   private static int S(int var0, int var1, float var2) {
      int var5 = Math.round((var0 >> 16 & 0xFF) * var2 + (var1 >> 16 & 0xFF) * (1.0F - var2));
      int var6 = Math.round((var0 >> 8 & 0xFF) * var2 + (var1 >> 8 & 0xFF) * (1.0F - var2));
      int var7 = Math.round((var0 & 0xFF) * var2 + (var1 & 0xFF) * (1.0F - var2));
      return var0 & 0xFF000000 | var5 << 16 | var6 << 8 | var7;
   }
}
