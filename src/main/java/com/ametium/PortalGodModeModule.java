package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class PortalGodModeModule extends Module {
   static final Vec3 l = new Vec3(100.0, 50.0, 0.0);
   boolean y;
   boolean r;
   boolean o;
   boolean L;
   Vec3 W;
   int M = -1;
   boolean D;

   public PortalGodModeModule() {
      super("PortalGodMode", Category.PLAYER);
   }

   @Override
   protected void u() {
      this.s();
      this.L = false;
      ((NoFallModule)ModuleManager.O(NoFallModule.class)).E(false);
   }

   @Override
   protected void o() {
      if (this.M != -1 && this.B().getConnection() != null) {
         this.B().getConnection().send(new ServerboundAcceptTeleportationPacket(this.M));
      }

      if (this.r || this.o) {
         this.L = true;
         this.r();
      }

      this.s();
   }

   void s() {
      this.y = false;
      this.r = false;
      this.o = false;
      this.W = null;
      this.M = -1;
   }

   @Override
   public void e() {
      if (this.i() && !this.y) {
         this.y = true;
         this.W = this.B().player.position();
      }

      if (this.y && !this.o && this.B().level.dimension() == Level.END) {
         this.o = true;
         this.B().player.setPos(l);
      }
   }

   public boolean C(ClientboundPlayerPositionPacket var1) {
      if (this.L) {
         this.L = false;
         return false;
      } else if (this.u() && this.y && !this.o) {
         this.M = var1.id();
         this.r = true;
         this.O();
         return true;
      } else {
         return false;
      }
   }

   public boolean f(Packet var1) {
      if (this.D || !this.u()) {
         return false;
      } else if (this.r && !this.o && var1 instanceof ServerboundMovePlayerPacket) {
         this.O();
         return true;
      } else {
         return false;
      }
   }

   void O() {
      if (this.W != null) {
         this.K(this.W, true);
      }
   }

   void r() {
      if (this.B().player != null) {
         this.K(this.B().player.position(), this.B().player.onGround());
      }
   }

   void K(Vec3 var1, boolean var2) {
      if (this.B().getConnection() != null) {
         this.D = true;
         this.B().getConnection().send(new PosRot(var1, this.B().player.getYRot(), this.B().player.getXRot(), var2, false));
         this.D = false;
      }
   }

   boolean i() {
      SpeedMineModule.y();
      AABB var4 = this.B().player.getBoundingBox();

      for (BlockPos var6 : BlockPos.betweenClosed(BlockPos.containing(var4.minX, var4.minY, var4.minZ), BlockPos.containing(var4.maxX, var4.maxY, var4.maxZ))) {
         if (this.B().level.getBlockState(var6).getBlock().getDescriptionId().contains("portal")) {
            return true;
         }
      }

      return false;
   }

   final Minecraft B() {
      return K;
   }
}
