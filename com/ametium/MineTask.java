package com.ametium;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public record MineTask() {
   private final BlockPos j;
   private final Direction x;
   private final boolean g;
   private final long b;

   MineTask(BlockPos var1, Direction var2, boolean var3, long var4) {
      this.j = var1;
      this.x = var2;
      this.g = var3;
      this.b = var4;
   }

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
