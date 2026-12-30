package com.ametium.mixin;

import com.ametium.ShadersModule;
import com.ametium.SpeedMineModule;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Minecraft.class})
public class MinecraftMixin3 {
   @Inject(
      method = {"shouldEntityAppearGlowing"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void mx0(Entity var1, CallbackInfoReturnable var2) {
      SpeedMineModule.y();
      ShadersModule var6 = ShadersModule.a();
      if (var6.u()) {
         if (var2.getReturnValueZ() || var6.I(var1)) {
            var6.L();
            var2.setReturnValue(true);
         }
      }
   }
}
