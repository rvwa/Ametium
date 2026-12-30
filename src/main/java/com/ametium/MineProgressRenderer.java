package com.ametium;

import java.util.Objects;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MineProgressRenderer {
   final BlockPos i;
   float Z;
   float d;
   long e;
   float P;
   long n;
   AABB s;
   final SpeedMineModule v;

   MineProgressRenderer(SpeedMineModule var1, BlockPos var2, float var3) {
      Objects.requireNonNull(var1);
      this.v = var1;
      super();
      this.e = -1L;
      this.P = 1.0F;
      this.n = -1L;
      this.i = var2;
      this.Z = var3;
      this.d = var3;
   }

   void G() {
      this.d = this.Z;
   }

   void R(float var1) {
      var1 = Mth.clamp(var1, 0.0F, 1.0F);
      this.e = System.currentTimeMillis();
      this.d = Math.min(this.Z, var1);
      this.Z = var1;
   }

   void l(LevelRenderContext var1, float var2) {
      String var5 = SpeedMineModule.y();
      long var6 = System.currentTimeMillis();
      if (var6 - this.e <= 100L) {
         this.P = 1.0F;
         this.n = -1L;
      } else {
         this.P = 0.0F;
      }

      BlockState var8 = Module.K.level.getBlockState(this.i);
      VoxelShape var9 = var8.getShape(Module.K.level, this.i);
      boolean var10 = var9.isEmpty() || !SpeedMineModule.g(this.i);
      if (var10) {
         if (this.v.l4.v()) {
         }
      } else {
         if (!var9.isEmpty()) {
            this.s = var9.bounds();
         }

         float var11 = Mth.clamp(Mth.lerp(var2, this.d, this.Z), 0.0F, 1.0F);
         int[] var12 = this.v.H(var11);
         EspRenderer.S(var1, new EspBox(this.n(var9, var11), ColorProvider.w(v(var12[0], this.P)), ColorProvider.w(v(var12[1], this.P))), EspShape.Both);
      }
   }

   AABB n(VoxelShape var1, float var2) {
      if (SpeedMineModule.p(this.i)) {
         return (this.s != null ? this.s : new AABB(BlockPos.ZERO)).move(this.i);
      } else {
         AABB var6 = (var1.isEmpty() ? new AABB(BlockPos.ZERO) : var1.bounds()).move(this.i);

         return switch ((SpeedMineAnimation)this.v.t.U()) {
            case Static -> var6;
            case Shrink -> V(var6, 1.0F - var2);
            case Grow -> V(var6, var2);
            case Pulse -> V(var6, Math.abs(2.0F * var2 - 1.0F));
         };
      }
   }

   static int v(int var0, float var1) {
      int var4 = (int)((var0 >>> 24 & 0xFF) * var1);
      return var4 << 24 | var0 & 16777215;
   }

   static AABB V(AABB var0, float var1) {
      Vec3 var2 = var0.getCenter();
      double var3 = var1 * Math.abs(var0.getXsize()) / 2.0;
      double var5 = var1 * Math.abs(var0.getYsize()) / 2.0;
      double var7 = var1 * Math.abs(var0.getZsize()) / 2.0;
      return new AABB(var2.subtract(var3, var5, var7), var2.add(var3, var5, var7));
   }
}
