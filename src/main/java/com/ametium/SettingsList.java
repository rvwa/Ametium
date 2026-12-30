package com.ametium;

import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class SettingsList {
   private final List S;

   public SettingsList(List var1) {
      this.S = var1.stream().map(SettingComponent::Y).toList();
   }

   private List t() {
      return this.S.stream().filter(SettingsList::MYPbybIf).toList();
   }

   public int I() {
      return this.t().stream().mapToInt(SettingComponent::P).sum();
   }

   public void c(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6) {
      SettingComponent.p();

      for (SettingComponent var11 : this.t()) {
         var11.q(var1, var2, var3, var4, var5, var6);
         var3 += var11.P();
      }
   }

   public void Z(double var1, double var3) {
      SettingComponent.p();

      for (SettingComponent var9 : this.S) {
         if (var9.B() && !var9.p(var1, var3)) {
            var9.P();
         }
      }
   }

   public boolean S(double var1, double var3, int var5, boolean var6) {
      SettingComponent.p();
      this.Z(var1, var3);

      for (SettingComponent var11 : this.t()) {
         if (var11.p(var1, var3)) {
            return var11.S(var1, var3, var5, var6);
         }
      }

      return false;
   }

   public void Q(double var1, double var3) {
      SettingComponent.p();

      for (SettingComponent var9 : this.t()) {
         var9.J(var1, var3);
      }
   }

   public boolean F(double var1, double var3, double var5) {
      SettingComponent.p();

      for (SettingComponent var11 : this.t()) {
         if (var11.p(var1, var3)) {
            return var11.g(var1, var3, var5);
         }
      }

      return false;
   }

   public void V() {
      this.S.forEach(SettingComponent::R);
   }

   public boolean G(int var1, int var2) {
      SettingComponent.p();

      for (SettingComponent var7 : this.S) {
         if (var7.B()) {
            return var7.S(var1, var2);
         }
      }

      return false;
   }

   public void f(char var1) {
      SettingComponent.p();

      for (SettingComponent var6 : this.S) {
         if (var6.B()) {
            var6.V(var1);
         }
      }
   }

   public boolean o() {
      return this.S.stream().anyMatch(SettingComponent::B);
   }

   public void v() {
      SettingComponent.p();

      for (SettingComponent var5 : this.S) {
         if (var5.B()) {
            var5.P();
         }
      }
   }

   private static boolean MYPbybIf(SettingComponent var0) {
      return var0.U().z();
   }
}
