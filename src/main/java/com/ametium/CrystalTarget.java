package com.ametium;

import net.minecraft.world.entity.LivingEntity;

public record CrystalTarget() {
   private final LivingEntity u;
   private final double s;
   private final CrystalTargetReason h;

   CrystalTarget(LivingEntity var1, double var2, CrystalTargetReason var4) {
      this.u = var1;
      this.s = var2;
      this.h = var4;
   }

   public double S() {
      return this.s;
   }

   public CrystalTargetReason H() {
      return this.h;
   }
}
