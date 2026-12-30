package com.ametium.mixin;

import com.ametium.ModuleManager;
import com.ametium.NoSlowModule;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({LivingEntity.class})
public class LivingEntityMixin {
   @WrapOperation(
      method = {"travelInAir"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/block/Block;getFriction()F"
      )}
   )
   private float mx0(Block var1, Operation var2) {
      return ((NoSlowModule)ModuleManager.O(NoSlowModule.class)).z((LivingEntity)this, var1, (Float)var2.call(new Object[]{var1}));
   }
}
