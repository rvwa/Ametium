package com.ametium;

import com.google.gson.JsonObject;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.server.permissions.Permission;

public class CommandManager {
   private static final Path z = ConfigManager.h.resolve("commands.json");
   private static final CommandDispatcher q = new CommandDispatcher();
   private static final List o = new ArrayList();
   private static ClientSuggestionProvider E;
   private static String T = ",";

   public static void C() {
      R(new BindCommand());
      R(new FolderCommand());
      Command.Z();
      R(new FriendCommand());
      R(new HelpCommand());
      R(new PrefixCommand());
      R(new ConfigCommand());
      R(new ToggleCommand());
      R(new VclipCommand());
      o.sort(Comparator.comparing(Command::W));
      E();
   }

   private static void R(Command var0) {
      LiteralArgumentBuilder var4 = LiteralArgumentBuilder.literal(var0.W());
      var0.q(var4);
      LiteralCommandNode var5 = q.register(var4);
      String[] var6 = var0.e();
      Command.Z();

      for (String var9 : var6) {
         LiteralArgumentBuilder var10 = LiteralArgumentBuilder.literal(var9);

         for (CommandNode var12 : var5.getChildren()) {
            var10.then(var12);
         }

         if (var5.getCommand() != null) {
            var10.executes(var5.getCommand());
         }

         q.register(var10);
      }

      o.add(var0);
   }

   public static CommandDispatcher o() {
      return q;
   }

   public static ClientSuggestionProvider A() {
      if (E == null) {
         E = new ClientSuggestionProvider(null, Minecraft.getInstance(), CommandManager::ylOOCuxH);
      }

      return E;
   }

   public static List V() {
      return o;
   }

   public static boolean S(String var0) {
      if (!var0.startsWith(T)) {
         return false;
      } else {
         L(var0.substring(T.length()));
         return true;
      }
   }

   public static void L(String var0) {
      if (var0.isBlank()) {
         ChatMessages.k("Unknown command. Use " + T + "help.");
      } else {
         ParseResults var4 = q.parse(var0, A());

         try {
            q.execute(var4);
         } catch (CommandSyntaxException var6) {
            ChatMessages.k(var6.getRawMessage().getString() + k(var0));
         } catch (Exception var7) {
            ChatMessages.k("Command failed: " + var7.getMessage());
            Ametium.M.error("Command failed: {}", var0, var7);
         }
      }
   }

   private static String k(String var0) {
      String var3 = var0.split(" ", 2)[0];
      CommandNode var4 = q.getRoot().getChild(var3.toLowerCase());
      if (var4 == null) {
         return ". Use " + T + "help.";
      } else {
         String[] var5 = q.getAllUsage(var4, A(), true);
         if (var5.length == 0) {
            return ".";
         } else {
            String var10000 = T;
            String var6 = String.join(" | ", var5);
            String var8 = var10000;
            return ". Usage: " + var8 + var3 + " " + var6;
         }
      }
   }

   public static String h() {
      return T;
   }

   public static void g(String var0) {
      if (var0 != null && !var0.isBlank()) {
         T = var0.substring(0, 1);
         z();
      }
   }

   private static void E() {
      if (Files.exists(z)) {
         try {
            JsonObject var3 = (JsonObject)ConfigManager.D.fromJson(Files.readString(z), JsonObject.class);
            if (var3 != null && var3.has("prefix")) {
               String var4 = var3.get("prefix").getAsString();
               if (!var4.isBlank()) {
                  T = var4.substring(0, 1);
               }
            }
         } catch (Exception var5) {
            Ametium.M.warn("Could not load commands.json", var5);
         }
      }
   }

   private static void z() {
      try {
         JsonObject var2 = new JsonObject();
         var2.addProperty("prefix", T);
         Files.createDirectories(z.getParent());
         Files.writeString(z, ConfigManager.D.toJson(var2));
      } catch (Exception var3) {
         Ametium.M.warn("Could not save commands.json", var3);
      }
   }

   private static boolean ylOOCuxH(Permission var0) {
      return true;
   }
}
