package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class CriticalsModule extends Module {
   final EnumSetting L = (EnumSetting)this.e(new EnumSetting("Mode", CriticalsMode.Packet));
   Entity H;
   int v;
   boolean o;
   boolean D;

   public CriticalsModule() {
      super("Criticals", Category.COMBAT);
   }

   @Override
   protected void o() {
      this.H = null;
      this.D = false;
   }

   public boolean K(Entity var1) {
      if (!this.o && this.b(var1)) {
         if (this.L.U() == CriticalsMode.Packet) {
            this.P();
            double var5 = this.K().player.getX();
            double var7 = this.K().player.getY();
            double var9 = this.K().player.getZ();
            this.K().getConnection().send(new Pos(var5, var7 + 0.0625, var9, false, false));
            this.K().getConnection().send(new Pos(var5, var7, var9, false, false));
            this.D = true;
            return false;
         } else if (this.H != null) {
            return true;
         } else {
            this.H = var1;
            this.v = 0;
            this.K().player.setDeltaMovement(this.K().player.getDeltaMovement().x, 0.25, this.K().player.getDeltaMovement().z);
            return true;
         }
      } else {
         return false;
      }
   }

   @Override
   public void e() {
      if (this.D) {
         this.D = false;
         if (this.K().player.onGround()) {
            this.K().getConnection().send(new Pos(this.K().player.getX(), this.K().player.getY(), this.K().player.getZ(), true, false));
         }
      }

      if (this.H != null) {
         this.v++;
         boolean var4 = !this.K().player.onGround() && this.K().player.getDeltaMovement().y < 0.0 && this.K().player.fallDistance > 0.0;
         if (var4 || this.v >= (int)-4192346787698180086L) {
            Entity var5 = this.H;
            this.H = null;
            if (var5.isAlive()) {
               this.P();
               this.o = true;

               try {
                  this.K().gameMode.attack(this.K().player, var5);
                  this.K().player.swing(InteractionHand.MAIN_HAND);
               } finally {
                  this.o = false;
               }
            }
         }
      }
   }

   public boolean F() {
      return this.u() && this.H != null && !this.o;
   }

   boolean b(Entity var1) {
      if (!(var1 instanceof LivingEntity)) {
         return false;
      } else {
         return this.K().player.onGround() && !this.K().player.isPassenger() && !this.K().player.onClimbable()
            ? !this.K().player.isInWater() && !this.K().player.isInLava()
            : false;
      }
   }

   void P() {
      if (this.K().player.isSprinting()) {
         this.K().player.setSprinting(false);
         this.K().getConnection().send(new ServerboundPlayerCommandPacket(this.K().player, Action.STOP_SPRINTING));
      }
   }

   final Minecraft K() {
      return K;
   }
}
