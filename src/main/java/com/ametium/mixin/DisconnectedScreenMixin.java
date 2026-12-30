package com.ametium.mixin;

import com.ametium.AutoReconnectModule;
import com.ametium.ModuleManager;
import com.ametium.ReconnectButtonLabel;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({DisconnectedScreen.class})
public abstract class DisconnectedScreenMixin extends Screen {
   @Shadow
   @Final
   private LinearLayout layout;
   @Unique
   private Button fx0;
   @Unique
   private Button fx1;

   protected DisconnectedScreenMixin(Component var1) {
      super(var1);
   }

   @Inject(
      method = {"init"},
      at = {@At("TAIL")}
   )
   private void mx0(CallbackInfo var1) {
      AutoReconnectModule.g();
      if (AutoReconnectModule.n()) {
         this.fx0 = (Button)this.addRenderableWidget(
            Button.builder(Component.literal(ReconnectButtonLabel.f()), DisconnectedScreenMixin::PiknYiwP).width(200).build()
         );
         this.fx1 = (Button)this.addRenderableWidget(Button.builder(AutoReconnectModule.M(), DisconnectedScreenMixin::UfGLoECT).width(200).build());
         AutoReconnectModule.C(this.fx1);
         this.mx2();
      }
   }

   @Inject(
      method = {"repositionElements"},
      at = {@At("TAIL")}
   )
   private void mx1(CallbackInfo var1) {
      this.mx2();
   }

   @Unique
   private void mx2() {
      if (this.fx0 != null) {
         int var1 = this.width / 2 - 100;
         int var2 = Math.min(this.height / 2 + this.layout.getHeight() / 2, this.height - 30);
         this.fx0.setPosition(var1, var2 - 1);
         this.fx1.setPosition(var1, var2 + 20);
      }
   }

   private static void UfGLoECT(Button var0) {
      ((AutoReconnectModule)ModuleManager.O(AutoReconnectModule.class)).V();
      AutoReconnectModule.g();
      var0.setFocused(false);
   }

   private static void PiknYiwP(Button var0) {
      AutoReconnectModule.k();
   }
}
