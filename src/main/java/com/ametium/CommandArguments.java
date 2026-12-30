package com.ametium;

import com.mojang.brigadier.Message;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.concurrent.CompletableFuture;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;

public class CommandArguments {
   private static final DynamicCommandExceptionType R = new DynamicCommandExceptionType(CommandArguments::gJqqVVWS);
   private static final DynamicCommandExceptionType m = new DynamicCommandExceptionType(CommandArguments::WIQCRolx);
   public static final SuggestionProvider h = CommandArguments::XTIAApNm;
   public static final SuggestionProvider u = CommandArguments::vIaJRGyE;

   public static Module e(CommandContext var0, String var1) throws CommandSyntaxException {
      Command.Z();
      String var5 = StringArgumentType.getString(var0, var1);

      for (Module var7 : ModuleManager.P()) {
         if (var7.u().equalsIgnoreCase(var5)) {
            return var7;
         }
      }

      throw R.create(var5);
   }

   public static String n(CommandContext var0) throws CommandSyntaxException {
      Command.Z();
      String var4 = StringArgumentType.getString(var0, "config");
      String var5 = ConfigHistory.k(var4);
      if (var5 == null) {
         throw m.create(var4);
      } else {
         return var5;
      }
   }

   private static CompletableFuture vIaJRGyE(CommandContext var0, SuggestionsBuilder var1) throws CommandSyntaxException {
      return SharedSuggestionProvider.suggest(ConfigHistory.t().stream().map(StringArgumentType::escapeIfRequired), var1);
   }

   private static CompletableFuture XTIAApNm(CommandContext var0, SuggestionsBuilder var1) throws CommandSyntaxException {
      return SharedSuggestionProvider.suggest(ModuleManager.P().stream().map(Module::u), var1);
   }

   private static Message WIQCRolx(Object var0) {
      return Component.literal("Config not found " + var0);
   }

   private static Message gJqqVVWS(Object var0) {
      return Component.literal("Module not found " + var0);
   }
}
