package com.ametium.mixin;

import com.ametium.ModuleManager;
import com.ametium.NoSlowModule;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SlimeBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({SlimeBlock.class})
public class SlimeBlockMixin {
   @Inject(
      method = {"stepOn"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(Level var1, BlockPos var2, BlockState var3, Entity var4, CallbackInfo var5) {
      if (((NoSlowModule)ModuleManager.O(NoSlowModule.class)).W(var4)) {
         var5.cancel();
      }
   }
}
