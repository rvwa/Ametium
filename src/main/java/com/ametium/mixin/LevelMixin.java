package com.ametium.mixin;

import com.ametium.BlockESPModule;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Level.class})
public abstract class LevelMixin {
   @Inject(
      method = {"setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z"},
      at = {@At("RETURN")}
   )
   private void mx0(BlockPos var1, BlockState var2, int var3, int var4, CallbackInfoReturnable var5) {
      if (var5.getReturnValueZ()) {
         BlockESPModule.G((Level)this, var1);
      }
   }
}
