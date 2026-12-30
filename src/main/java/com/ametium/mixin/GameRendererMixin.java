package com.ametium.mixin;

import com.ametium.NoRenderModule;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({GameRenderer.class})
public class GameRendererMixin {
   @Inject(
      method = {"displayItemActivation"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(ItemStack var1, CallbackInfo var2) {
      if (var1.is(Items.TOTEM_OF_UNDYING) && NoRenderModule.n(NoRenderModule.y().u)) {
         var2.cancel();
      }
   }
}
