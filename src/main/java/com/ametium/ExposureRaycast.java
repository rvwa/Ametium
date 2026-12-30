package com.ametium;

import java.util.Collection;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;

public class ExposureRaycast {
   final Vec3 F;
   final Vec3 e;
   final CollisionContext z;
   final Collection m;
   final BlockPos I;
   final boolean d;

   ExposureRaycast(Vec3 var1, Vec3 var2, CollisionContext var3, Collection var4, BlockPos var5, boolean var6) {
      this.F = var1;
      this.e = var2;
      this.z = var3;
      this.m = var4;
      this.I = var5;
      this.d = var6;
   }

   int y(BlockPos var1, BlockState var2) {
      if (this.m != null && !this.m.isEmpty() && this.m.contains(var1)) {
         return 1;
      } else if (this.I != null && this.I.equals(var1)) {
         return 2;
      } else {
         return this.d && var2.getBlock().getExplosionResistance() < 600.0F ? 1 : 0;
      }
   }
}
