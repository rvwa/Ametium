package com.ametium;

import net.minecraft.world.entity.LivingEntity;

public record CrystalTarget(LivingEntity u, double s, CrystalTargetReason h) {


   public double S() {
      return this.s;
   }

   public CrystalTargetReason H() {
      return this.h;
   }
}
