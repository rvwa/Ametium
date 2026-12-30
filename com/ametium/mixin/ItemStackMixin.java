package com.ametium.mixin;

import com.ametium.ContainerTooltip;
import com.ametium.TooltipsModule;
import java.util.Optional;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ItemStack.class})
public class ItemStackMixin {
   @Inject(
      method = {"getTooltipImage"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(CallbackInfoReturnable var1) {
      ContainerTooltip var2 = TooltipsModule.v((ItemStack)this);
      if (var2 != null) {
         var1.setReturnValue(Optional.of(var2));
      }
   }
}
