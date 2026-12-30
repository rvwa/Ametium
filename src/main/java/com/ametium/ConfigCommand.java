package com.ametium;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class ConfigCommand extends Command {
   public ConfigCommand() {
      VclipCommand.Z();
      super("config", "Save, load, export and import configs.", new String[]{"cfg", "preset"});
   }

   @Override
   public void q(LiteralArgumentBuilder var1) {
      var1.then(H("save").then(x("config", StringArgumentType.string()).suggests(CommandArguments.u).executes(ConfigCommand::Q)));
      var1.then(H("load").then(x("config", StringArgumentType.string()).suggests(CommandArguments.u).executes(ConfigCommand::S)));
      var1.then(H("delete").then(x("config", StringArgumentType.string()).suggests(CommandArguments.u).executes(ConfigCommand::n)));
      VclipCommand.Z();
      var1.then(
         H("rename")
            .then(x("config", StringArgumentType.string()).suggests(CommandArguments.u).then(x("name", StringArgumentType.string()).executes(ConfigCommand::f)))
      );
      var1.then(H("list").executes(ConfigCommand::jbhSgTEA));
      var1.then(H("export").then(x("module", StringArgumentType.word()).suggests(CommandArguments.h).executes(ConfigCommand::J)));
      var1.then(H("import").executes(ConfigCommand::kVkgqZAk));
      var1.then(H("restore").executes(ConfigCommand::GgpPJuWD));
      var1.then(H("undo").executes(ConfigCommand::KnyMRxcT));
      var1.executes(ConfigCommand::CLfkSeJA);
   }

   private static int Q(CommandContext var0) {
      int[] var3 = VclipCommand.Z();
      String var4 = StringArgumentType.getString(var0, "config");
      if (!o(var4)) {
         ChatMessages.k("Invalid config name.");
         return 0;
      } else {
         try {
            ConfigHistory.w(var4);
            ChatMessages.n("Config " + var4 + " has been saved.");
         } catch (IOException var6) {
            ChatMessages.k("Failed to save config " + var4 + ".");
         }

         return 1;
      }
   }

   private static int S(CommandContext var0) throws CommandSyntaxException {
      String var3 = CommandArguments.n(var0);

      try {
         ConfigHistory.z(var3);
         ChatMessages.n("Config " + var3 + " has been loaded.");
         S.execute(ConfigCommand::t);
      } catch (Exception var5) {
         ChatMessages.k("Failed to load config " + var3 + ".");
      }

      return 1;
   }

   private static int n(CommandContext var0) throws CommandSyntaxException {
      VclipCommand.Z();
      String var4 = CommandArguments.n(var0);
      if (ConfigHistory.e(var4)) {
         ChatMessages.k("You can't delete the default config.");
         return 0;
      } else {
         try {
            ConfigHistory.x(var4);
            ChatMessages.n("Config " + var4 + " has been deleted.");
         } catch (IOException var6) {
            ChatMessages.k("Failed to delete config " + var4 + ".");
         }

         return 1;
      }
   }

   private static int f(CommandContext var0) throws CommandSyntaxException {
      VclipCommand.Z();
      String var4 = CommandArguments.n(var0);
      String var5 = StringArgumentType.getString(var0, "name");
      if (!o(var5)) {
         ChatMessages.k("Invalid config name.");
         return 0;
      } else if (!ConfigHistory.e(var4) && !ConfigHistory.e(var5)) {
         try {
            if (ConfigHistory.q(var4, var5)) {
               ChatMessages.n("The name of " + var4 + " has been set to " + var5 + ".");
            }
         } catch (IOException var7) {
            ChatMessages.k("Failed to rename config " + var4 + ".");
         }

         return 1;
      } else {
         ChatMessages.k("You can't rename the default config.");
         return 0;
      }
   }

   private static int U() {
      VclipCommand.Z();
      List var3 = ConfigHistory.t();
      ChatMessages.n("Config list: " + (var3.isEmpty() ? "none" : String.join(", ", var3)) + ".");
      return 1;
   }

   private static int J(CommandContext var0) throws CommandSyntaxException {
      Module var3 = CommandArguments.e(var0, "module");
      S.keyboardHandler.setClipboard(p(var3));
      ChatMessages.D(
         Component.literal("Successfully copied ").append(Component.literal(var3.u()).withStyle(ChatFormatting.GRAY)).append(" config to your clipboard")
      );
      return 1;
   }

   private static int o() {
      try {
         Module var2 = ModuleConfigImporter.k(S.keyboardHandler.getClipboard());
         ChatMessages.D(
            Component.literal("Successfully loaded ").append(Component.literal(var2.u()).withStyle(ChatFormatting.GRAY)).append(" config from your clipboard")
         );
      } catch (IllegalStateException | JsonParseException | IllegalArgumentException var3) {
         ChatMessages.k("Failed to load module config due to invalid input");
      } catch (Exception var4) {
         ChatMessages.k("Failed to load module config due to an unknown reason");
      }

      return 1;
   }

   private static int q() {
      try {
         String var3 = ConfigHistory.p();
         if (var3 == null) {
            ChatMessages.k("Nothing to undo.");
         } else {
            ChatMessages.n(var3);
         }
      } catch (Exception var4) {
         ChatMessages.k("Failed to undo config change.");
      }

      return 1;
   }

   private static int j() {
      String var2 = CommandManager.h() + "config";
      ChatMessages.n(var2 + " <load|save|delete> <name>  /  " + var2 + " rename <name> <new>  /  " + var2 + " list");
      ChatMessages.n(var2 + " export <module>  /  " + var2 + " import  /  " + var2 + " undo");
      return 1;
   }

   private static void t() {
      MutableComponent var3 = Component.literal("Config binds: ");
      VclipCommand.Z();
      boolean var4 = false;

      for (Module var6 : ModuleManager.P()) {
         int var7 = (Integer)var6.I().U();
         if (var7 != -1) {
            var3.append("\n").append(var6.u()).append(" - ").append(KeyNames.O(var7));
            var4 = true;
         }
      }

      if (var4) {
         ChatMessages.D(var3);
      }
   }

   private static int CLfkSeJA(CommandContext var0) throws CommandSyntaxException {
      return j();
   }

   private static int KnyMRxcT(CommandContext var0) throws CommandSyntaxException {
      return q();
   }

   private static int GgpPJuWD(CommandContext var0) throws CommandSyntaxException {
      return q();
   }

   private static int kVkgqZAk(CommandContext var0) throws CommandSyntaxException {
      return o();
   }

   private static int jbhSgTEA(CommandContext var0) throws CommandSyntaxException {
      return U();
   }

   public static boolean o(String var0) {
      if (!var0.isBlank() && var0.length() <= 64) {
         String var4 = var0.toLowerCase(Locale.ROOT);
         return !var4.contains("/") && !var4.contains("\\") && !var4.contains("..") && !var4.contains(":");
      } else {
         return false;
      }
   }

   public static String p(Module var0) {
      JsonObject var4 = new JsonObject();
      var4.add("settings", ConfigManager.C(var0.d(), ConfigSection.MODULES::n));
      boolean var3 = false;
      JsonObject var5 = ConfigManager.C(var0.d(), ConfigSection.COLORS::n);
      var5.entrySet().forEach(ConfigCommand::ErhIqzQD);
      var4.addProperty("m", var0.u());
      return Base64.getEncoder().encodeToString(var4.toString().getBytes(StandardCharsets.UTF_8));
   }

   static void ErhIqzQD(JsonObject var0, Entry var1) {
      var0.getAsJsonObject("settings").add((String)var1.getKey(), (JsonElement)var1.getValue());
   }
}
