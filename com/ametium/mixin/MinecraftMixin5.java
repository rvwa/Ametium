package com.ametium.mixin;

import com.ametium.TimerModule;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Minecraft.class})
public class MinecraftMixin5 {
   @Inject(
      method = {"getTickTargetMillis"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void mx0(float var1, CallbackInfoReturnable var2) {
      float var3 = TimerModule.M();
      if (var3 != 1.0F) {
         var2.setReturnValue(var2.getReturnValueF() / var3);
      }
   }
}
