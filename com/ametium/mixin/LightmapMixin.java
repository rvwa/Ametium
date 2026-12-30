package com.ametium.mixin;

import com.ametium.FullBrightModule;
import com.ametium.ModuleManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import net.minecraft.client.renderer.Lightmap;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.joml.Vector4fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Lightmap.class})
public class LightmapMixin {
   @Shadow
   @Final
   private static Vector4fc CLEAR_COLOR;
   @Shadow
   @Final
   private GpuTexture texture;

   @Inject(
      method = {"render"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(LightmapRenderState var1, CallbackInfo var2) {
      if (ModuleManager.z(FullBrightModule.class)) {
         RenderSystem.getDevice().createCommandEncoder().clearColorTexture(this.texture, CLEAR_COLOR);
         var2.cancel();
      }
   }
}
