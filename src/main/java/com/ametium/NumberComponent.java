package com.ametium;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public class NumberComponent extends SettingComponent {
   private final NumberSetting r;
   private final TextField C;
   private boolean e;
   private static final String b = ": ";

   NumberComponent(NumberSetting var1) {
      this.r = var1;
      this.C = new TextField(12, NumberComponent::SVnshdlY);
   }

   public NumberSetting Y() {
      return this.r;
   }

   private String Q() {
      return this.r.a((Double)this.r.U());
   }

   private int A() {
      return this.N + UiRenderer.B(this.r.f());
   }

   private double l() {
      return ((Double)this.r.U() - this.r.C()) / (this.r.l() - this.r.C());
   }

   @Override
   protected void X(GuiGraphicsExtractor var1, int var2, int var3) {
      Module[] var6 = SettingComponent.p();
      UiRenderer.V(var1, this.N, this.I, this.D, this.l());
      if (this.C.q()) {
         UiRenderer.s(var1, this.r.f() + b, this.N, this.I, -2039584);
         this.C.z(var1, this.A(), this.I, this.P(), -1);
      } else {
         UiRenderer.Z(var1, this.r.f(), this.Q(), this.N, this.I, -2039584, -4671304);
      }
   }

   @Override
   public boolean S(double var1, double var3, int var5, boolean var6) {
      if (var5 == 1) {
         if (this.C.q()) {
            this.P();
            return true;
         }

         if (var1 >= this.A() - 2 && var1 < this.A() + AmetiumFonts.H(this.Q()) + 2) {
            this.C.s(this.Q());
            return true;
         }
      } else if (var5 != 0) {
         return false;
      }

      if (this.C.q()) {
         this.C.O(var1 - this.A(), var6);
         return true;
      } else {
         this.e = true;
         this.J(var1, var3);
         return true;
      }
   }

   @Override
   public void J(double var1, double var3) {
      if (this.C.q()) {
         this.C.Q(var1 - this.A());
      } else if (this.e) {
         double var8 = Math.clamp((var1 - this.N) / this.D, 0.0, 1.0);
         double var10 = this.r.C() + var8 * (this.r.l() - this.r.C());
         this.r.G(this.r.S() ? Math.round(var10 * 10.0) / 10.0 : var10);
      }
   }

   @Override
   public void R() {
      this.e = false;
   }

   @Override
   public boolean S(int var1, int var2) {
      if (!this.C.q()) {
         return false;
      } else {
         if (this.C.y(var1, var2)) {
            if (var1 == 256) {
               this.C.q();
            } else {
               this.P();
            }
         }

         return true;
      }
   }

   @Override
   public void V(char var1) {
      if (var1 != '.' || !this.C.C().contains(".")) {
         this.C.Q(var1);
      }
   }

   @Override
   public boolean B() {
      return this.e || this.C.q();
   }

   @Override
   public void P() {
      Module[] var3 = SettingComponent.p();
      this.e = false;
      if (this.C.q()) {
         try {
            this.r.G(Double.parseDouble(this.C.C()));
         } catch (NumberFormatException var5) {
         }

         this.C.q();
      }
   }

   @Override
   public Setting U() {
      return this.Y();
   }

   private static boolean SVnshdlY(NumberSetting var0, int var1) {
      return Character.isDigit(var1) || var1 == 46 && var0.S() || var1 == 45 && var0.C() < 0.0;
   }
}
