package com.ametium.mixin;

import com.ametium.ModuleManager;
import com.ametium.MultiTaskModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Minecraft.class})
public abstract class MinecraftMixin6 {
   @Shadow
   protected abstract boolean startAttack();

   @Inject(
      method = {"handleKeybinds"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z",
         ordinal = 0
      )}
   )
   private void mx0(CallbackInfo var1) {
      Minecraft var2 = (Minecraft)this;
      if (ModuleManager.z(MultiTaskModule.class) && var2.player != null && var2.player.isUsingItem()) {
         while (var2.options.keyAttack.consumeClick()) {
            this.startAttack();
         }
      }
   }

   @Redirect(
      method = {"continueAttack"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z"
      )}
   )
   private boolean mx1(LocalPlayer var1) {
      return !ModuleManager.z(MultiTaskModule.class) && var1.isUsingItem();
   }

   @Redirect(
      method = {"startUseItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;isDestroying()Z"
      )}
   )
   private boolean mx2(MultiPlayerGameMode var1) {
      return !ModuleManager.z(MultiTaskModule.class) && var1.isDestroying();
   }
}
