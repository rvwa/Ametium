package com.ametium;

import java.awt.Font;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import org.joml.Matrix3x2fStack;

public class CustomFont {
   private final Font L;
   private final float P;
   private final Map l = new HashMap();

   CustomFont(Font var1, float var2) {
      this.L = var1;
      this.P = var2;
   }

   public float v(String var1) {
      GlyphCache var5 = this.O(r());
      float var6 = 0.0F;
      AmetiumFonts.I();

      for (int var7 = 0; var7 < var1.length(); var7++) {
         var6 += var5.A(var1.charAt(var7)).z(var1.charAt(var7));
      }

      return var6 / var5.W;
   }

   public void V(GuiGraphicsExtractor var1, String var2, float var3, float var4, int var5) {
      AmetiumFonts.I();
      GlyphCache var9 = this.O(f(var1));
      var1.pose().pushMatrix();
      y(var1, var3, var4);
      var1.pose().scale(1.0F / var9.W, 1.0F / var9.W);
      float var10 = 0.0F;

      for (int var11 = 0; var11 < var2.length(); var11++) {
         char var12 = var2.charAt(var11);
         GlyphPage var13 = var9.A(var12);
         GlyphInfo var14 = var13.Y(var12);
         int var15 = Math.round(var10);
         if (var12 != ' ') {
            var1.blit(
               RenderPipelines.GUI_TEXTURED,
               var13.E(),
               var15,
               0,
               var14.jg(),
               var14.jW(),
               var14.jP(),
               var14.jN(),
               var14.jP(),
               var14.jN(),
               var13.C(),
               var13.I(),
               var5
            );
         }

         var10 += var13.z(var12);
      }

      var1.pose().popMatrix();
   }

   public void s(GuiGraphicsExtractor var1, String var2, float var3, float var4, int var5, int var6) {
      GlyphCache var10 = this.O(f(var1));
      AmetiumFonts.I();
      var1.pose().pushMatrix();
      y(var1, var3, var4);
      var1.pose().scale(1.0F / var10.W, 1.0F / var10.W);
      float var11 = 0.0F;

      for (int var12 = 0; var12 < var2.length(); var12++) {
         char var13 = var2.charAt(var12);
         GlyphPage var14 = var10.A(var13);
         int var15 = Math.round(var11);
         GlyphPageTexture var16 = var14.t(Math.round(var6 * var10.W));
         GlyphInfo var17 = (GlyphInfo)var16.G0().get(var13);
         if (var17 != null) {
            var1.blit(
               RenderPipelines.GUI_TEXTURED,
               var16.fk(),
               var15 - var16.i4(),
               -var16.i4(),
               var17.jg(),
               var17.jW(),
               var17.jP(),
               var17.jN(),
               var17.jP(),
               var17.jN(),
               var16.iq(),
               var16.il(),
               var5
            );
         }

         var11 += var14.z(var13);
      }

      var1.pose().popMatrix();
   }

   public float y() {
      GlyphCache var3 = this.O(1.0F);
      return var3.n('A').jN() / var3.W;
   }

   public float J(String var1, float var2) {
      GlyphCache var6 = this.O(var2);
      float var7 = 0.0F;
      AmetiumFonts.I();

      for (int var8 = 0; var8 < var1.length(); var8++) {
         var7 += var6.A(var1.charAt(var8)).z(var1.charAt(var8));
      }

      return var7 / var6.W;
   }

   public void O(String var1, float var2, float var3, float var4, GlyphQuadSink var5) {
      GlyphCache var9 = this.O(var4);
      AmetiumFonts.I();
      float var10 = 0.0F;

      for (int var11 = 0; var11 < var1.length(); var11++) {
         char var12 = var1.charAt(var11);
         GlyphPage var13 = var9.A(var12);
         if (var12 != ' ') {
            GlyphInfo var14 = var13.Y(var12);
            float var15 = var2 + var10 / var9.W;
            float var16 = var15 + var14.jP() / var9.W;
            float var17 = var3 + var14.jN() / var9.W;
            var5.R(
               var13.E(),
               var15,
               var3,
               var16,
               var17,
               (float)var14.jg() / var13.C(),
               (float)var14.jW() / var13.I(),
               (float)(var14.jg() + var14.jP()) / var13.C(),
               (float)(var14.jW() + var14.jN()) / var13.I()
            );
         }

         var10 += var13.z(var12);
      }
   }

   private static float r() {
      return Math.max(1, Minecraft.getInstance().getWindow().getGuiScale());
   }

   private static float f(GuiGraphicsExtractor var0) {
      return r() * var0.pose().m00();
   }

   private static void y(GuiGraphicsExtractor var0, float var1, float var2) {
      Matrix3x2fStack var3 = var0.pose();
      float var4 = r();
      float var5 = Math.round((var1 * var3.m00() + var3.m20()) * var4) / var4;
      float var6 = Math.round((var2 * var3.m11() + var3.m21()) * var4) / var4;
      var3.translate((var5 - var3.m20()) / var3.m00(), (var6 - var3.m21()) / var3.m11());
   }

   private GlyphCache O(float var1) {
      int var2 = Math.max(1, Math.round(var1 * 10.0F));
      return this.l.computeIfAbsent(var2, this::OoOJaeQP);
   }

   private GlyphCache OoOJaeQP(Integer var1) {
      return new GlyphCache(this.L.deriveFont(this.P * var1.intValue() / 10.0F), var1.intValue() / 10.0F);
   }
}
