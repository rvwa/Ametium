package com.ametium;

import com.ametium.mixin.ServerboundMovePlayerPacketAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;

public class AntiHungerModule extends Module {
   final BooleanSetting U = (BooleanSetting)this.e(new BooleanSetting("Sprint", true));
   final BooleanSetting B = (BooleanSetting)this.e(new BooleanSetting("Ground", true));

   public AntiHungerModule() {
      super("AntiHunger", Category.PLAYER);
   }

   public boolean k(Packet var1) {
      if (this.U.v() && var1 instanceof ServerboundPlayerCommandPacket var5 && var5.getAction() == Action.START_SPRINTING) {
         return true;
      } else {
         if (this.B.v() && var1 instanceof ServerboundMovePlayerPacket var6 && Z()) {
            ((ServerboundMovePlayerPacketAccessor)var6).setOnGround(false);
         }

         return false;
      }
   }

   static boolean Z() {
      return n().player != null && n().player.onGround() && n().player.fallDistance <= 0.0 && n().gameMode != null && !n().gameMode.isDestroying();
   }

   static final Minecraft n() {
      return K;
   }
}
