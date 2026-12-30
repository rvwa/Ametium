package com.ametium;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class HelpCommand extends Command {
   public HelpCommand() {
      super("help", "Lists the commands.", new String[]{"commands"});
   }

   @Override
   public void q(LiteralArgumentBuilder var1) {
      var1.executes(HelpCommand::lbaKtOMP);
   }

   private static int lbaKtOMP(CommandContext var0) throws CommandSyntaxException {
      VclipCommand.Z();
      MutableComponent var4 = Component.literal("Commands:");

      for (Command var6 : CommandManager.V()) {
         var4.append("\n").append(Component.literal(CommandManager.h() + var6.W()).withStyle(ChatFormatting.WHITE));
         if (var6.e().length > 0) {
            var4.append(Component.literal(" (" + String.join(", ", var6.e()) + ")").withStyle(ChatFormatting.DARK_GRAY));
         }

         var4.append(Component.literal(" - " + var6.n()));
      }

      ChatMessages.D(var4);
      return 1;
   }
}
