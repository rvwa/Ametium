package com.ametium.mixin;

import com.ametium.TooltipsModule;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({GuiGraphicsExtractor.class})
public class GuiGraphicsExtractorMixin {
   @Inject(
      method = {"itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V"},
      at = {@At("HEAD")}
   )
   private void mx0(Font var1, ItemStack var2, int var3, int var4, String var5, CallbackInfo var6) {
      TooltipsModule.O((GuiGraphicsExtractor)this, var2, var3, var4);
   }
}
