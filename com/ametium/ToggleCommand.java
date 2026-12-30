package com.ametium;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;

public class ToggleCommand extends Command {
   public ToggleCommand() {
      super("toggle", "Toggles a module.", new String[]{"t"});
   }

   @Override
   public void q(LiteralArgumentBuilder var1) {
      var1.then(x("module", StringArgumentType.word()).suggests(CommandArguments.h).executes(ToggleCommand::NLXaOWin));
   }

   private static int NLXaOWin(CommandContext var0) throws CommandSyntaxException {
      Module var3 = CommandArguments.e(var0, "module");
      var3.V();
      ChatMessages.Y(var3);
      return 1;
   }
}
