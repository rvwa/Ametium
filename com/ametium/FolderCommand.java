package com.ametium;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.util.Util;

public class FolderCommand extends Command {
   private static final String c = "Failed to open folder ";

   public FolderCommand() {
      super("folder", "Opens the client folder.", new String[]{"openfolder"});
   }

   @Override
   public void q(LiteralArgumentBuilder var1) {
      var1.executes(FolderCommand::ueshvUcV);
      var1.then(H("configs").executes(FolderCommand::McjxqFJA));
      var1.then(H("kits").executes(FolderCommand::hXWeImgL));
   }

   private static int Z(Path var0) {
      try {
         Files.createDirectories(var0);
         Util.getPlatform().openPath(var0);
      } catch (Exception var4) {
         ChatMessages.k(c + var0.getFileName() + ".");
      }

      return 1;
   }

   private static int hXWeImgL(CommandContext var0) throws CommandSyntaxException {
      return Z(ConfigManager.h.resolve("kits"));
   }

   private static int McjxqFJA(CommandContext var0) throws CommandSyntaxException {
      return Z(ConfigManager.K);
   }

   private static int ueshvUcV(CommandContext var0) throws CommandSyntaxException {
      return Z(ConfigManager.h);
   }
}
