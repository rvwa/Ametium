package com.ametium.mixin;

import com.ametium.ModuleManager;
import com.ametium.NoSlowModule;
import com.ametium.SpeedMineModule;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({Player.class})
public class PlayerMixin {
   @ModifyReturnValue(
      method = {"isPushedByFluid"},
      at = {@At("RETURN")}
   )
   private boolean mx0(boolean var1) {
      return var1 && !((NoSlowModule)ModuleManager.O(NoSlowModule.class)).I((Player)this);
   }

   @ModifyReturnValue(
      method = {"getSpeed"},
      at = {@At("RETURN")}
   )
   private float mx1(float var1) {
      SpeedMineModule.y();
      Player var5 = (Player)this;
      if (!((NoSlowModule)ModuleManager.O(NoSlowModule.class)).m(var5)) {
         return var1;
      } else {
         AttributeInstance var6 = var5.getAttribute(Attributes.MOVEMENT_SPEED);
         if (var6 == null) {
            return var1;
         } else {
            for (AttributeModifier var8 : var6.getModifiers()) {
               if (var8.id().getPath().contains("slowness")) {
                  double var9 = 1.0 + var8.amount();
                  if (var9 > 0.01) {
                     return (float)(var1 / var9);
                  }

                  return (float)(var6.getBaseValue() * (var5.isSprinting() ? 1.3 : 1.0));
               }
            }

            return var1;
         }
      }
   }
}
