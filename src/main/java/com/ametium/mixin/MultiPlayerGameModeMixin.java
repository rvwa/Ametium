package com.ametium.mixin;

import com.ametium.CriticalsModule;
import com.ametium.MaceKillModule;
import com.ametium.ModuleManager;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({MultiPlayerGameMode.class})
public class MultiPlayerGameModeMixin {
   @Inject(
      method = {"attack"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(Player var1, Entity var2, CallbackInfo var3) {
      if (ModuleManager.z(CriticalsModule.class) && ((CriticalsModule)ModuleManager.O(CriticalsModule.class)).K(var2)) {
         var3.cancel();
      } else {
         if (ModuleManager.z(MaceKillModule.class)) {
            ((MaceKillModule)ModuleManager.O(MaceKillModule.class)).z(var2);
         }
      }
   }
}
