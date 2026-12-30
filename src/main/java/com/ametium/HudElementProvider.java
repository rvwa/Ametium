package com.ametium;

import java.util.List;

public class HudElementProvider implements PanelContentProvider {
   private HudElementProvider() {
   }

   @Override
   public List r() {
      return HudEditorScreen.w();
   }

   public String u(HudElement var1) {
      return var1.M();
   }

   public boolean s(HudElement var1) {
      return var1.r();
   }

   public void f(HudElement var1) {
      var1.z(!var1.r());
   }

   public String a(HudElement var1) {
      return null;
   }

   public List O(HudElement var1) {
      return var1.r();
   }

   @Override
   public List i(Object var1) {
      return this.O((HudElement)var1);
   }

   @Override
   public String D(Object var1) {
      return this.a((HudElement)var1);
   }

   @Override
   public void Y(Object var1) {
      this.f((HudElement)var1);
   }

   @Override
   public boolean V(Object var1) {
      return this.s((HudElement)var1);
   }

   @Override
   public String M(Object var1) {
      return this.u((HudElement)var1);
   }
}
