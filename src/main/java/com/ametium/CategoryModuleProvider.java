package com.ametium;

import java.util.List;
import java.util.Objects;

public class CategoryModuleProvider implements PanelContentProvider {
   private final Category r;
   final ClickGuiScreen h;

   CategoryModuleProvider(ClickGuiScreen var1, Category var2) {
      Objects.requireNonNull(var1);
      this.h = var1;
      super();
      this.r = var2;
   }

   @Override
   public List r() {
      String var1 = this.h.z.C().toLowerCase();
      return ModuleManager.E(this.r).stream().filter(CategoryModuleProvider::CiLQbyLP).toList();
   }

   public String L(Module var1) {
      return var1.u();
   }

   public boolean R(Module var1) {
      return var1.u();
   }

   public void G(Module var1) {
      var1.V();
   }

   public String i(Module var1) {
      UiRenderer.Q();
      int var5 = (Integer)var1.I().U();
      return var5 == -1 ? null : KeyNames.O(var5);
   }

   public List Q(Module var1) {
      return var1.d();
   }

   @Override
   public List i(Object var1) {
      return this.Q((Module)var1);
   }

   @Override
   public String D(Object var1) {
      return this.i((Module)var1);
   }

   @Override
   public void Y(Object var1) {
      this.G((Module)var1);
   }

   @Override
   public boolean V(Object var1) {
      return this.R((Module)var1);
   }

   @Override
   public String M(Object var1) {
      return this.L((Module)var1);
   }

   private static boolean CiLQbyLP(String var0, Module var1) {
      return var1.u().toLowerCase().contains(var0);
   }
}
