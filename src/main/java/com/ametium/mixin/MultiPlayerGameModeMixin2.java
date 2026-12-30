package com.ametium.mixin;

import com.ametium.ModuleManager;
import com.ametium.SpeedMineModule;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({MultiPlayerGameMode.class})
public abstract class MultiPlayerGameModeMixin2 {
   @Shadow
   private int destroyDelay;

   @Inject(
      method = {"startDestroyBlock"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(BlockPos var1, Direction var2, CallbackInfoReturnable var3) {
      SpeedMineModule.y();
      SpeedMineModule var7 = (SpeedMineModule)ModuleManager.O(SpeedMineModule.class);
      if (var7.u() && var7.W(var1, var2)) {
         var3.setReturnValue(true);
      }
   }

   @Inject(
      method = {"continueDestroyBlock"},
      at = {@At("HEAD")}
   )
   private void mx1(BlockPos var1, Direction var2, CallbackInfoReturnable var3) {
      if (ModuleManager.z(SpeedMineModule.class)) {
         this.destroyDelay = 0;
      }
   }
}
