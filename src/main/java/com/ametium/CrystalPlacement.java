package com.ametium;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;

public record CrystalPlacement(BlockPos r, LivingEntity t, double z, CrystalPlaceCheck n) {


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
