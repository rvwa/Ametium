package com.ametium;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public abstract class HudElement {
   protected static final Minecraft v = Minecraft.getInstance();
   private final String i;
   private final List k = new ArrayList();
   private boolean y;
   private int X;
   private int J;
   private int U;
   private int V;
   protected int A;
   protected int R;
   protected int q;
   protected int N;
   private static String[] s;

   protected HudElement(String var1, int var2, int var3, int var4, int var5, boolean var6) {
      this.i = var1;
      this.X = var2;
      this.J = var3;
      this.U = var4;
      this.V = var5;
      this.y = var6;
   }

   protected Setting N(Setting var1) {
      this.k.add(var1);
      return var1;
   }

   protected Setting j(int var1, Setting var2) {
      this.k.add(var1, var2);
      return var2;
   }

   protected static ColorSetting X(String var0) {
      ColorSetting var1 = new ColorSetting(var0, (Integer)ColorSetting.L.U());
      var1.d.w(true);
      return var1;
   }

   protected static int D(int var0) {
      return 12 + var0 * 11;
   }

   protected static int w(int var0) {
      return -var0 * 11;
   }

   public final void n(GuiGraphicsExtractor var1, boolean var2) {
      AmetiumFonts.T(((HUDModule)ModuleManager.O(HUDModule.class)).v());

      try {
         this.K(var2);
         int var5 = Q();
         int var6 = x();
         this.A = Math.clamp((long)(L(this.X, var5, this.q) + this.U), 0, Math.max(0, var5 - this.q));
         this.R = Math.clamp((long)(L(this.J, var6, this.N) + this.V), 0, Math.max(0, var6 - this.N));
         this.G(var1, var2);
      } finally {
         AmetiumFonts.T(null);
      }

      if (var2) {
         var1.fill(this.A, this.R, this.A + this.q, this.R + this.N, 855638016);
      }
   }

   protected abstract void K(boolean var1);

   protected abstract void G(GuiGraphicsExtractor var1, boolean var2);

   protected boolean d() {
      return this.X == 2;
   }

   protected boolean G() {
      return this.X == 1;
   }

   protected boolean z() {
      return this.J == 2;
   }

   protected int k(int var1) {
      if (this.d()) {
         return this.A + this.q - var1;
      } else {
         return this.G() ? this.A + (this.q - var1) / 2 : this.A;
      }
   }

   private static int L(int var0, int var1, int var2) {
      return switch (var0) {
         case 1 -> (var1 - var2) / 2;
         case 2 -> var1 - var2;
         default -> 0;
      };
   }

   private static int H(int var0, int var1) {
      if (var0 < var1 / 3) {
         return 0;
      } else {
         return var0 > var1 * 2 / 3 ? 2 : 1;
      }
   }

   protected static int Q() {
      return v.getWindow().getGuiScaledWidth();
   }

   protected static int x() {
      return v.getWindow().getGuiScaledHeight();
   }

   public boolean N(double var1, double var3) {
      return var1 >= this.A && var1 <= this.A + this.q && var3 >= this.R && var3 <= this.R + this.N;
   }

   public String M() {
      return this.i;
   }

   public List r() {
      return this.k;
   }

   public boolean r() {
      return this.y;
   }

   public void z(boolean var1) {
      this.y = var1;
   }

   public int v() {
      return this.A;
   }

   public int d() {
      return this.R;
   }

   public void p(int var1, int var2) {
      int var3 = Q();
      int var4 = x();
      this.X = H(var1 + this.q / 2, var3);
      this.J = H(var2 + this.N / 2, var4);
      this.U = var1 - L(this.X, var3, this.q);
      this.V = var2 - L(this.J, var4, this.N);
      this.A = var1;
      this.R = var2;
   }

   public int T() {
      return this.X;
   }

   public int t() {
      return this.J;
   }

   public int u() {
      return this.U;
   }

   public int A() {
      return this.V;
   }

   public void t(int var1, int var2, int var3, int var4) {
      this.X = Math.clamp((long)var1, 0, 2);
      this.J = Math.clamp((long)var2, 0, 2);
      this.U = var3;
      this.V = var4;
   }

   public static String[] Y() {
      return s;
   }
}
