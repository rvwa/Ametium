package com.ametium.mixin;

import com.ametium.InvenTweaksModule;
import com.ametium.ModuleManager;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({AbstractContainerScreen.class})
public class AbstractContainerScreenMixin {
   @Inject(
      method = {"mouseClicked"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(MouseButtonEvent var1, boolean var2, CallbackInfoReturnable var3) {
      if (ModuleManager.z(InvenTweaksModule.class)) {
         if (((InvenTweaksModule)ModuleManager.O(InvenTweaksModule.class)).l((AbstractContainerScreen)this, var1)) {
            var3.setReturnValue(true);
         }
      }
   }

   @Inject(
      method = {"mouseDragged"},
      at = {@At("HEAD")}
   )
   private void mx1(MouseButtonEvent var1, double var2, double var4, CallbackInfoReturnable var6) {
      if (ModuleManager.z(InvenTweaksModule.class)) {
         ((InvenTweaksModule)ModuleManager.O(InvenTweaksModule.class)).V((AbstractContainerScreen)this, var1);
      }
   }

   @Inject(
      method = {"mouseReleased"},
      at = {@At("HEAD")}
   )
   private void mx2(MouseButtonEvent var1, CallbackInfoReturnable var2) {
      ((InvenTweaksModule)ModuleManager.O(InvenTweaksModule.class)).U();
   }
}
