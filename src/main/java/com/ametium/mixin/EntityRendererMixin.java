package com.ametium.mixin;

import com.ametium.EntityRenderStateKeys;
import com.ametium.NametagsModule;
import com.ametium.NoRenderModule;
import com.ametium.SpeedMineModule;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.item.FallingBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({EntityRenderer.class})
public class EntityRendererMixin {
   @Inject(
      method = {"extractRenderState"},
      at = {@At("TAIL")}
   )
   private void mx0(Entity var1, EntityRenderState var2, float var3, CallbackInfo var4) {
      var2.setData(EntityRenderStateKeys.R, var1);
      if (NametagsModule.O(var1)) {
         var2.nameTag = null;
      }
   }

   @Inject(
      method = {"shouldRender"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx1(Entity var1, Frustum var2, double var3, double var5, double var7, CallbackInfoReturnable var9) {
      SpeedMineModule.y();
      NoRenderModule var13 = NoRenderModule.y();
      boolean var14 = var1 instanceof FallingBlockEntity && NoRenderModule.n(var13.V)
         || var1 instanceof ArmorStand && NoRenderModule.n(var13.E)
         || var1 instanceof ExperienceOrb && NoRenderModule.n(var13.l);
      if (var14) {
         var9.setReturnValue(false);
      }
   }
}
