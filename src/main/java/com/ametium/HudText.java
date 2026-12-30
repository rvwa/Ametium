package com.ametium;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public class HudText {
   public static int l(String var0) {
      return AmetiumFonts.H(var0);
   }

   public static int b(String var0, float var1) {
      return AmetiumFonts.Z(var0, var1);
   }

   public static int c(GuiGraphicsExtractor var0, String var1, int var2, int var3, ColorSetting var4, boolean var5) {
      return G(var0, var1, var2, var3, var4, var5, 1.0F);
   }

   public static int G(GuiGraphicsExtractor var0, String var1, int var2, int var3, ColorSetting var4, boolean var5, float var6) {
      if (var1.isEmpty()) {
         return 0;
      } else {
         int var10 = var5 ? 153 * var4.Z() / 255 << 24 : 0;
         if (!var4.c()) {
            if (var5) {
               AmetiumFonts.u(var0, var1, var2 + 1, var3 + 1, var10, var6);
            }

            AmetiumFonts.u(var0, var1, var2, var3, var4.z(), var6);
         } else {
            AmetiumFonts.R(var0, var1, var2, var3, var4::r, var6, var10);
         }

         return b(var1, var6);
      }
   }

   public static int a(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, boolean var5) {
      if (var1.isEmpty()) {
         return 0;
      } else {
         if (var5) {
            AmetiumFonts.f(var0, var1, var2 + 1, var3 + 1, 153 * (var4 >>> 24) / 255 << 24);
         }

         AmetiumFonts.f(var0, var1, var2, var3, var4);
         return l(var1);
      }
   }

   public static void z(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, ColorSetting var5) {
      UiRenderer.F(var0, var1, var2, var3, var4, var5::r, var5.c());
   }
}
