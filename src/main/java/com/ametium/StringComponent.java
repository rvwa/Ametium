package com.ametium;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public class StringComponent extends SettingComponent {
   private final StringSetting e;
   private final TextField m;
   private static final String b = ": ";

   StringComponent(StringSetting var1) {
      this.e = var1;
      this.m = new TextField(var1.C(), StringComponent::cLfYmaRz);
   }

   public StringSetting i() {
      return this.e;
   }

   private int V() {
      return this.N + UiRenderer.B(this.e.f());
   }

   @Override
   protected void X(GuiGraphicsExtractor var1, int var2, int var3) {
      int var7 = this.m.q() ? -1 : -7500403;
      if (this.m.q()) {
         UiRenderer.s(var1, this.e.f() + b, this.N, this.I, var7);
         this.m.z(var1, this.V(), this.I, this.P(), var7);
      } else {
         UiRenderer.Z(var1, this.e.f(), (String)this.e.U(), this.N, this.I, var7, var7);
      }
   }

   @Override
   public boolean S(double var1, double var3, int var5, boolean var6) {
      if (var5 != 0) {
         return false;
      } else {
         if (!this.m.q()) {
            this.m.s((String)this.e.U());
         }

         this.m.O(var1 - this.V(), var6);
         return true;
      }
   }

   @Override
   public void J(double var1, double var3) {
      if (this.m.q()) {
         this.m.Q(var1 - this.V());
      }
   }

   @Override
   public boolean S(int var1, int var2) {
      if (this.m.y(var1, var2)) {
         if (var1 == 256) {
            this.m.q();
         } else {
            this.P();
         }
      }

      return true;
   }

   @Override
   public void V(char var1) {
      this.m.Q(var1);
   }

   @Override
   public boolean B() {
      return this.m.q();
   }

   @Override
   public void P() {
      this.e.w(this.m.C());
      this.m.q();
   }

   @Override
   public Setting U() {
      return this.i();
   }

   private static boolean cLfYmaRz(int var0) {
      return var0 >= 32 && var0 != 127;
   }
}
