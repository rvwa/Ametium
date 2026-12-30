package com.ametium.mixin;

import com.ametium.NoRenderModule;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ScreenEffectRenderer.class})
public class ScreenEffectRendererMixin {
   @Inject(
      method = {"submitBlockSprite"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void mx0(CallbackInfo var0) {
      if (NoRenderModule.n(NoRenderModule.y().x)) {
         var0.cancel();
      }
   }

   @Inject(
      method = {"submitWater"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void mx1(CallbackInfo var0) {
      if (NoRenderModule.n(NoRenderModule.y().D)) {
         var0.cancel();
      }
   }

   @Inject(
      method = {"submitFire"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void mx2(CallbackInfo var0) {
      if (NoRenderModule.n(NoRenderModule.y().X)) {
         var0.cancel();
      }
   }
}
