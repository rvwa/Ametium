package com.ametium.mixin;

import com.ametium.FreecamModule;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Entity.class})
public abstract class EntityMixin2 {
   @Inject(
      method = {"turn"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(double var1, double var3, CallbackInfo var5) {
      if (FreecamModule.Y() && this == Minecraft.getInstance().player) {
         FreecamModule.L().s(var1, var3);
         var5.cancel();
      }
   }
}
