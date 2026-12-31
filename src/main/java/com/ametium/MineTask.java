package com.ametium;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public record MineTask(BlockPos j, Direction x, boolean g, long b) {


   public BlockPos J() {
      return this.j;
   }

   public Direction X() {
      return this.x;
   }

   public long B() {
      return this.b;
   }
}
