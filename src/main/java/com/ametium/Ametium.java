package com.ametium;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Ametium implements ClientModInitializer {
   public static final String w = "ametium";
   public static final Logger M = LoggerFactory.getLogger("Ametium");
   private static int[] D;

   public static Identifier f(String var0) {
      return Identifier.fromNamespaceAndPath("ametium", var0);
   }

   public void onInitializeClient() {
      ModuleManager.r();
      ConfigManager.p();
      l();
      FriendManager.g();
      CommandManager.C();
      ClientTickEvents.START_CLIENT_TICK.register(Ametium::dLflvGWt);
      ClientTickEvents.END_CLIENT_TICK.register(Ametium::pMQpHWmi);
      ClientPlayConnectionEvents.DISCONNECT.register(Ametium::tSgJJEvI);
      LevelRenderEvents.COLLECT_SUBMITS.register(ModuleManager::r);
      HudElementRegistry.addLast(f("hud"), Ametium::YCltXxRY);
      ScreenEvents.AFTER_INIT.register(Ametium::fQszYnGr);
      ClientLifecycleEvents.CLIENT_STOPPING.register(Ametium::FxyUrPez);
   }

   private static void FxyUrPez(Minecraft var0) {
      ConfigManager.V();
   }

   private static void fQszYnGr(Minecraft var0, Screen var1, int var2, int var3) {
      if (var1 instanceof TitleScreen) {
         ScreenEvents.afterExtract(var1).register(Ametium::RDOhqbEH);
      }
   }

   private static void RDOhqbEH(Screen var0, GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      AmetiumFonts.f(var1, "Ametium ", 2, 2, -9677417);
      AmetiumFonts.f(var1, "by ItsDarexMC", 2 + AmetiumFonts.H("Ametium "), 2, -1);
   }

   private static void YCltXxRY(GuiGraphicsExtractor var0, DeltaTracker var1) {
      float var2 = var1.getGameTimeDeltaPartialTick(false);
      ModuleManager.E(var0, var2);
      HudManager.A(var0);
   }

   private static void tSgJJEvI(ClientPacketListener var0, Minecraft var1) {
      var1.execute(Ametium::FwRFNzQc);
   }

   private static void FwRFNzQc() {
      ModuleManager.a();
      ConfigManager.V();
   }

   private static void pMQpHWmi(Minecraft var0) {
      ConfigManager.K();
   }

   private static void dLflvGWt(Minecraft var0) {
      if (var0.player != null && var0.level != null) {
         ModuleManager.C();
      }
   }

   public static int[] l() {
      return D;
   }
}
