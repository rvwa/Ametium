package com.ametium.mixin;

import com.ametium.BoatNoclipModule;
import com.ametium.ModuleManager;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({AbstractBoat.class})
public class AbstractBoatMixin {
   @Inject(
      method = {"controlBoat"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(CallbackInfo var1) {
      if (ModuleManager.z(BoatNoclipModule.class)) {
         var1.cancel();
      }
   }
}
