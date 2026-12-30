package com.ametium.mixin;

import com.ametium.CommandManager;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.gui.components.CommandSuggestions;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.CommandSuggestions.SuggestionsList;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({CommandSuggestions.class})
public abstract class CommandSuggestionsMixin {
   @Shadow
   @Final
   private EditBox input;
   @Shadow
   @Final
   private List commandUsage;
   @Shadow
   private boolean keepSuggestions;
   @Shadow
   private boolean currentParseIsCommand;
   @Shadow
   private boolean currentParseIsMessage;
   @Shadow
   private ParseResults currentParse;
   @Shadow
   private CompletableFuture pendingSuggestions;
   @Shadow
   private SuggestionsList suggestions;

   @Shadow
   public abstract void showSuggestions(boolean var1);

   @Inject(
      method = {"updateCommandInfo"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mx0(CallbackInfo var1) {
      String var2 = CommandManager.h();
      String var3 = this.input.getValue();
      if (var3.startsWith(var2)) {
         var1.cancel();
         if (this.currentParse != null && !this.currentParse.getReader().getString().equals(var3)) {
            this.currentParse = null;
         }

         this.currentParseIsCommand = false;
         this.currentParseIsMessage = false;
         if (!this.keepSuggestions) {
            this.input.setSuggestion(null);
            this.suggestions = null;
         }

         this.commandUsage.clear();
         StringReader var4 = new StringReader(var3);
         var4.setCursor(var2.length());
         CommandDispatcher var5 = CommandManager.o();
         if (this.currentParse == null) {
            this.currentParse = var5.parse(var4, CommandManager.A());
         }

         int var6 = this.input.getCursorPosition();
         if (var6 >= var2.length() && (this.suggestions == null || !this.keepSuggestions)) {
            CompletableFuture var7 = var5.getCompletionSuggestions(this.currentParse, var6);
            this.pendingSuggestions = var7;
            var7.thenRun(this::PmlqPCNY);
         }
      }
   }

   private void PmlqPCNY(CompletableFuture var1) {
      if (this.pendingSuggestions == var1 && var1.isDone()) {
         this.showSuggestions(false);
      }
   }
}
