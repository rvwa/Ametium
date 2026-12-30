package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class UiRenderer {
   private static int[] B;

   public static void D(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, UiColorFunction var5) {
      F(var0, var1, var2, var3, var4, var5, ClickGuiTheme.y());
   }

   public static void y(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, UiColorFunction var5) {
      if (!ClickGuiTheme.y()) {
         var0.outline(var1, var2, var3, var4, var5.Y(var1, var2));
      } else {
         D(var0, var1, var2, var1 + var3, var2 + 1, var5);
         D(var0, var1, var2 + var4 - 1, var1 + var3, var2 + var4, var5);
         D(var0, var1, var2 + 1, var1 + 1, var2 + var4 - 1, var5);
         D(var0, var1 + var3 - 1, var2 + 1, var1 + var3, var2 + var4 - 1, var5);
      }
   }

   public static void F(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, UiColorFunction var5, boolean var6) {
      int[] var9 = Q();
      if (var3 > var1 && var4 > var2) {
         if (!var6) {
            var0.fill(var1, var2, var3, var4, var5.Y(var1, var2));
         } else {
            for (int var10 = var1; var10 < var3; var10 += 2) {
               int var11 = Math.min(var10 + 2, var3);
               int var12 = (var10 + var11) / 2;
               var0.fillGradient(var10, var2, var11, var4, var5.Y(var12, var2), var5.Y(var12, var4));
            }
         }
      }
   }

   public static void Z(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, UiColorFunction var5) {
      int[] var8 = Q();
      if (var3 > var1 && var4 > var2) {
         boolean var9 = ClickGuiTheme.y();
         float var10 = Math.max(1, var3 - var1 - 1);

         for (int var11 = var1; var11 < var3; var11++) {
            float var12 = (var11 - var1) / var10;
            float var13 = 1.0F + -0.85F * var12;
            int var14 = var9 ? var5.Y(var11, var2) : var5.Y(var1, var2);
            int var15 = var9 ? var5.Y(var11, var4) : var14;
            var0.fillGradient(var11, var2, var11 + 1, var4, B(var14, var13), B(var15, var13));
         }
      }
   }

   private static int B(int var0, float var1) {
      int var4 = Math.round((var0 >>> 24 & 0xFF) * var1);
      return var4 << 24 | var0 & 16777215;
   }

   public static void E(GuiGraphicsExtractor var0, String var1, int var2, int var3, UiColorFunction var4) {
      Q();
      int var8 = var2 + 4;
      int var9 = var3 + 2;
      if (!ClickGuiTheme.y()) {
         Z(var0, var1, var8, var9, var4.Y(var8, var9));
      } else {
         AmetiumFonts.R(var0, var1, var8, var9, var4::Y, 1.0F, -1728053248);
      }
   }

   public static void Z(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4) {
      Q(var0, var1, var2, var3, var4, 1.0F);
   }

   private static void Q(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, float var5) {
      float var8 = Minecraft.getInstance().getWindow().getGuiScale() * var0.pose().m00();
      float var9 = Math.max(1, Math.round(var8)) / var8;
      var0.pose().pushMatrix();
      var0.pose().translate(var9, var9);
      AmetiumFonts.u(var0, var1, var2, var3, -1728053248, var5);
      var0.pose().popMatrix();
      AmetiumFonts.u(var0, var1, var2, var3, var4, var5);
   }

   public static void s(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4) {
      Z(var0, var1, var2 + 4, var3 + 2, var4);
   }

   public static int B(String var0) {
      return 4 + AmetiumFonts.H(var0 + ": ");
   }

   public static void Z(GuiGraphicsExtractor var0, String var1, String var2, int var3, int var4, int var5, int var6) {
      s(var0, var1 + ": ", var3, var4, var5);
      Z(var0, var2, var3 + B(var1), var4 + 2, var6);
   }

   public static void x(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, int var5) {
      Z(var0, var1, var2 + var4 - 4 - AmetiumFonts.H(var1), var3 + 2, var5);
   }

   public static void y(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, int var5) {
      Q();
      int var9 = var2 + var4 - 4 - AmetiumFonts.Z(var1, 0.7F);
      int var10 = var3 + 4;
      if (AmetiumFonts.w() != null) {
         AmetiumFonts.u(var0, var1, var9, var10, var5, 0.7F);
      } else {
         Q(var0, var1, var9, var10, var5, 0.7F);
      }
   }

   public static void V(GuiGraphicsExtractor var0, int var1, int var2, int var3, double var4) {
      int var8 = (int)Math.round(var4 * var3);
      D(var0, var1, var2, var1 + var8, var2 + 14, ClickGuiTheme::d);
   }

   public static void M(GuiGraphicsExtractor var0, int var1, int var2, int var3, ColorSetting var4) {
      int var7 = var1 + var3 - 4;
      int var8 = var2 + 3;
      var0.outline(var7 - 8, var8, 8, 8, 1509949439);
      F(var0, var7 - 7, var8 + 1, var7 - 1, var8 + 7, var4::r, var4.c());
   }

   public static void Y(GuiGraphicsExtractor var0, int var1, int var2, boolean var3, int var4) {
      String var5 = var3 ? "-" : "+";
      Z(var0, var5, var1 - 4 - AmetiumFonts.H(var5), var2 + 2, var4);
   }

   public static int[] Q() {
      return B;
   }
}
