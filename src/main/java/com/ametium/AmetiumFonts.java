package com.ametium;

import java.awt.Font;
import java.awt.FontFormatException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class AmetiumFonts {
   private static final Map M = Map.of("inter", "inter.ttf", "roboto", "roboto.ttf", "arimo", "arimo.ttf", "arial", "arimo.ttf");
   private static final Map S = new HashMap();
   private static final Map C = new HashMap();
   private static final Set Y = new HashSet();
   private static String t;
   private static float m = 1.0F;
   private static Module[] q;

   private AmetiumFonts() {
   }

   public static void T(String var0) {
      t = var0;
   }

   public static void l(float var0) {
      m = var0;
   }

   public static void f(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4) {
      u(var0, var1, var2, var3, var4, 1.0F);
   }

   public static void u(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, float var5) {
      I();
      FontModule var9 = (FontModule)ModuleManager.O(FontModule.class);
      CustomFont var10 = W(var5);
      if (var10 == null) {
         float var11 = var5 * m;
         if (var11 != 1.0F) {
            var0.pose().pushMatrix();
            var0.pose().translate(var2, var3 + (1.0F - var11) * 4.0F);
            var0.pose().scale(var11, var11);
            E(var0, var1, 0, 0, var4, var9, null);
            var0.pose().popMatrix();
            return;
         }
      }

      E(var0, var1, var2, var3, var4, var9, var10);
   }

   private static void E(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, FontModule var5, CustomFont var6) {
      I();
      int var10 = var2 + var5.V();
      int var11 = var3 + var5.d();
      if (var5.c()) {
         int var12 = (var4 >>> 24) * var5.m() / 100;
         int var13 = var12 << 24 | var4 & 16777215;
         if (var6 != null) {
            var6.s(var0, var1, var10, var11, var13, var5.J());
         } else {
            s(var0, var1, var10 - 1, var11, var13);
            s(var0, var1, var10 + 1, var11, var13);
            s(var0, var1, var10, var11 - 1, var13);
            s(var0, var1, var10, var11 + 1, var13);
         }
      }

      if (var6 != null) {
         var6.V(var0, var1, var10, var11, var4);
      } else {
         s(var0, var1, var10, var11, var4);
      }
   }

   public static void R(GuiGraphicsExtractor var0, String var1, int var2, int var3, CharColorFunction var4, float var5, int var6) {
      if (!var1.isEmpty()) {
         FontModule var10 = (FontModule)ModuleManager.O(FontModule.class);
         CustomFont var11 = W(var5);
         if (var11 == null) {
            var5 *= m;
         }

         float var12 = var2 + var10.V();
         float var13 = var3 + var10.d();
         int var14 = var3 + Math.round(4.0F * var5);
         float[] var15 = new float[var1.length()];

         for (int var16 = 0; var16 < var1.length(); var16++) {
            var15[var16] = var12 + w(var11, var1.substring(0, var16), var5);
         }

         if (var6 != 0) {
            float var20 = Minecraft.getInstance().getWindow().getGuiScale() * var0.pose().m00();
            float var17 = Math.max(1, Math.round(var20)) / var20;

            for (int var18 = 0; var18 < var1.length(); var18++) {
               char var19 = var1.charAt(var18);
               if (!Character.isWhitespace(var19)) {
                  X(var0, var11, String.valueOf(var19), var15[var18] + var17, var13 + var17, var6, var5, false);
               }
            }
         }

         for (int var21 = 0; var21 < var1.length(); var21++) {
            char var22 = var1.charAt(var21);
            if (!Character.isWhitespace(var22)) {
               int var23 = var4.Q(Math.round(var15[var21]), var14);
               X(var0, var11, String.valueOf(var22), var15[var21], var13, var23, var5, var10.c());
            }
         }
      }
   }

   private static float w(CustomFont var0, String var1, float var2) {
      if (var1.isEmpty()) {
         return 0.0F;
      } else {
         return var0 != null ? var0.v(var1) : Minecraft.getInstance().font.width(var1) * var2;
      }
   }

   private static void X(GuiGraphicsExtractor var0, CustomFont var1, String var2, float var3, float var4, int var5, float var6, boolean var7) {
      Module[] var10 = I();
      FontModule var11 = (FontModule)ModuleManager.O(FontModule.class);
      if (var1 != null) {
         if (var7) {
            int var14 = (var5 >>> 24) * var11.m() / 100;
            var1.s(var0, var2, var3, var4, var14 << 24 | var5 & 16777215, var11.J());
         }

         var1.V(var0, var2, var3, var4, var5);
      } else {
         var0.pose().pushMatrix();
         var0.pose().translate(var3, var4);
         if (var6 != 1.0F) {
            var0.pose().scale(var6, var6);
         }

         if (var7) {
            int var12 = (var5 >>> 24) * var11.m() / 100;
            int var13 = var12 << 24 | var5 & 16777215;
            s(var0, var2, -1, 0, var13);
            s(var0, var2, 1, 0, var13);
            s(var0, var2, 0, -1, var13);
            s(var0, var2, 0, 1, var13);
         }

         s(var0, var2, 0, 0, var5);
         var0.pose().popMatrix();
      }
   }

   public static int H(String var0) {
      return Z(var0, 1.0F);
   }

   public static int Z(String var0, float var1) {
      I();
      CustomFont var5 = W(var1);
      return var5 == null ? Math.round(Minecraft.getInstance().font.width(var0) * var1 * m) : Math.round(var5.v(var0));
   }

   public static CustomFont w() {
      return W(1.0F);
   }

   private static CustomFont W(float var0) {
      I();
      FontModule var4 = (FontModule)ModuleManager.O(FontModule.class);
      String var5 = t;
      if (var5 == null) {
         if (!var4.u()) {
            return null;
         }

         var5 = var4.H();
      } else if (var5.isEmpty()) {
         return null;
      }

      return A(var5, var4.z() * var0);
   }

   private static CustomFont A(String var0, float var1) {
      I();
      String var5 = var0 + "@" + var1;
      CustomFont var6 = (CustomFont)S.get(var5);
      if (var6 != null) {
         return var6;
      } else {
         Font var7 = s(var0);
         if (var7 == null) {
            return null;
         } else {
            CustomFont var8 = new CustomFont(var7, var1);
            S.put(var5, var8);
            return var8;
         }
      }
   }

   private static Font s(String var0) {
      I();
      String var4 = var0.toLowerCase(Locale.ROOT);
      Font var5 = (Font)C.get(var4);
      if (var5 != null) {
         return var5;
      } else if (Y.contains(var4)) {
         return null;
      } else {
         var5 = l(var4);
         if (var5 == null) {
            Y.add(var4);
            return null;
         } else {
            C.put(var4, var5);
            return var5;
         }
      }
   }

   private static Font l(String var0) {
      Module[] var3 = I();
      String var4 = (String)M.get(var0);
      if (var4 == null) {
         Ametium.M.warn("Unknown font family '{}', using the Minecraft font", var0);
         return null;
      } else {
         try {
            Font var6;
            try (InputStream var5 = AmetiumFonts.class.getResourceAsStream("/assets/ametium/fonts/" + var4)) {
               if (var5 == null) {
                  Ametium.M.warn("Font file {}{} is missing from the jar", "/assets/ametium/fonts/", var4);
                  return null;
               }

               var6 = Font.createFont(0, var5);
            }

            return var6;
         } catch (FontFormatException | IOException var10) {
            Ametium.M.warn("Could not read the bundled font {}", var4, var10);
            return null;
         }
      }
   }

   private static void s(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4) {
      var0.text(Minecraft.getInstance().font, var1, var2, var3 + 1, var4, false);
   }

   public static Module[] I() {
      return q;
   }
}
