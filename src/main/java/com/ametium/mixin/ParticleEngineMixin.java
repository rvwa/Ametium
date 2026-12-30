package com.ametium.mixin;

import com.ametium.NoRenderModule;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ParticleEngine.class})
public class ParticleEngineMixin {
   @Inject(
      method = {"createParticle"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(ParticleOptions var1, double var2, double var4, double var6, double var8, double var10, double var12, CallbackInfoReturnable var14) {
      boolean var18 = var1.getType() == ParticleTypes.EXPLOSION || var1.getType() == ParticleTypes.EXPLOSION_EMITTER;
      if (var18 && NoRenderModule.n(NoRenderModule.y().Q)) {
         var14.setReturnValue(null);
      }
   }
}
