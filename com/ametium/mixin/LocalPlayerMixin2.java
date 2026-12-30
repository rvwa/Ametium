package com.ametium.mixin;

import com.ametium.CriticalsModule;
import com.ametium.ModuleManager;
import com.ametium.NoSlowModule;
import com.ametium.VelocityModule;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({LocalPlayer.class})
public class LocalPlayerMixin2 {
   @Inject(
      method = {"isUnderWater"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(CallbackInfoReturnable var1) {
      if (((NoSlowModule)ModuleManager.O(NoSlowModule.class)).I((LocalPlayer)this)) {
         var1.setReturnValue(false);
      }
   }

   @Inject(
      method = {"moveTowardsClosestSpace"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx1(double var1, double var3, CallbackInfo var5) {
      if (ModuleManager.z(VelocityModule.class)) {
         var5.cancel();
      }
   }

   @Inject(
      method = {"isSlowDueToUsingItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx3(CallbackInfoReturnable var1) {
      if (((NoSlowModule)ModuleManager.O(NoSlowModule.class)).P()) {
         var1.setReturnValue(false);
      }
   }

   @Inject(
      method = {"swing"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx6(InteractionHand var1, CallbackInfo var2) {
      if (((CriticalsModule)ModuleManager.O(CriticalsModule.class)).F()) {
         var2.cancel();
      }
   }
}
