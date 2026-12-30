package com.ametium.mixin;

import com.ametium.BetterChatModule;
import com.ametium.ModuleManager;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.chat.GuiMessageSource;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MessageSignature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ChatComponent.class})
public abstract class ChatComponentMixin {
   @Unique
   private boolean fx0;

   @Shadow
   protected abstract void addMessage(Component var1, MessageSignature var2, GuiMessageSource var3, GuiMessageTag var4);

   @Inject(
      method = {"addMessage"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(Component var1, MessageSignature var2, GuiMessageSource var3, GuiMessageTag var4, CallbackInfo var5) {
      if (!this.fx0 && ModuleManager.z(BetterChatModule.class)) {
         Component var6 = ((BetterChatModule)ModuleManager.O(BetterChatModule.class)).s((ChatComponent)this, var1, var3);
         if (var6 != var1) {
            var5.cancel();
            if (var6 != null) {
               this.fx0 = true;

               try {
                  this.addMessage(var6, var2, var3, var4);
               } finally {
                  this.fx0 = false;
               }
            }
         }
      }
   }
}
