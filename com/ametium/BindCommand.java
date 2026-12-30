package com.ametium;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;

public class BindCommand extends Command {
   public BindCommand() {
      super("bind", "Binds a module to a key.", new String[0]);
   }

   @Override
   public void q(LiteralArgumentBuilder var1) {
      var1.then(x("module", StringArgumentType.word()).suggests(CommandArguments.h).then(x("key", StringArgumentType.word()).executes(BindCommand::QaZRyGDo)));
   }

   private static Integer N(String var0) {
      if (!var0.equalsIgnoreCase("none") && !var0.equalsIgnoreCase("unbind")) {
         String var4 = var0.replace(" ", "");

         for (int var5 = 0; var5 <= 7; var5++) {
            int var6 = KeyNames.O(var5);
            if (KeyNames.O(var6).replace(" ", "").equalsIgnoreCase(var4)) {
               return var6;
            }
         }

         for (int var7 = 32; var7 <= 348; var7++) {
            if (KeyNames.O(var7).replace(" ", "").equalsIgnoreCase(var4)) {
               return var7;
            }
         }

         return null;
      } else {
         return -1;
      }
   }

   private static int QaZRyGDo(CommandContext var0) throws CommandSyntaxException {
      VclipCommand.Z();
      Module var4 = CommandArguments.e(var0, "module");
      String var5 = StringArgumentType.getString(var0, "key");
      Integer var6 = N(var5);
      if (var6 == null) {
         ChatMessages.k("Unknown key " + var5 + ".");
         return 0;
      } else {
         var4.I().w(var6);
         ConfigManager.V();
         ChatMessages.n(var4.u() + " bound to " + KeyNames.O(var6) + ".");
         return 1;
      }
   }
}
