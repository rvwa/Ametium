package com.ametium.mixin;

import com.ametium.ShadersModule;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.Set;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({LevelRenderer.class})
public class LevelRendererMixin {
   @Unique
   private static final Identifier fx0 = Identifier.withDefaultNamespace("entity_outline");

   @WrapOperation(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ShaderManager;getPostChain(Lnet/minecraft/resources/Identifier;Ljava/util/Set;)Lnet/minecraft/client/renderer/PostChain;"
      )}
   )
   private PostChain mx0(ShaderManager var1, Identifier var2, Set var3, Operation var4) {
      return fx0.equals(var2) && ShadersModule.a().u() ? null : (PostChain)var4.call(new Object[]{var1, var2, var3});
   }

   @Inject(
      method = {"doEntityOutline"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx1(CallbackInfo var1) {
      if (ShadersModule.a().u()) {
         var1.cancel();
      }
   }
}
