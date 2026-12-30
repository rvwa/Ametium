package com.ametium;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;

public record CrystalPlacement() {
   private final BlockPos r;
   private final LivingEntity t;
   private final double z;
   private final CrystalPlaceCheck n;

   CrystalPlacement(BlockPos var1, LivingEntity var2, double var3, CrystalPlaceCheck var5) {
      this.r = var1;
      this.t = var2;
      this.z = var3;
      this.n = var5;
   }

   CrystalPlacement f(CrystalPlacement var1) {
      if (var1 == null) {
         return this;
      } else if (this.n.ordinal() < var1.n.ordinal()) {
         return this;
      } else if (this.n.ordinal() > var1.n.ordinal()) {
         return var1;
      } else {
         return var1.z > this.z ? var1 : this;
      }
   }

   public BlockPos R() {
      return this.r;
   }

   public LivingEntity T() {
      return this.t;
   }

   public double Z() {
      return this.z;
   }
}
