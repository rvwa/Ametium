package com.ametium;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;

public class FriendCommand extends Command {
   public FriendCommand() {
      super("friend", "Manage your friends list.", new String[]{"friends", "f"});
   }

   @Override
   public void q(LiteralArgumentBuilder var1) {
      VclipCommand.Z();
      var1.then(
         ((LiteralArgumentBuilder)H("add").executes(FriendCommand::xloCLPpp))
            .then(x("names", StringArgumentType.greedyString()).suggests(FriendCommand::heaKyJkJ).executes(FriendCommand::R))
      );

      for (String var8 : new String[]{"remove", "delete", "del"}) {
         var1.then(
            ((LiteralArgumentBuilder)H(var8).executes(FriendCommand::PsCrgqut))
               .then(x("names", StringArgumentType.greedyString()).suggests(FriendCommand::VZSMMqcq).executes(FriendCommand::r))
         );
      }

      var1.then(H("list").executes(FriendCommand::MgVARYlN));
      var1.then(H("clear").executes(FriendCommand::uIHZjOqa));
      var1.executes(FriendCommand::OMwAftVG);
   }

   private static int T() {
      VclipCommand.Z();
      String var3 = q();
      if (var3 == null) {
         ChatMessages.k("You're not looking at a player.");
         return 0;
      } else {
         if (FriendManager.V(var3)) {
            ChatMessages.n(var3 + " has been added to your friends list");
         } else {
            ChatMessages.n(var3 + " is already in your friends list");
         }

         return 1;
      }
   }

   private static int u() {
      VclipCommand.Z();
      String var3 = q();
      if (var3 == null) {
         ChatMessages.k("You're not looking at a player.");
         return 0;
      } else {
         if (FriendManager.j(var3)) {
            ChatMessages.n(var3 + " was removed from your friends list");
         } else {
            ChatMessages.n(var3 + " is not in your friends list");
         }

         return 1;
      }
   }

   private static int R(CommandContext var0) {
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      VclipCommand.Z();

      for (String var9 : f(var0)) {
         if (FriendManager.V(var9)) {
            var4.add(var9);
         } else {
            var5.add(var9);
         }
      }

      if (!var4.isEmpty()) {
         ChatMessages.n(String.join(", ", var4) + (var4.size() == 1 ? " has" : " have") + " been added to your friends list");
      }

      if (!var5.isEmpty()) {
         ChatMessages.n(String.join(", ", var5) + (var5.size() == 1 ? " is" : " are") + " already in your friends list");
      }

      return 1;
   }

   private static int r(CommandContext var0) {
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      String[] var6 = f(var0);
      VclipCommand.Z();

      for (String var9 : var6) {
         if (FriendManager.j(var9)) {
            var4.add(var9);
         } else {
            var5.add(var9);
         }
      }

      if (!var4.isEmpty()) {
         ChatMessages.n(String.join(", ", var4) + " was removed from your friends list");
      }

      if (!var5.isEmpty()) {
         ChatMessages.n(String.join(", ", var5) + (var5.size() == 1 ? " is" : " are") + " not your friends");
      }

      return 1;
   }

   private static int r() {
      VclipCommand.Z();
      List var3 = FriendManager.J();
      ChatMessages.n("Friends list: " + (var3.isEmpty() ? "none" : String.join(", ", var3)));
      return 1;
   }

   private static String[] f(CommandContext var0) {
      return StringArgumentType.getString(var0, "names").trim().split("\\s+");
   }

   private static String q() {
      VclipCommand.Z();
      return S.hitResult instanceof EntityHitResult var3 && var3.getEntity() instanceof Player var4 ? var4.getGameProfile().name() : null;
   }

   private static Stream P() {
      return S.getConnection() == null
         ? Stream.empty()
         : S.getConnection().getOnlinePlayers().stream().<GameProfile>map(PlayerInfo::getProfile).map(FriendCommand::lzdigAiD);
   }

   private static CompletableFuture r(SuggestionsBuilder var0, Stream var1, Predicate var2) {
      VclipCommand.Z();
      String var6 = var0.getInput();
      int var7 = var6.lastIndexOf(32);
      int var8 = var7 >= var0.getStart() ? var7 + 1 : var0.getStart();
      String var9 = var6.substring(var0.getStart()).toLowerCase();
      List var10 = List.of(var9.split("\\s+"));
      return SharedSuggestionProvider.suggest(var1.filter(var2).filter(FriendCommand::YTZRsALe), var0.createOffset(var8));
   }

   private static boolean YTZRsALe(List var0, String var1) {
      return !var0.contains(var1.toLowerCase());
   }

   private static String lzdigAiD(GameProfile var0) {
      return var0.name();
   }

   private static int OMwAftVG(CommandContext var0) throws CommandSyntaxException {
      return r();
   }

   private static int uIHZjOqa(CommandContext var0) throws CommandSyntaxException {
      ChatMessages.n("Removed " + FriendManager.l() + " friends.");
      return 1;
   }

   private static int MgVARYlN(CommandContext var0) throws CommandSyntaxException {
      return r();
   }

   private static CompletableFuture VZSMMqcq(CommandContext var0, SuggestionsBuilder var1) throws CommandSyntaxException {
      return r(var1, FriendManager.J().stream(), FriendCommand::klhxTTwY);
   }

   private static boolean klhxTTwY(String var0) {
      return true;
   }

   private static int PsCrgqut(CommandContext var0) throws CommandSyntaxException {
      return u();
   }

   private static CompletableFuture heaKyJkJ(CommandContext var0, SuggestionsBuilder var1) throws CommandSyntaxException {
      return r(var1, P(), FriendCommand::MbkZSknE);
   }

   private static boolean MbkZSknE(String var0) {
      return !FriendManager.H(var0);
   }

   private static int xloCLPpp(CommandContext var0) throws CommandSyntaxException {
      return T();
   }
}
