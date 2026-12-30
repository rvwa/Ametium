package com.ametium;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public record ItemFilter() {
   private final Item vv;
   private final String xe;
   private final int hf;

   ItemFilter(Item var1, String var2, int var3) {
      this.vv = var1;
      this.xe = var2;
      this.hf = var3;
   }

   boolean a(ItemStack var1) {
      return !var1.isEmpty() && var1.is(this.vv) ? this.xe == null || this.xe.equals(InvenManagerModule.h(var1)) : false;
   }

   int H() {
      return Math.max(1, Math.min(this.hf, this.vv.getDefaultMaxStackSize()));
   }

   String X() {
      return BuiltInRegistries.ITEM.getKey(this.vv) + "|" + (this.xe == null ? "*" : this.xe);
   }

   public String Xe() {
      return this.xe;
   }

   public int Hf() {
      return this.hf;
   }
}
