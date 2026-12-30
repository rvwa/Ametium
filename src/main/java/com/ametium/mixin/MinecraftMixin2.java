package com.ametium.mixin;

import com.ametium.FreecamModule;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Minecraft.class})
public abstract class MinecraftMixin2 {
   @Inject(
      method = {"startAttack"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(CallbackInfoReturnable var1) {
      if (FreecamModule.Y()) {
         FreecamModule.L().K();
         HitResult var5 = ((Minecraft)this).hitResult;
         if (var5 == null || var5.getType() != Type.BLOCK) {
            var1.setReturnValue(false);
         }
      }
   }

   @Inject(
      method = {"continueAttack"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx1(boolean var1, CallbackInfo var2) {
      if (FreecamModule.Y()) {
         FreecamModule.L().K();
      }
   }

   @Inject(
      method = {"startUseItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx2(CallbackInfo var1) {
      if (FreecamModule.Y()) {
         FreecamModule.L().K();
         HitResult var5 = ((Minecraft)this).hitResult;
         if (var5 == null || var5.getType() != Type.BLOCK) {
            var1.cancel();
         }
      }
   }
}
