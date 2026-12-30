package com.ametium.mixin;

import com.ametium.FreecamModule;
import com.ametium.ModuleManager;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Camera.class})
public abstract class CameraMixin {
   @Shadow
   protected abstract void setPosition(Vec3 var1);

   @Shadow
   protected abstract void setRotation(float var1, float var2);

   @Inject(
      method = {"update"},
      at = {@At("TAIL")}
   )
   private void mx0(DeltaTracker var1, CallbackInfo var2) {
      if (ModuleManager.z(FreecamModule.class)) {
         FreecamModule var3 = (FreecamModule)ModuleManager.O(FreecamModule.class);
         var3.C();
         this.setRotation(var3.J(), var3.r());
         this.setPosition(var3.F());
      }
   }

   @Inject(
      method = {"isDetached"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx1(CallbackInfoReturnable var1) {
      if (ModuleManager.z(FreecamModule.class)) {
         var1.setReturnValue(true);
      }
   }
}
