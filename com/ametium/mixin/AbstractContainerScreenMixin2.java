package com.ametium.mixin;

import com.ametium.DropAllButtonLabel;
import com.ametium.DropBoxButtonLabel;
import com.ametium.DumpButtonLabel;
import com.ametium.InvenManagerModule;
import com.ametium.InventoryButtonLabels;
import com.ametium.ModuleManager;
import com.ametium.RekitButtonLabel;
import com.ametium.StealButtonLabel;
import java.util.function.Consumer;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.inventory.ShulkerBoxScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({AbstractContainerScreen.class})
public abstract class AbstractContainerScreenMixin2 extends Screen {
   @Unique
   private static final int fx0 = 5;
   @Unique
   private static final int fx1 = 70;
   @Unique
   private static final int fx2 = 18;
   @Unique
   private static final int fx3 = 20;
   @Unique
   private int fx4;

   protected AbstractContainerScreenMixin2(Component var1) {
      super(var1);
   }

   @Inject(
      method = {"init"},
      at = {@At("TAIL")}
   )
   private void mx0(CallbackInfo var1) {
      InvenManagerModule var2 = (InvenManagerModule)ModuleManager.O(InvenManagerModule.class);
      if (var2.u()) {
         boolean var4 = this instanceof ContainerScreen || this instanceof ShulkerBoxScreen;
         boolean var5 = this instanceof InventoryScreen;
         if (var4 || var5) {
            this.fx4 = 5;
            this.mx1(InventoryButtonLabels.x(), AbstractContainerScreenMixin2::oGBDKTZO);
            this.mx1(RekitButtonLabel.l(), AbstractContainerScreenMixin2::QIohPAiD);
            if (var4) {
               this.mx1(StealButtonLabel.t(), InvenManagerModule::c);
               this.mx1(DumpButtonLabel.Y(), InvenManagerModule::F);
               this.mx1(DropBoxButtonLabel.b(), InvenManagerModule::J);
               this.mx1(InventoryButtonLabels.E(), InvenManagerModule::P);
            }

            this.mx1(DropAllButtonLabel.h(), InvenManagerModule::R);
         }
      }
   }

   @Unique
   private void mx1(String var1, Consumer var2) {
      this.addRenderableWidget(Button.builder(Component.literal(var1), AbstractContainerScreenMixin2::XPCgkDBW).bounds(5, this.fx4, 70, 18).build());
      this.fx4 += 20;
   }

   private static void XPCgkDBW(Consumer var0, Button var1) {
      InvenManagerModule var2 = (InvenManagerModule)ModuleManager.O(InvenManagerModule.class);
      if (var2.u()) {
         var0.accept(var2);
      }
   }

   private static void QIohPAiD(InvenManagerModule var0) {
      var0.k("default");
   }

   private static void oGBDKTZO(InvenManagerModule var0) {
      var0.K("default");
   }
}
