package com.ametium;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;

public enum CrystalTargetReason {
   NONE(false),
   INTERSECTION(false),
   POP(true),
   KILL(true);

   final boolean s;

   private CrystalTargetReason(boolean var3) {
      this.s = var3;
   }

   static CrystalTargetReason v(LivingEntity var0, double var1) {
      boolean var6 = var1 >= AutoCrystalModule.D(var0);
      boolean var7 = var0.getOffhandItem().is(Items.TOTEM_OF_UNDYING) || var0.getMainHandItem().is(Items.TOTEM_OF_UNDYING);
      return var6 ? (var7 ? POP : KILL) : NONE;
   }

   boolean g() {
      return this == KILL;
   }
}
