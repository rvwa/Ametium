package com.ametium;

import java.util.Objects;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

public class PlaceOptions {
   private boolean z;
   private boolean B;
   private boolean U;
   private boolean D;
   private boolean F;
   private int H;
   private float C;
   final AutoCrystalModule m;

   PlaceOptions(AutoCrystalModule var1) {
      Objects.requireNonNull(var1);
      this.m = var1;
      super();
      this.C = 16.0F;
   }

   boolean s(BlockPos var1) {
      if (!this.D && !DamageCalculator.i(var1)) {
         return false;
      } else {
         BlockPos var5 = var1.above();
         BlockState var6 = Module.K.level.getBlockState(var5);
         boolean var7 = var6.getBlock() instanceof AirBlock || var5.equals(AutoCrystalModule.e().r());
         if (!var6.getFluidState().isEmpty()) {
            var7 = false;
         }

         if (!var7 && var6.getBlock() != Blocks.FIRE) {
            return false;
         } else if (this.z && !(Module.K.level.getBlockState(var1.above(2)).getBlock() instanceof AirBlock)) {
            return false;
         } else {
            AABB var8 = new AABB(var5).setMaxY(var5.getY() + (this.B ? 1 : 2));
            int var9 = 0;

            for (Entity var11 : Module.K.level.entitiesForRendering()) {
               if (var11 != null && !var11.isRemoved() && var11.isAlive()) {
                  AABB var12 = var11.getBoundingBox();
                  if (var11 instanceof Player var13 && var11 != Module.K.player) {
                     var12 = AutoCrystalModule.C(var13);
                     if (this.U) {
                        var12 = var12.inflate(1.0E-4, 0.0, 1.0E-4);
                     }

                     for (int var14 = 1; var14 <= this.H; var14++) {
                        AABB var15 = this.m.x(var13, var14).setMaxY(var12.maxY).setMinY(var12.minY);
                        if (var15.intersects(var8)) {
                           var9++;
                        }
                     }
                  } else if (var11 instanceof EndCrystal && Module.K.player.getEyePosition().distanceToSqr(var11.position()) <= this.C
                     || var11 instanceof ItemEntity && this.F && var11.tickCount < 3) {
                     continue;
                  }

                  if (var12.intersects(var8)) {
                     var9++;
                     break;
                  }
               }
            }

            return var9 == 0;
         }
      }
   }

   PlaceOptions H(boolean var1) {
      this.z = var1;
      return this;
   }

   PlaceOptions S(boolean var1) {
      this.B = var1;
      return this;
   }

   PlaceOptions I(boolean var1) {
      this.U = var1;
      return this;
   }

   PlaceOptions K(boolean var1) {
      this.D = var1;
      return this;
   }

   PlaceOptions k(boolean var1) {
      this.F = var1;
      return this;
   }

   PlaceOptions S(int var1) {
      this.H = var1;
      return this;
   }

   PlaceOptions J(float var1) {
      this.C = var1 * var1;
      return this;
   }
}
