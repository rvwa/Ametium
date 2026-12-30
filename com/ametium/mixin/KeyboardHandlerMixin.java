package com.ametium.mixin;

import com.ametium.ClickGuiModule;
import com.ametium.ClickGuiScreen;
import com.ametium.CommandManager;
import com.ametium.ModuleManager;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({KeyboardHandler.class})
public class KeyboardHandlerMixin {
   @Shadow
   @Final
   private Minecraft minecraft;

   @Inject(
      method = {"keyPress"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(long var1, int var3, KeyEvent var4, CallbackInfo var5) {
      if (var3 == 1 && var4.key() != -1) {
         if (this.minecraft.gui.screen() == null && this.minecraft.player != null) {
            ModuleManager.W(var4.key());
            if (this.minecraft.gui.screen() != null) {
               var5.cancel();
            }
         } else if (this.minecraft.gui.screen() instanceof TitleScreen
            && var4.key() == (Integer)((ClickGuiModule)ModuleManager.O(ClickGuiModule.class)).I().U()) {
            this.minecraft.gui.setScreen(new ClickGuiScreen());
            var5.cancel();
         }
      }
   }

   @Inject(
      method = {"charTyped"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx1(long var1, CharacterEvent var3, CallbackInfo var4) {
      if (var1 == this.minecraft.getWindow().handle() && this.minecraft.gui.screen() == null && this.minecraft.player != null) {
         String var5 = CommandManager.h();
         if (var5.length() == 1 && var3.codepoint() == var5.charAt(0)) {
            this.minecraft.gui.setScreen(new ChatScreen(var5, false));
            var4.cancel();
         }
      }
   }
}
