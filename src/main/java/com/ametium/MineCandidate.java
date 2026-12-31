package com.ametium;

import net.minecraft.core.BlockPos;

public record MineCandidate(BlockPos i, double w, boolean q) {


   double Q() {
      return this.q ? Double.MAX_VALUE : this.w;
   }

   public BlockPos I() {
      return this.i;
   }
}
