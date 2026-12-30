package com.ametium.mixin;

import com.ametium.BoatNoclipModule;
import com.ametium.ModuleManager;
import com.ametium.NoSlowModule;
import com.ametium.SpeedMineModule;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Entity.class})
public class EntityMixin {
   @Inject(
      method = {"move"},
      at = {@At("HEAD")}
   )
   private void mx0(MoverType var1, Vec3 var2, CallbackInfo var3) {
      SpeedMineModule.y();
      BoatNoclipModule var7 = (BoatNoclipModule)ModuleManager.O(BoatNoclipModule.class);
      if (var7.u()) {
         var7.Y((Entity)this);
      }
   }

   @Inject(
      method = {"makeStuckInBlock"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx1(BlockState var1, Vec3 var2, CallbackInfo var3) {
      if (((NoSlowModule)ModuleManager.O(NoSlowModule.class)).n((Entity)this, var1)) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"isInWater"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx2(CallbackInfoReturnable var1) {
      if (((NoSlowModule)ModuleManager.O(NoSlowModule.class)).I((Entity)this)) {
         var1.setReturnValue(false);
      }
   }

   @Inject(
      method = {"isUnderWater"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx3(CallbackInfoReturnable var1) {
      if (((NoSlowModule)ModuleManager.O(NoSlowModule.class)).I((Entity)this)) {
         var1.setReturnValue(false);
      }
   }

   @WrapOperation(
      method = {"getBlockSpeedFactor"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/block/Block;getSpeedFactor()F"
      )}
   )
   private float mx4(Block var1, Operation var2) {
      return ((NoSlowModule)ModuleManager.O(NoSlowModule.class)).A((Entity)this, var1, (Float)var2.call(new Object[]{var1}));
   }
}
