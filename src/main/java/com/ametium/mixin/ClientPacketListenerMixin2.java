package com.ametium.mixin;

import com.ametium.AutoCrystalModule;
import com.ametium.CommandManager;
import com.ametium.ModuleManager;
import com.ametium.PendingVelocity;
import com.ametium.PortalGodModeModule;
import com.ametium.SpeedMineModule;
import com.ametium.TpsTracker;
import com.ametium.VelocityHooks;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ClientPacketListener.class})
public class ClientPacketListenerMixin2 {
   @Inject(
      method = {"sendChat"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(String var1, CallbackInfo var2) {
      if (CommandManager.S(var1)) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"handleMovePlayer"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx1(ClientboundPlayerPositionPacket var1, CallbackInfo var2) {
      if (!Minecraft.getInstance().isSameThread() && ((PortalGodModeModule)ModuleManager.O(PortalGodModeModule.class)).C(var1)) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"handleAddEntity"},
      at = {@At("HEAD")}
   )
   private void mx2(ClientboundAddEntityPacket var1, CallbackInfo var2) {
      if (!Minecraft.getInstance().isSameThread() && ModuleManager.z(AutoCrystalModule.class)) {
         ((AutoCrystalModule)ModuleManager.O(AutoCrystalModule.class)).X(var1);
      }
   }

   @Inject(
      method = {"handleSetTime"},
      at = {@At("HEAD")},
      require = 0
   )
   private void mx3(CallbackInfo var1) {
      if (Minecraft.getInstance().isSameThread()) {
         TpsTracker.H();
      }
   }

   @Inject(
      method = {"handleSetEntityMotion", "handleExplosion"},
      at = {@At("HEAD")}
   )
   private void mx4(CallbackInfo var1) {
      SpeedMineModule.y();
      Minecraft var5 = Minecraft.getInstance();
      PendingVelocity.t.put(this, var5.isSameThread() && var5.player != null ? var5.player.getDeltaMovement() : null);
   }

   @Inject(
      method = {"handleSetEntityMotion"},
      at = {@At("TAIL")}
   )
   private void mx5(ClientboundSetEntityMotionPacket var1, CallbackInfo var2) {
      SpeedMineModule.y();
      Minecraft var6 = Minecraft.getInstance();
      if (var6.player != null && var1.id() == var6.player.getId()) {
         VelocityHooks.W(this, var6);
      }
   }

   @Inject(
      method = {"handleExplosion"},
      at = {@At("TAIL")}
   )
   private void mx6(ClientboundExplodePacket var1, CallbackInfo var2) {
      VelocityHooks.W(this, Minecraft.getInstance());
   }
}
