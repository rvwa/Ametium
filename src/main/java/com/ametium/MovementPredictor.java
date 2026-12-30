package com.ametium;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.function.ToDoubleFunction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MovementPredictor {
   private final Player z;
   private final Deque p = new ArrayDeque(10);
   private final List h = new ArrayList();
   private double H = Double.NaN;
   private double q;
   private double w;

   MovementPredictor(Player var1) {
      this.z = var1;
   }

   synchronized AABB M(int var1) {
      return this.h.isEmpty() ? this.z.getBoundingBox() : (AABB)this.h.get(Math.min(var1, this.h.size() - 1));
   }

   synchronized void m() {
      SpeedMineModule.y();
      double var4 = this.z.getX();
      double var6 = this.z.getY();
      double var8 = this.z.getZ();
      if (var4 != this.H || var6 != this.q || var8 != this.w) {
         this.H = var4;
         this.q = var6;
         this.w = var8;
         this.h.clear();
         double var10 = var4 - this.z.xo;
         double var12 = var6 - this.z.yo;
         double var14 = var8 - this.z.zo;
         double[] var16 = (double[])this.p.peekLast();
         double var17 = var16 == null ? 0.0 : var10 - var16[0];
         double var19 = var16 == null ? 0.0 : var14 - var16[2];
         if (this.p.size() >= 10) {
            this.p.pollFirst();
         }

         this.p.addLast(new double[]{var10, var12, var14, var17, var19});
         var10 = this.z(MovementPredictor::dMoPEmpR);
         var14 = this.z(MovementPredictor::TrFHtKKo);
         double var21 = this.z.isFallFlying() ? 1.8F : 0.60222F;
         double var23 = this.z.isShiftKeyDown() ? 0.08619F : 0.2873F;
         double var25 = Math.hypot(var10, var14);
         if (var25 > 1.0E-4) {
            double var27 = Mth.clamp(var25, var23, var21);
            var10 = var10 / var25 * var27;
            var14 = var14 / var25 * var27;
         } else {
            var10 = 0.0;
            var14 = 0.0;
         }

         if (this.N() && var12 > 0.0) {
            var12 = -0.0784F;
         }

         AABB var44 = AutoCrystalModule.C(this.z);
         if (var25 < 1.0E-4 && Math.abs(var12) < 0.01) {
            this.h.addAll(Collections.nCopies(20, var44));
         } else {
            double var28 = this.p.stream().mapToDouble(MovementPredictor::qdZYpOqk).average().orElse(0.0);
            double var30 = this.p.stream().mapToDouble(MovementPredictor::pCspUZZW).average().orElse(0.0);

            for (int var32 = 0; var32 < 20; var32++) {
               boolean var33 = Module.K.level.getBlockCollisions(this.z, var44.move(0.0, -0.01, 0.0)).iterator().hasNext();
               double var34 = var33 ? 0.54 : 0.98;
               double var36 = Math.max(0.0, 1.0 - var32 * 0.15);
               var10 = (var10 + var28 * var36) * var34;
               var14 = (var14 + var30 * var36) * var34;
               double var38 = Math.hypot(var10, var14);
               if (var38 > var21) {
                  var10 = var10 / var38 * var21;
                  var14 = var14 / var38 * var21;
               }

               var12 = var33 ? -0.0784F : (this.z.isFallFlying() ? var12 : (var12 - 0.08) * 0.98);
               var44 = this.x(var44, var10, var12, var14);
               this.h.add(var44);
            }
         }
      }
   }

   private double z(ToDoubleFunction var1) {
      String var4 = SpeedMineModule.y();
      if (this.p.isEmpty()) {
         return 0.0;
      } else {
         double var5 = 0.0;
         double var7 = 0.0;
         int var9 = 1;

         for (double[] var11 : this.p) {
            var5 += var1.applyAsDouble(var11) * var9;
            var7 += var9++;
         }

         return var5 / var7;
      }
   }

   private boolean N() {
      return !Module.K.level.noBlockCollision(this.z, this.z.getBoundingBox().expandTowards(0.0, -0.1, 0.0));
   }

   private AABB x(AABB var1, double var2, double var4, double var6) {
      SpeedMineModule.y();
      ArrayList var11 = new ArrayList();

      for (VoxelShape var13 : Module.K.level.getBlockCollisions(this.z, var1.expandTowards(var2, var4, var6))) {
         var11.add(var13);
      }

      if (var11.isEmpty()) {
         return var1.move(var2, var4, var6);
      } else {
         AABB var14 = var1;
         if (var4 != 0.0) {
            var4 = Shapes.collide(Axis.Y, var1, var11, var4);
            if (var4 != 0.0) {
               var1 = var1.move(0.0, var4, 0.0);
            }
         }

         boolean var15 = Math.abs(var2) < Math.abs(var6);
         if (var15 && var6 != 0.0) {
            var6 = Shapes.collide(Axis.Z, var1, var11, var6);
            if (var6 != 0.0) {
               var1 = var1.move(0.0, 0.0, var6);
            }
         }

         if (var2 != 0.0) {
            var2 = Shapes.collide(Axis.X, var1, var11, var2);
            if (!var15 && var2 != 0.0) {
               var1 = var1.move(var2, 0.0, 0.0);
            }
         }

         if (!var15 && var6 != 0.0) {
            var6 = Shapes.collide(Axis.Z, var1, var11, var6);
         }

         return var14.move(var2, var4, var6);
      }
   }

   private static double pCspUZZW(double[] var0) {
      return var0[4];
   }

   private static double qdZYpOqk(double[] var0) {
      return var0[3];
   }

   private static double TrFHtKKo(double[] var0) {
      return var0[2];
   }

   private static double dMoPEmpR(double[] var0) {
      return var0[0];
   }
}
