package com.ametium;

import java.awt.Color;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

public class ColorComponent extends SettingComponent {
   private static final AtomicInteger g = new AtomicInteger();
   private static Identifier J;
   private static Identifier q;
   private static Identifier w;
   private final ColorSetting B;
   private final TextField U = new TextField(8, ColorComponent::ycWTVyvJ);
   private final List Q;
   private final Identifier L = Ametium.f("gui/color_sv_" + g.getAndIncrement());
   private DynamicTexture K;
   private int k;
   private float h;
   private boolean P;
   private ColorDragTarget c;
   private float O;
   private float F;
   private float y;
   private int x;

   ColorComponent(ColorSetting var1) {
      SettingComponent.p();
      this.h = -1.0F;
      this.c = ColorDragTarget.NONE;
      this.B = var1;
      this.Q = List.of(SettingComponent.Y(var1.x), SettingComponent.Y(var1.S), SettingComponent.Y(var1.J), SettingComponent.Y(var1.c));
      this.A();
   }

   public ColorSetting D() {
      return this.B;
   }

   private int K() {
      return this.I + 14;
   }

   private int c() {
      return this.K() + 14;
   }

   private int e() {
      return this.D - 8 - 2 - 4;
   }

   private int I() {
      return this.c() + 80 + 2;
   }

   private int J() {
      return this.I() + 5 + 4;
   }

   private int m() {
      return this.J() + 14;
   }

   private boolean E() {
      return this.B.d.z();
   }

   private int s() {
      return this.m() + (this.E() ? 14 : 0);
   }

   @Override
   public int P() {
      if (!this.P) {
         return 14;
      } else {
         int var4 = 0;

         for (SettingComponent var6 : this.Q) {
            if (var6.U().z()) {
               var4 += var6.P();
            }
         }

         return this.s() - this.I + var4;
      }
   }

   @Override
   protected void X(GuiGraphicsExtractor var1, int var2, int var3) {
      UiRenderer.s(var1, this.B.f(), this.N, this.I, -5723992);
      SettingComponent.p();
      UiRenderer.M(var1, this.N, this.I, this.D, this.B);
      if (this.P) {
         if (this.b() != this.x) {
            this.A();
         }

         this.H(var1);
         this.T(var1, this.N + 4, this.c());
         this.E(var1, this.N + 4 + this.e() + 2, this.c());
         this.l(var1, this.N + 4, this.I());
         this.d(var1, var2, var3);
         if (this.E()) {
            this.C(var1, var2, var3);
         }

         int var7 = this.s();

         for (SettingComponent var9 : this.Q) {
            if (var9.U().z()) {
               var9.q(var1, this.N, var7, this.D, var2, var3);
               var7 += var9.P();
            }
         }
      }
   }

   private static void f(GuiGraphicsExtractor var0, int var1, int var2, int var3, String var4, boolean var5, int var6, int var7) {
      SettingComponent.p();
      int var11 = var2 + 14 - 1;
      if (var5) {
         UiRenderer.D(var0, var1, var2, var3, var11, ClickGuiTheme::d);
      }

      if (var6 >= var1 && var6 < var3 && var7 >= var2 && var7 < var11) {
         var0.fill(var1, var2, var3, var11, 184549375);
      }

      int var12 = var1 + (var3 - var1 - AmetiumFonts.H(var4)) / 2;
      UiRenderer.Z(var0, var4, var12, var2 + 2, var5 ? -1 : -7500403);
   }

   private void d(GuiGraphicsExtractor var1, int var2, int var3) {
      int var6 = this.J();
      int var7 = this.N + this.D / 2;
      f(var1, this.N, var6, var7, "Copy", true, var2, var3);
      f(var1, var7 + 1, var6, this.N + this.D, "Paste", true, var2, var3);
   }

   private void C(GuiGraphicsExtractor var1, int var2, int var3) {
      f(var1, this.N, this.m(), this.N + this.D, "Sync", this.B.d.v(), var2, var3);
   }

   private int f() {
      return this.N + 4 + AmetiumFonts.H("Hex: ");
   }

   private void H(GuiGraphicsExtractor var1) {
      int var5 = this.U.q() ? -1 : -7500403;
      UiRenderer.s(var1, "Hex:", this.N, this.K(), var5);
      if (this.U.q()) {
         this.U.z(var1, this.f(), this.K(), 14, var5);
      } else {
         UiRenderer.Z(var1, this.V(), this.f(), this.K() + 2, var5);
      }
   }

   private String V() {
      return String.format("%08X", this.b());
   }

   private void T(GuiGraphicsExtractor var1, int var2, int var3) {
      SettingComponent.p();
      int var7 = this.e() * 2;
      short var8 = 160;
      if (this.K == null || this.k != var7) {
         if (this.K != null) {
            TextureHelper.n(this.L);
         }

         this.K = TextureHelper.x(this.L, var7, var8, ColorComponent::upOIcRfy);
         this.k = var7;
         this.h = -1.0F;
      }

      if (this.h != this.O) {
         for (int var9 = 0; var9 < var7; var9++) {
            for (int var10 = 0; var10 < var8; var10++) {
               float var11 = (var9 + 0.5F) / var7;
               float var12 = 1.0F - (var10 + 0.5F) / var8;
               this.K.getPixels().setPixel(var9, var10, Color.HSBtoRGB(this.O, var11, var12));
            }
         }

         this.K.upload();
         this.h = this.O;
      }

      var1.blit(RenderPipelines.GUI_TEXTURED, this.L, var2, var3, 0.0F, 0.0F, this.e(), 80, var7, var8, var7, var8);
      int var13 = var2 + Math.round(this.F * (this.e() - 2));
      int var14 = var3 + Math.round((1.0F - this.y) * 78.0F);
      var1.outline(var13 - 1, var14 - 1, 4, 4, Integer.MIN_VALUE);
      var1.fill(var13, var14, var13 + 2, var14 + 2, -1);
   }

   private void E(GuiGraphicsExtractor var1, int var2, int var3) {
      SettingComponent.p();
      byte var7 = 8;
      short var8 = 160;
      if (w == null) {
         byte var9 = 4;
         w = Ametium.f("gui/color_checker");
         short var10000 = 18711;
         TextureHelper.x(w, var7, var8, ColorComponent::NAuBcshc);
         q = Ametium.f("gui/color_alpha");
         TextureHelper.x(q, var7, var8, ColorComponent::xyfpzHNe);
      }

      var1.blit(RenderPipelines.GUI_TEXTURED, w, var2, var3, 0.0F, 0.0F, 4, 80, var7, var8, var7, var8);
      var1.blit(RenderPipelines.GUI_TEXTURED, q, var2, var3, 0.0F, 0.0F, 4, 80, var7, var8, var7, var8, this.b() | 0xFF000000);
      int var10 = var3 + Math.round((1.0F - (this.b() >>> 24) / 255.0F) * 79.0F);
      var1.fill(var2 - 1, var10, var2 + 4 + 1, var10 + 1, -1);
   }

   private void l(GuiGraphicsExtractor var1, int var2, int var3) {
      int var7 = this.D - 8;
      SettingComponent.p();
      short var8 = 256;
      byte var9 = 10;
      if (J == null) {
         J = Ametium.f("gui/color_hue");
         TextureHelper.x(J, var8, var9, ColorComponent::wicJcSOk);
      }

      var1.blit(RenderPipelines.GUI_TEXTURED, J, var2, var3, 0.0F, 0.0F, var7, 5, var8, var9, var8, var9);
      int var10 = var2 + Math.round(this.O * (var7 - 1));
      var1.fill(var10, var3 - 1, var10 + 1, var3 + 5 + 1, -1);
   }

   @Override
   public boolean S(double var1, double var3, int var5, boolean var6) {
      if (var3 < this.K()) {
         if (var5 != 0) {
            return false;
         } else {
            this.P();
            this.P = !this.P;
            return true;
         }
      } else if (var3 < this.c()) {
         if (!this.U.q()) {
            this.U.s(this.V());
         }

         this.U.O(var1 - this.f(), var6);
         return true;
      } else {
         this.P();
         if (var3 >= this.J() && var3 < this.m()) {
            if (var5 != 0) {
               return true;
            } else {
               if (var1 < this.N + this.D / 2.0) {
                  this.B.I();
               } else if (this.B.C()) {
                  this.B.K();
                  this.A();
               }

               ClickGuiTheme.N();
               return true;
            }
         } else if (this.E() && var3 >= this.m() && var3 < this.s()) {
            if (var5 == 0) {
               this.B.d.y();
               ClickGuiTheme.N();
            }

            return true;
         } else if (var3 >= this.s()) {
            for (SettingComponent var11 : this.Q) {
               if (var11.U().z() && var11.p(var1, var3)) {
                  return var11.S(var1, var3, var5, var6);
               }
            }

            return true;
         } else {
            if (var3 >= this.I() - 1.0) {
               this.c = ColorDragTarget.HUE;
            } else if (var1 >= this.N + 4 + this.e() + 1.0) {
               this.c = ColorDragTarget.ALPHA;
            } else {
               this.c = ColorDragTarget.SATURATION_BRIGHTNESS;
            }

            this.J(var1, var3);
            return true;
         }
      }
   }

   @Override
   public void J(double var1, double var3) {
      Module[] var7 = SettingComponent.p();
      int var8 = this.N + 4;
      switch (this.c) {
         case NONE:
            if (this.U.q()) {
               this.U.Q(var1 - this.f());
            } else {
               for (SettingComponent var10 : this.Q) {
                  var10.J(var1, var3);
               }
            }
            break;
         case SATURATION_BRIGHTNESS:
            this.F = T((var1 - var8) / this.e());
            this.y = 1.0F - T((var3 - this.c()) / 80.0);
            this.f();
            break;
         case HUE:
            this.O = T((var1 - var8) / (this.D - 8));
            this.f();
            break;
         case ALPHA:
            this.B.G(Math.round((1.0F - T((var3 - this.c()) / 80.0)) * 255.0F));
            this.x = (Integer)this.B.U();
      }
   }

   @Override
   public void R() {
      SettingComponent.p();
      this.c = ColorDragTarget.NONE;

      for (SettingComponent var5 : this.Q) {
         var5.R();
      }
   }

   @Override
   public boolean S(int var1, int var2) {
      if (!this.U.q()) {
         for (SettingComponent var7 : this.Q) {
            if (var7.B()) {
               return var7.S(var1, var2);
            }
         }

         return false;
      } else {
         if (this.U.y(var1, var2)) {
            if (var1 == 256) {
               this.U.q();
            } else {
               this.P();
            }
         }

         return true;
      }
   }

   @Override
   public void V(char var1) {
      if (this.U.q()) {
         this.U.Q(var1);
      } else {
         for (SettingComponent var6 : this.Q) {
            if (var6.B()) {
               var6.V(var1);
            }
         }
      }
   }

   @Override
   public boolean B() {
      if (!this.U.q() && this.c == ColorDragTarget.NONE) {
         for (SettingComponent var5 : this.Q) {
            if (var5.B()) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   @Override
   public void P() {
      if (this.U.q()) {
         String var4 = this.U.C();
         if (var4.length() == 8) {
            this.B.w((int)Long.parseLong(var4, 16));
         } else if (var4.length() == 6) {
            this.B.H(Integer.parseInt(var4, 16));
         }

         if (var4.length() == 6 || var4.length() == 8) {
            this.B.x.w(false);
            this.A();
         }

         this.U.q();
      }

      for (SettingComponent var5 : this.Q) {
         var5.P();
      }

      this.c = ColorDragTarget.NONE;
   }

   private void f() {
      if (this.B.J()) {
         this.A();
      } else {
         this.B.H(Color.HSBtoRGB(this.O, this.F, this.y));
         this.B.x.w(false);
         this.x = (Integer)this.B.U();
      }
   }

   private int b() {
      return this.B.J() ? this.B.z() : (Integer)this.B.U();
   }

   private void A() {
      int var3 = this.b();
      float[] var4 = Color.RGBtoHSB(var3 >> 16 & 0xFF, var3 >> 8 & 0xFF, var3 & 0xFF, null);
      this.O = var4[0];
      this.F = var4[1];
      this.y = var4[2];
      this.x = var3;
   }

   private static float T(double var0) {
      return (float)Math.clamp(var0, 0.0, 1.0);
   }

   @Override
   public Setting U() {
      return this.D();
   }

   private static int wicJcSOk(int var0, int var1, int var2) {
      return Color.HSBtoRGB((float)var1 / var0, 1.0F, 1.0F);
   }

   private static int xyfpzHNe(int var0, int var1, int var2) {
      return (int)((1.0F - (float)var2 / (var0 - 1)) * 255.0F) << 24 | 16777215;
   }

   private static int NAuBcshc(int var0, int var1, int var2) {
      return (var1 / var0 + var2 / var0) % 2 == 0 ? -3355444 : -1;
   }

   private static int upOIcRfy(int var0, int var1) {
      return 0;
   }

   private static boolean ycWTVyvJ(int var0) {
      return Character.digit(var0, 16) >= 0;
   }
}
