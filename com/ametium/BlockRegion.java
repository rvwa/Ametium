package com.ametium;

import java.util.function.Consumer;
import net.minecraft.core.BlockPos;

public class BlockRegion {
   BlockPos T;
   BlockPos x;
   int Y;

   BlockRegion() {
   }

   void Z() {
      BlockPos var1 = this.T;
      this.T = this.x;
      this.x = var1;
   }

   void u(int var1, Consumer var2) {
      if (this.Y <= var1 || this.T == null) {
         var2.accept(this);
         this.Y = var1;
      }
   }
}
