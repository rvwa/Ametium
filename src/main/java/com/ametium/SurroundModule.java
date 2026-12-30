package com.ametium;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class SurroundModule extends Module {
   final EnumSetting N = (EnumSetting)this.e(new EnumSetting("Page", SurroundPage.General).c());
   final NumberSetting h = (NumberSetting)this.e(NumberSetting.X("Blocks Per Tick", 8, 1, 10));
   final NumberSetting W = (NumberSetting)this.e(NumberSetting.X("Place Delay", 0, 0, 10));
   final EnumSetting m = (EnumSetting)this.e(new EnumSetting("Height", SurroundHeight.Double));
   final RegistryListSetting f = (RegistryListSetting)this.e(RegistryListSetting.f("Blocks", new Block[]{Blocks.OBSIDIAN, Blocks.RESPAWN_ANCHOR}));
   final BooleanSetting G = (BooleanSetting)this.e(new BooleanSetting("Below", true));
   final BooleanSetting S = (BooleanSetting)this.e(new BooleanSetting("Above", false));
   final BooleanSetting g = (BooleanSetting)this.e(new BooleanSetting("Rotate", false));
   final BooleanSetting T = (BooleanSetting)this.e(new BooleanSetting("Force Center", false));
   final BooleanSetting c = (BooleanSetting)this.e(new BooleanSetting("Break Crystals", true));
   final BooleanSetting J = (BooleanSetting)this.e(new BooleanSetting("Pause Eat", true));
   final BooleanSetting r = (BooleanSetting)this.e(new BooleanSetting("Pause Blocked", true));
   final BooleanSetting y = (BooleanSetting)this.e(new BooleanSetting("Render", true));
   final EnumSetting F = (EnumSetting)this.e(new EnumSetting("Shape", EspShape.Sides));
   final ColorSetting I = (ColorSetting)this.e(new ColorSetting("Side Color", 593100950));
   final ColorSetting Z = (ColorSetting)this.e(new ColorSetting("Line Color", -10878826));
   final List v = new ArrayList();
   int D;

   public SurroundModule() {
      super("Surround", Category.COMBAT);
      this.h.m(c(this.N, SurroundPage.General));
      this.W.m(c(this.N, SurroundPage.General));
      this.m.m(c(this.N, SurroundPage.General));
      this.f.m(c(this.N, SurroundPage.General));
      this.G.m(c(this.N, SurroundPage.Place));
      this.S.m(c(this.N, SurroundPage.Place));
      this.g.m(c(this.N, SurroundPage.Place));
      this.T.m(c(this.N, SurroundPage.Place));
      this.c.m(c(this.N, SurroundPage.Place));
      this.J.m(c(this.N, SurroundPage.Pause));
      this.r.m(c(this.N, SurroundPage.Pause));
      this.y.m(c(this.N, SurroundPage.Render));
      this.F.m(c(this.N, SurroundPage.Render));
      this.I.m(c(this.N, SurroundPage.Render));
      this.Z.m(c(this.N, SurroundPage.Render));
   }

   @Override
   protected void u() {
      this.D = 0;
      this.v.clear();
   }

   @Override
   public void e() {
      String var3 = SpeedMineModule.y();
      if (this.T().player != null && this.T().level != null) {
         if (this.D > 0) {
            this.D--;
         } else if (!this.J.v() || !this.T().player.isUsingItem()) {
            if (this.T.v()) {
               BlockPos var4 = this.T().player.blockPosition();
               this.T().player.setPos(var4.getX() + 0.5, this.T().player.getY(), var4.getZ() + 0.5);
            }

            int var14 = this.b();
            if (var14 == -1) {
               this.v.clear();
            } else {
               this.v.clear();
               List var5 = this.o();
               int var6 = 0;

               for (BlockPos var8 : var5) {
                  if (var6 >= this.h.c()) {
                     break;
                  }

                  EndCrystal var9 = null;
                  boolean var10 = false;

                  for (Entity var12 : this.T().level.getEntities((Entity)null, new AABB(var8))) {
                     if (var12 instanceof EndCrystal var13) {
                        var9 = var13;
                     } else if (this.r.v() && !(var12 instanceof ItemEntity)) {
                        var10 = true;
                     }
                  }

                  if (var9 != null && this.c.v()) {
                     this.T().gameMode.attack(this.T().player, var9);
                     this.T().player.swing(InteractionHand.MAIN_HAND);
                  } else if (!var10 && this.T().level.getBlockState(var8).canBeReplaced()) {
                     this.L(var8, var14);
                     this.v.add(var8);
                     var6++;
                  }
               }

               if (var6 > 0) {
                  this.D = this.W.c();
               }
            }
         }
      }
   }

   List o() {
      HashSet var4 = new HashSet();
      AABB var5 = this.T().player.getBoundingBox();
      SpeedMineModule.y();
      int var6 = (int)Math.floor(var5.minX);
      int var7 = (int)Math.floor(var5.maxX - 1.0E-4);
      int var8 = (int)Math.floor(var5.minZ);
      int var9 = (int)Math.floor(var5.maxZ - 1.0E-4);
      int var10 = this.T().player.getBlockY();
      HashSet var11 = new HashSet();

      for (int var12 = var6; var12 <= var7; var12++) {
         for (int var13 = var8; var13 <= var9; var13++) {
            var11.add(new BlockPos(var12, var10, var13));
         }
      }

      if (this.G.v()) {
         for (BlockPos var16 : var11) {
            var4.add(var16.below());
         }
      }

      if (this.S.v()) {
         for (BlockPos var17 : var11) {
            var4.add(var17.above(2));
         }
      }

      this.b(var4, var11, 0);
      if (this.m.U() == SurroundHeight.Double) {
         this.b(var4, var11, 1);
      }

      return new ArrayList(var4);
   }

   void b(Set var1, Set var2, int var3) {
      SpeedMineModule.y();

      for (BlockPos var8 : var2) {
         BlockPos var9 = var8.above(var3);
         var1.add(var9.north());
         var1.add(var9.south());
         var1.add(var9.east());
         var1.add(var9.west());
      }

      for (BlockPos var11 : var2) {
         var1.remove(var11.above(var3));
      }
   }

   void L(BlockPos var1, int var2) {
      if (this.g.v()) {
         this.S(var1);
      }

      this.T().gameMode.handleContainerInput(this.T().player.inventoryMenu.containerId, var2, 40, ContainerInput.SWAP, this.T().player);
      BlockHitResult var6 = new BlockHitResult(Vec3.atCenterOf(var1), Direction.UP, var1, false);
      this.T().gameMode.useItemOn(this.T().player, InteractionHand.OFF_HAND, var6);
      this.T().gameMode.handleContainerInput(this.T().player.inventoryMenu.containerId, var2, 40, ContainerInput.SWAP, this.T().player);
   }

   int b() {
      SpeedMineModule.y();

      for (int var4 = 0; var4 < this.T().player.inventoryMenu.slots.size(); var4++) {
         ItemStack var5 = this.T().player.inventoryMenu.getSlot(var4).getItem();
         if (!var5.isEmpty()) {
            Block var6 = Block.byItem(var5.getItem());
            if (var6 != Blocks.AIR && this.f.A(var6)) {
               return var4;
            }
         }
      }

      return -1;
   }

   void S(BlockPos var1) {
      Vec3 var2 = Vec3.atCenterOf(var1).subtract(this.T().player.getEyePosition());
      double var3 = Math.sqrt(var2.x * var2.x + var2.z * var2.z);
      float var5 = (float)(Math.toDegrees(Math.atan2(var2.z, var2.x)) - 90.0);
      float var6 = (float)(-Math.toDegrees(Math.atan2(var2.y, var3)));
      this.T().getConnection().send(new Rot(var5, var6, this.T().player.onGround(), this.T().player.horizontalCollision));
   }

   @Override
   public void y(LevelRenderContext var1) {
      String var4 = SpeedMineModule.y();
      if (this.y.v()) {
         for (BlockPos var6 : this.v) {
            EspRenderer.S(var1, new EspBox(new AABB(var6), this.I.X(), this.Z.X()), (EspShape)this.F.U());
         }
      }
   }

   final Minecraft T() {
      return K;
   }
}
