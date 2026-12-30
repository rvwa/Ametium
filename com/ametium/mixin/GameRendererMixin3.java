package com.ametium.mixin;

import com.ametium.BlurRenderer;
import com.ametium.OperationPassthrough;
import com.ametium.ShaderRenderer;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({GameRenderer.class})
public class GameRendererMixin3 {
   @Inject(
      method = {"renderLevel"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;render(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/renderer/state/level/CameraRenderState;Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
         shift = Shift.AFTER
      )}
   )
   private void mx0(CallbackInfo var1) {
      ShaderRenderer.y();
   }

   @WrapOperation(
      method = {"renderLevel"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;renderItemInHand(Lnet/minecraft/client/renderer/state/level/CameraRenderState;FLorg/joml/Matrix4fc;)V"
      )}
   )
   private void mx1(GameRenderer var1, CameraRenderState var2, float var3, Matrix4fc var4, Operation var5) {
      var5.call(new Object[]{var1, var2, var3, var4});
      if (ShaderRenderer.P()) {
         ShaderRenderer.s(OperationPassthrough::oukEptRa);
      }
   }

   @Inject(
      method = {"renderLevel"},
      at = {@At("TAIL")}
   )
   private void mx2(CallbackInfo var1) {
      BlurRenderer.R();
   }

   @Inject(
      method = {"mainRenderTarget"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx3(CallbackInfoReturnable var1) {
      RenderTarget var2 = ShaderRenderer.Q();
      if (var2 != null) {
         var1.setReturnValue(var2);
      }
   }
}
