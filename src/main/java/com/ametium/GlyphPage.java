package com.ametium;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.resources.Identifier;

public class GlyphPage {
   private static final AtomicInteger q = new AtomicInteger();
   private final char u;
   private final Font o;
   private final boolean Y;
   private final Identifier c;
   private final Map b;
   private final Map a;
   private final Map v;
   private int l;
   private int h;

   GlyphPage(char var1, Font var2) {
      AmetiumFonts.I();
      super();
      this.c = Ametium.f("font/page_" + q.getAndIncrement());
      this.b = new HashMap();
      this.a = new HashMap();
      this.v = new HashMap();
      this.u = var1;
      this.o = var2;
      this.Y = var2.getSize2D() < 13.0F;
      this.M();
   }

   boolean T(char var1) {
      return var1 >= this.u && var1 < this.u + 256;
   }

   GlyphInfo Y(char var1) {
      return (GlyphInfo)this.b.get(var1);
   }

   float z(char var1) {
      AmetiumFonts.I();
      Float var5 = (Float)this.a.get(var1);
      return var5 != null ? var5 : ((GlyphInfo)this.b.get(var1)).jP();
   }

   Identifier E() {
      return this.c;
   }

   int C() {
      return this.l;
   }

   int I() {
      return this.h;
   }

   GlyphPageTexture t(int var1) {
      AmetiumFonts.I();
      GlyphPageTexture var5 = (GlyphPageTexture)this.v.get(var1);
      if (var5 != null) {
         return var5;
      } else {
         if (this.v.size() >= 3) {
            this.t();
         }

         var5 = this.i(var1);
         this.v.put(var1, var5);
         return var5;
      }
   }

   private void t() {
      this.v.values().forEach(GlyphPage::ioJPXzlV);
      this.v.clear();
   }

   private void M() {
      Module[] var3 = AmetiumFonts.I();
      FontRenderContext var4 = new FontRenderContext(new AffineTransform(), true, !this.Y);
      int var5 = (int)(Math.ceil(Math.sqrt(256.0)) * 1.5);
      int var6 = 0;
      int var7 = 0;
      int var8 = 0;
      int var9 = 0;

      for (int var10 = 0; var10 < 256; var10++) {
         char var11 = (char)(this.u + var10);
         Rectangle2D var12 = this.o.getStringBounds(String.valueOf(var11), var4);
         int var13 = (int)Math.ceil(var12.getWidth());
         int var14 = (int)Math.ceil(var12.getHeight());
         if (var9 >= var5) {
            var6 = 0;
            var7 += var8 + 5;
            var8 = 0;
            var9 = 0;
         }

         this.b.put(var11, new GlyphInfo(var6, var7, var13, var14));
         this.a.put(var11, (float)var12.getWidth());
         this.l = Math.max(this.l, var6 + var13);
         this.h = Math.max(this.h, var7 + var14);
         var8 = Math.max(var8, var14);
         var6 += var13 + 5;
         var9++;
      }

      this.l = Math.max(this.l + 5, 1);
      this.h = Math.max(this.h + 5, 1);
      BufferedImage var15 = new BufferedImage(this.l, this.h, 2);
      Graphics2D var16 = this.f(var15);
      FontMetrics var17 = var16.getFontMetrics();
      this.b.forEach(GlyphPage::fLzYbnag);
      var16.dispose();
      TextureHelper.f(this.c, var15);
   }

   private GlyphPageTexture i(int var1) {
      AmetiumFonts.I();
      int var5 = Math.max(1, (var1 + 1) / 2);
      int var6 = var5 * 2;
      float var7 = 3.0F + 1.5F * var5;
      short var8 = 1024;
      HashMap var9 = new HashMap();
      int var10 = 0;
      int var11 = 0;
      int var12 = 0;
      int var13 = 1;

      for (Entry var15 : this.b.entrySet()) {
         GlyphInfo var16 = (GlyphInfo)var15.getValue();
         if (var16.jP() > 0 && var16.jN() > 0) {
            int var17 = var16.jP() + var6 * 2;
            int var18 = var16.jN() + var6 * 2;
            if (var10 + var17 > var8) {
               var10 = 0;
               var11 += var12 + 1;
               var12 = 0;
            }

            var9.put((Character)var15.getKey(), new GlyphInfo(var10, var11, var17, var18));
            var13 = Math.max(var13, var10 + var17);
            var12 = Math.max(var12, var18);
            var10 += var17 + 1;
         }
      }

      int var19 = Math.max(1, var11 + var12);
      BufferedImage var20 = new BufferedImage(var13, var19, 2);
      var9.forEach(this::TxqNcVDI);
      Identifier var21 = Ametium.f(this.c.getPath() + "_glow_" + var1);
      TextureHelper.f(var21, var20);
      return new GlyphPageTexture(var21, var6, var13, var19, var9);
   }

   private float[] l(char var1, int var2, int var3, int var4) {
      AmetiumFonts.I();
      BufferedImage var8 = new BufferedImage(var2, var3, 2);
      Graphics2D var9 = this.f(var8);
      var9.drawString(String.valueOf(var1), var4, var4 + var9.getFontMetrics().getAscent());
      var9.dispose();
      float[] var10 = new float[var2 * var3];

      for (int var11 = 0; var11 < var3; var11++) {
         for (int var12 = 0; var12 < var2; var12++) {
            var10[var11 * var2 + var12] = (var8.getRGB(var12, var11) >>> 24) / 255.0F;
         }
      }

      return var10;
   }

   private Graphics2D f(BufferedImage var1) {
      AmetiumFonts.I();
      Graphics2D var5 = var1.createGraphics();
      var5.setFont(this.o);
      var5.setColor(Color.WHITE);
      var5.setRenderingHint(
         RenderingHints.KEY_FRACTIONALMETRICS, this.Y ? RenderingHints.VALUE_FRACTIONALMETRICS_OFF : RenderingHints.VALUE_FRACTIONALMETRICS_ON
      );
      var5.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
      var5.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
      return var5;
   }

   private static void n(float[] var0, int var1, int var2, int var3) {
      AmetiumFonts.I();
      float[] var7 = new float[var0.length];

      for (int var8 = 0; var8 < 2; var8++) {
         q(var0, var7, var1, var2, var3, 1, var1);
         q(var7, var0, var2, var1, var3, var1, 1);
      }
   }

   private static void q(float[] var0, float[] var1, int var2, int var3, int var4, int var5, int var6) {
      AmetiumFonts.I();
      int var10 = var4 * 2 + 1;

      for (int var11 = 0; var11 < var3; var11++) {
         int var12 = var11 * var6;
         float var13 = 0.0F;

         for (int var14 = 0; var14 <= var4 && var14 < var2; var14++) {
            var13 += var0[var12 + var14 * var5];
         }

         for (int var17 = 0; var17 < var2; var17++) {
            var1[var12 + var17 * var5] = var13 / var10;
            int var15 = var17 + var4 + 1;
            int var16 = var17 - var4;
            if (var15 < var2) {
               var13 += var0[var12 + var15 * var5];
            }

            if (var16 >= 0) {
               var13 -= var0[var12 + var16 * var5];
            }
         }
      }
   }

   private void TxqNcVDI(int var1, int var2, float var3, BufferedImage var4, Character var5, GlyphInfo var6) {
      AmetiumFonts.I();
      float[] var10 = this.l(var5, var6.jP(), var6.jN(), var1);
      n(var10, var6.jP(), var6.jN(), var2);

      for (int var11 = 0; var11 < var6.jN(); var11++) {
         for (int var12 = 0; var12 < var6.jP(); var12++) {
            float var13 = Math.min(1.0F, var10[var11 * var6.jP() + var12] * var3);
            if (var13 > 0.004F) {
               var4.setRGB(var6.jg() + var12, var6.jW() + var11, (int)(var13 * 255.0F) << 24 | 16777215);
            }
         }
      }
   }

   private static void fLzYbnag(Graphics2D var0, FontMetrics var1, Character var2, GlyphInfo var3) {
      var0.drawString(String.valueOf(var2), var3.jg(), var3.jW() + var1.getAscent());
   }

   private static void ioJPXzlV(GlyphPageTexture var0) {
      TextureHelper.n(var0.fk());
   }
}
