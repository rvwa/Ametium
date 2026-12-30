package com.ametium;

import java.util.Comparator;
import java.util.List;
import java.util.Set;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class RegistryListComponent extends SettingComponent {
   private final RegistryListSetting b;
   private final TextField j = new TextField(32, RegistryListComponent::hieaXLud);
   private List w;
   private List U = List.of();
   private String q;
   private int T;
   private int u;
   private boolean z;

   RegistryListComponent(RegistryListSetting var1) {
      this.b = var1;
   }

   public RegistryListSetting P() {
      return this.b;
   }

   private List b() {
      return this.w.stream().filter(this.b::A).toList();
   }

   private void t() {
      if (this.w == null) {
         this.w = this.b.y().stream().sorted(Comparator.comparing(this::U)).toList();
      }

      String var4 = this.j.C().toLowerCase();
      this.U = this.w.stream().filter(this::QBYJiReO).filter(this::EzfyMCeg).toList();
      this.q = this.j.C();
      this.T = Math.clamp((long)this.T, 0, Math.max(0, this.U.size() - 5));
      this.u = Math.clamp((long)this.u, 0, Math.max(0, this.N() - 5));
   }

   private String U(Object var1) {
      return this.b.Q(var1).getString();
   }

   private int N() {
      return ((Set)this.b.U()).size();
   }

   private int k() {
      return Math.min(5, this.N());
   }

   private int m() {
      return Math.min(5, this.U.size());
   }

   private int f() {
      return this.I + 14;
   }

   private int G() {
      return this.f() + 14 + 2;
   }

   private int o() {
      return this.G() + 14 * this.k();
   }

   private int x() {
      return this.o() + (this.N() > 0 ? 3 : 0);
   }

   private int H() {
      return this.N + 7;
   }

   @Override
   public int P() {
      return !this.z ? 14 : this.x() - this.I + 14 * Math.max(1, this.m()) + 2;
   }

   @Override
   protected void X(GuiGraphicsExtractor var1, int var2, int var3) {
      SettingComponent.p();
      UiRenderer.Z(var1, this.b.f(), String.valueOf(this.N()), this.N, this.I, -4539718, -4671304);
      UiRenderer.Y(var1, this.N + this.D, this.I, this.z, -4473925);
      if (this.z) {
         if (!this.j.C().equals(this.q)) {
            this.t();
         }

         int var7 = this.f();
         var1.fill(this.N + 3, var7 + 1, this.N + this.D - 3, var7 + 14 - 1, 1493172224);
         if (this.j.q()) {
            this.j.z(var1, this.H(), var7, 14, -1);
         } else {
            UiRenderer.Z(var1, this.j.C().isEmpty() ? "Search..." : this.j.C(), this.H(), var7 + 2, -7500403);
         }

         List var8 = this.b();
         int var9 = this.G();

         for (int var10 = this.u; var10 < this.u + this.k(); var10++) {
            this.g(var1, var8.get(var10), var9, "-", var2, var3);
            var9 += 14;
         }

         this.C(var1, this.G(), this.N(), this.u);
         if (this.N() > 0) {
            var1.fill(this.N + 4, this.o() + 1, this.N + this.D - 4, this.o() + 2, 536870911);
         }

         var9 = this.x();
         if (this.U.isEmpty()) {
            UiRenderer.s(var1, "No results", this.N + 2, var9, -7500403);
         }

         for (int var12 = this.T; var12 < this.T + this.m(); var12++) {
            this.g(var1, this.U.get(var12), var9, "+", var2, var3);
            var9 += 14;
         }

         this.C(var1, this.x(), this.U.size(), this.T);
      }
   }

   private void g(GuiGraphicsExtractor var1, Object var2, int var3, String var4, int var5, int var6) {
      boolean var10 = var5 >= this.N && var5 < this.N + this.D && var6 >= var3 && var6 < var3 + 14;
      if (var10) {
         var1.fill(this.N, var3, this.N + this.D, var3 + 14, 184549375);
      }

      int var11 = !this.b.A(var2) && !var10 ? -7500403 : -1;
      UiRenderer.s(var1, i(this.U(var2), this.D - 5 - 16), this.N + 2, var3, var11);
      UiRenderer.x(var1, var4, this.N, var3, this.D, var11);
   }

   private void C(GuiGraphicsExtractor var1, int var2, int var3, int var4) {
      if (var3 > 5) {
         byte var8 = 70;
         int var9 = this.N + this.D - 1;
         var1.fill(var9, var2, var9 + 1, var2 + var8, 352321535);
         int var10 = Math.max(6, Math.round((float)(var8 * 5) / var3));
         int var11 = var2 + Math.round((float)((var8 - var10) * var4) / (var3 - 5));
         var1.fill(var9, var11, var9 + 1, var11 + var10, -1);
      }
   }

   private static String i(String var0, int var1) {
      if (AmetiumFonts.H(var0) <= var1) {
         return var0;
      } else {
         while (!var0.isEmpty() && AmetiumFonts.H(var0 + "..") > var1) {
            var0 = var0.substring(0, var0.length() - 1);
         }

         return var0 + "..";
      }
   }

   @Override
   public boolean S(double var1, double var3, int var5, boolean var6) {
      Module[] var9 = SettingComponent.p();
      if (var5 != 0) {
         return false;
      } else if (var3 < this.f()) {
         this.z = !this.z;
         this.j.q();
         if (this.z) {
            this.t();
         }

         return true;
      } else if (var3 < this.G()) {
         if (!this.j.q()) {
            this.j.s(this.j.C());
         }

         this.j.O(var1 - this.H(), var6);
         return true;
      } else {
         this.j.q();
         if (var3 < this.o()) {
            int var12 = this.u + (int)((var3 - this.G()) / 14.0);
            List var11 = this.b();
            if (var12 < var11.size()) {
               this.b.v(var11.get(var12));
            }

            this.t();
            return true;
         } else {
            if (var3 >= this.x()) {
               int var10 = this.T + (int)((var3 - this.x()) / 14.0);
               if (var10 < this.T + this.m()) {
                  this.b.b(this.U.get(var10));
                  this.t();
               }
            }

            return true;
         }
      }
   }

   @Override
   public boolean g(double var1, double var3, double var5) {
      if (!this.z) {
         return false;
      } else {
         int var10 = (int)Math.signum(var5);
         if (var3 >= this.G() && var3 < this.o()) {
            this.u = Math.clamp((long)(this.u - var10), 0, Math.max(0, this.N() - 5));
            return true;
         } else if (var3 >= this.x()) {
            this.T = Math.clamp((long)(this.T - var10), 0, Math.max(0, this.U.size() - 5));
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   public void J(double var1, double var3) {
      if (this.j.q()) {
         this.j.Q(var1 - this.H());
      }
   }

   @Override
   public boolean S(int var1, int var2) {
      if ((var1 == 257 || var1 == 335) && this.j.q()) {
         if (!this.U.isEmpty()) {
            this.b.b(this.U.getFirst());
            this.t();
         }

         return true;
      } else {
         if (this.j.y(var1, var2)) {
            if (var1 == 256) {
               this.j.s("");
            }

            this.j.q();
         }

         return true;
      }
   }

   @Override
   public void V(char var1) {
      this.j.Q(var1);
   }

   @Override
   public boolean B() {
      return this.j.q();
   }

   @Override
   public void P() {
      this.j.q();
   }

   @Override
   public Setting U() {
      return this.P();
   }

   private boolean EzfyMCeg(String var1, Object var2) {
      return var1.isEmpty() || this.U(var2).toLowerCase().contains(var1) || this.b.T(var2).contains(var1);
   }

   private boolean QBYJiReO(Object var1) {
      return !this.b.A(var1);
   }

   private static boolean hieaXLud(int var0) {
      return var0 >= 32 && var0 != 127;
   }
}
