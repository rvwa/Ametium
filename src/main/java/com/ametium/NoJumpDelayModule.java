package com.ametium;

import com.ametium.mixin.LivingEntityAccessor;
import net.minecraft.client.Minecraft;

public class NoJumpDelayModule extends Module {
   public NoJumpDelayModule() {
      super("NoJumpDelay", Category.MOVEMENT);
   }

   @Override
   public void e() {
      if (K.player != null) {
         ((LivingEntityAccessor)K.player).setNoJumpDelay(0);
      }
   }

   final Minecraft N() {
      return K;
   }
}
