package com.ametium;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;

public class PrefixCommand extends Command {
   public PrefixCommand() {
      super("prefix", "Changes the command prefix.", new String[0]);
   }

   @Override
   public void q(LiteralArgumentBuilder var1) {
      var1.then(x("prefix", StringArgumentType.greedyString()).executes(PrefixCommand::bAEtEvCX));
      var1.executes(PrefixCommand::QPveqfII);
   }

   private static int QPveqfII(CommandContext var0) throws CommandSyntaxException {
      ChatMessages.n("Prefix is " + CommandManager.h() + ".");
      return 1;
   }

   private static int bAEtEvCX(CommandContext var0) throws CommandSyntaxException {
      VclipCommand.Z();
      String var4 = StringArgumentType.getString(var0, "prefix").trim();
      if (!var4.isEmpty() && !var4.startsWith("/")) {
         CommandManager.g(var4);
         ChatMessages.n("Prefix set to " + CommandManager.h() + ".");
         return 1;
      } else {
         ChatMessages.k("Invalid prefix.");
         return 0;
      }
   }
}
