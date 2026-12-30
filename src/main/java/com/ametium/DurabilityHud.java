package com.ametium;

import net.minecraft.world.item.ItemStack;

public class DurabilityHud extends TextHudElement {
   private final BooleanSetting m = (BooleanSetting)this.k(new BooleanSetting("Percent", true));

   public DurabilityHud() {
      super("Durability", 0, 0, 0, D(8), false);
   }

   @Override
   protected String O() {
      return "Durability";
   }

   @Override
   protected String Z(boolean var1) {
      if (!var1) {
         return "1561/2031";
      } else {
         ItemStack var5 = v.player.getMainHandItem();
         if (!var5.isDamageableItem()) {
            return "-";
         } else {
            int var6 = var5.getMaxDamage();
            return var6 - var5.getDamageValue() + "/" + var6;
         }
      }
   }

   @Override
   protected String Q(boolean var1) {
      if (!this.m.v()) {
         return "";
      } else if (!var1) {
         return " (77%)";
      } else {
         ItemStack var5 = v.player.getMainHandItem();
         if (!var5.isDamageableItem()) {
            return "";
         } else {
            int var6 = var5.getMaxDamage();
            return " (" + Math.round((var6 - var5.getDamageValue()) * 100.0F / var6) + "%)";
         }
      }
   }
}
