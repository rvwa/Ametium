package com.ametium.mixin;

import com.ametium.KeyNames;
import com.ametium.ModuleManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({MouseHandler.class})
public class MouseHandlerMixin {
   @Shadow
   @Final
   private Minecraft minecraft;

   @Inject(
      method = {"onButton"},
      at = {@At("HEAD")}
   )
   private void mx0(long var1, MouseButtonInfo var3, int var4, CallbackInfo var5) {
      if (var4 == 1 && this.minecraft.gui.screen() == null && this.minecraft.player != null) {
         ModuleManager.W(KeyNames.O(var3.button()));
      }
   }
}
