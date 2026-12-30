package com.ametium.mixin;

import com.ametium.FastUseModule;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Minecraft.class})
public class MinecraftMixin4 {
   @Shadow
   private int rightClickDelay;

   @Inject(
      method = {"startUseItem"},
      at = {@At("RETURN")}
   )
   private void mx0(CallbackInfo var1) {
      this.rightClickDelay = Math.min(this.rightClickDelay, FastUseModule.X());
   }
}
