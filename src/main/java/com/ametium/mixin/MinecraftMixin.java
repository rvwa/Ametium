package com.ametium.mixin;

import com.ametium.AirPlaceModule;
import com.ametium.AnchorMacroModule;
import com.ametium.ClientHooks;
import com.ametium.CrystalMacroHooks;
import com.ametium.CrystalMacroModule;
import com.ametium.ModuleManager;
import com.ametium.SpeedMineModule;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Minecraft.class})
public class MinecraftMixin {
   @Shadow
   private int rightClickDelay;

   @Inject(
      method = {"startUseItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(CallbackInfo var1) {
      Minecraft var2 = (Minecraft)this;
      if (var2.player != null && var2.gameMode != null && !var2.player.isHandsBusy()) {
         if (ModuleManager.z(AirPlaceModule.class) && ((AirPlaceModule)ModuleManager.O(AirPlaceModule.class)).N()) {
            this.rightClickDelay = 4;
            var1.cancel();
         }
      }
   }

   @Inject(
      method = {"startUseItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx1(CallbackInfo var1) {
      SpeedMineModule.y();
      Minecraft var5 = (Minecraft)this;
      if (var5.level != null && var5.player != null && var5.hitResult instanceof BlockHitResult var6) {
         BlockState var8 = var5.level.getBlockState(var6.getBlockPos());
         if (ModuleManager.z(AnchorMacroModule.class) && var8.is(Blocks.RESPAWN_ANCHOR)) {
            var1.cancel();
         } else if (ModuleManager.z(CrystalMacroModule.class) && ClientHooks.D(var5, var8)) {
            var1.cancel();
         }
      }
   }

   @Inject(
      method = {"startAttack"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx2(CallbackInfoReturnable var1) {
      if (CrystalMacroHooks.P(this)) {
         var1.setReturnValue(false);
      }
   }

   @Inject(
      method = {"continueAttack"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx3(boolean var1, CallbackInfo var2) {
      if (CrystalMacroHooks.P(this)) {
         var2.cancel();
      }
   }
}
