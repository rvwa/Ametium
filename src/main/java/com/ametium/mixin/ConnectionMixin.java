package com.ametium.mixin;

import com.ametium.AntiHungerModule;
import com.ametium.ModuleManager;
import com.ametium.NoFallModule;
import com.ametium.PortalGodModeModule;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Connection.class})
public class ConnectionMixin {
   @Inject(
      method = {"send(Lnet/minecraft/network/protocol/Packet;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(Packet var1, CallbackInfo var2) {
      if (((PortalGodModeModule)ModuleManager.O(PortalGodModeModule.class)).f(var1)) {
         var2.cancel();
      } else if (ModuleManager.z(AntiHungerModule.class) && ((AntiHungerModule)ModuleManager.O(AntiHungerModule.class)).k(var1)) {
         var2.cancel();
      } else {
         if (var1 instanceof ServerboundMovePlayerPacket var6 && ModuleManager.z(NoFallModule.class)) {
            ((ServerboundMovePlayerPacketAccessor)var6).setOnGround(false);
         }
      }
   }
}
