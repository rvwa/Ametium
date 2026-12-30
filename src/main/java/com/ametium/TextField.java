package com.ametium;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.function.IntPredicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class TextField {
   private final int Y;
   private final IntPredicate R;
   private final Deque m = new ArrayDeque();
   private String W = "";
   private int X;
   private int A = -1;
   private boolean U;
   private long T;
   private int B = -1;

   public TextField(int var1, IntPredicate var2) {
      this.Y = var1;
      this.R = var2;
   }

   public boolean q() {
      return this.U;
   }

   public String C() {
      return this.W;
   }

   public void s(String var1) {
      this.W = var1;
      this.X = this.W.length();
      this.A = -1;
      this.m.clear();
      this.U = true;
   }

   public void q() {
      this.U = false;
      this.A = -1;
      this.m.clear();
   }

   public void O(double var1, boolean var3) {
      SettingComponent.p();
      int var7 = this.z(var1);
      long var8 = System.currentTimeMillis();
      boolean var10 = var7 == this.B && var8 - this.T < 400L;
      this.T = var8;
      this.B = var7;
      if (var10) {
         this.N(var7);
      } else if (var3) {
         if (this.A < 0) {
            this.A = this.X;
         }

         this.X = var7;
      } else {
         this.X = var7;
         this.A = var7;
      }
   }

   public void Q(double var1) {
      if (this.A < 0) {
         this.A = this.X;
      }

      this.X = this.z(var1);
   }

   public boolean y(int var1, int var2) {
      Module[] var5 = SettingComponent.p();
      boolean var6 = (var2 & 10) != 0;
      boolean var7 = (var2 & 1) != 0;
      switch (var1) {
         case 65:
            if (var6) {
               this.A = 0;
               this.X = this.W.length();
            }
            break;
         case 67:
            if (var6 && this.S()) {
               v(this.I());
            }
            break;
         case 86:
            if (var6) {
               this.D(Minecraft.getInstance().keyboardHandler.getClipboard());
            }
            break;
         case 88:
            if (var6 && this.S()) {
               v(this.I());
               this.i();
               this.z();
            }
            break;
         case 90:
            if (var6 && !this.m.isEmpty()) {
               TextFieldState var8 = (TextFieldState)this.m.pop();
               this.W = var8.oV();
               this.X = var8.zf();
               this.A = -1;
            }
            break;
         case 256:
         case 257:
         case 335:
            return true;
         case 259:
            this.Q(var6 ? this.a(this.X) : this.X - 1);
            break;
         case 261:
            this.Q(var6 ? this.m(this.X) : this.X + 1);
            break;
         case 262:
            this.S(var6 ? this.m(this.X) : this.X + 1, var7, false);
            break;
         case 263:
            this.S(var6 ? this.a(this.X) : this.X - 1, var7, true);
            break;
         case 268:
            this.S(0, var7, true);
            break;
         case 269:
            this.S(this.W.length(), var7, false);
      }

      return false;
   }

   public void Q(char var1) {
      if (this.R.test(var1)) {
         this.D(String.valueOf(var1));
      }
   }

   public void z(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
      if (this.S()) {
         int var9 = var2 + this.I(Math.min(this.A, this.X));
         int var10 = var2 + this.I(Math.max(this.A, this.X));
         var1.fill(var9, var3 + 1, var10, var3 + var4 - 1, -2144101889);
      }

      UiRenderer.Z(var1, this.W, var2, var3 + 2, var5);
      boolean var11 = System.currentTimeMillis() / 500L % 2L == 0L;
      if (var11) {
         int var12 = var2 + this.I(this.X);
         var1.fill(var12, var3 + 1, var12 + 1, var3 + var4 - 1, -1);
      }
   }

   private void D(String var1) {
      Module[] var4 = SettingComponent.p();
      StringBuilder var5 = new StringBuilder();
      var1.chars().filter(this.R).forEach(TextField::fORpmMRq);
      if (!var5.isEmpty()) {
         this.i();
         if (this.S()) {
            this.z();
         }

         int var6 = this.Y - this.W.length();
         String var7 = var5.length() > var6 ? var5.substring(0, Math.max(0, var6)) : var5.toString();
         this.W = this.W.substring(0, this.X) + var7 + this.W.substring(this.X);
         this.X = this.X + var7.length();
         this.A = -1;
      }
   }

   private void Q(int var1) {
      this.i();
      if (this.S()) {
         this.z();
      } else {
         var1 = Math.clamp((long)var1, 0, this.W.length());
         int var5 = Math.min(this.X, var1);
         int var6 = Math.max(this.X, var1);
         this.W = this.W.substring(0, var5) + this.W.substring(var6);
         this.X = var5;
      }
   }

   private void S(int var1, boolean var2, boolean var3) {
      Module[] var6 = SettingComponent.p();
      if (var2) {
         if (this.A < 0) {
            this.A = this.X;
         }

         this.X = Math.clamp((long)var1, 0, this.W.length());
      } else if (this.S()) {
         this.X = var3 ? Math.min(this.A, this.X) : Math.max(this.A, this.X);
         this.A = -1;
      } else {
         this.X = Math.clamp((long)var1, 0, this.W.length());
         this.A = -1;
      }
   }

   private boolean S() {
      return this.A >= 0 && this.A != this.X;
   }

   private String I() {
      return this.W.substring(Math.min(this.A, this.X), Math.max(this.A, this.X));
   }

   private void z() {
      int var1 = Math.min(this.A, this.X);
      this.W = this.W.substring(0, var1) + this.W.substring(Math.max(this.A, this.X));
      this.X = var1;
      this.A = -1;
   }

   private void i() {
      if (this.m.size() >= 50) {
         this.m.removeLast();
      }

      this.m.push(new TextFieldState(this.W, this.X));
   }

   private void N(int var1) {
      if (!this.W.isEmpty()) {
         int var5 = Math.min(var1, this.W.length() - 1);
         if (!u(this.W.charAt(var5)) && var5 > 0) {
            var5--;
         }

         this.A = var5;
         this.X = var5;

         while (this.A > 0 && u(this.W.charAt(this.A - 1))) {
            this.A--;
         }

         while (this.X < this.W.length() && u(this.W.charAt(this.X))) {
            this.X++;
         }
      }
   }

   private int a(int var1) {
      SettingComponent.p();
      int var5 = var1;

      while (var5 > 0 && !u(this.W.charAt(var5 - 1))) {
         var5--;
      }

      while (var5 > 0 && u(this.W.charAt(var5 - 1))) {
         var5--;
      }

      return var5;
   }

   private int m(int var1) {
      SettingComponent.p();
      int var5 = var1;

      while (var5 < this.W.length() && !u(this.W.charAt(var5))) {
         var5++;
      }

      while (var5 < this.W.length() && u(this.W.charAt(var5))) {
         var5++;
      }

      return var5;
   }

   private static boolean u(char var0) {
      return Character.isLetterOrDigit(var0) || var0 == '_';
   }

   private int z(double var1) {
      SettingComponent.p();
      double var6 = 0.0;

      for (int var8 = 0; var8 < this.W.length(); var8++) {
         double var9 = AmetiumFonts.H(String.valueOf(this.W.charAt(var8)));
         if (var1 < var6 + var9 / 2.0) {
            return var8;
         }

         var6 += var9;
      }

      return this.W.length();
   }

   private int I(int var1) {
      return AmetiumFonts.H(this.W.substring(0, Math.clamp((long)var1, 0, this.W.length())));
   }

   private static void v(String var0) {
      Minecraft.getInstance().keyboardHandler.setClipboard(var0);
   }

   private static void fORpmMRq(StringBuilder var0, int var1) {
      var0.append((char)var1);
   }
}
