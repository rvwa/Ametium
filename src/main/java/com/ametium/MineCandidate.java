package com.ametium;

import net.minecraft.core.BlockPos;

public record MineCandidate() {
   private final BlockPos i;
   private final double w;
   private final boolean q;

   MineCandidate(BlockPos var1, double var2, boolean var4) {
      this.i = var1;
      this.w = var2;
      this.q = var4;
   }

   double Q() {
      return this.q ? Double.MAX_VALUE : this.w;
   }

   public BlockPos I() {
      return this.i;
   }
}
