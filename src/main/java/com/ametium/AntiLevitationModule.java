package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.Vec3;

public class AntiLevitationModule extends Module {
   public AntiLevitationModule() {
      super("AntiLevitation", Category.MOVEMENT);
   }

   @Override
   public void e() {
      if (this.L().player != null) {
         if (this.L().player.hasEffect(MobEffects.LEVITATION)) {
            this.L().player.removeEffect(MobEffects.LEVITATION);
            Vec3 var4 = this.L().player.getDeltaMovement();
            if (var4.y > 0.0) {
               this.L().player.setDeltaMovement(var4.x, 0.0, var4.z);
            }
         }
      }
   }

   final Minecraft L() {
      return K;
   }
}
