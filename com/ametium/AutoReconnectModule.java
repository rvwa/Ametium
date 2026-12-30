package com.ametium;

import java.util.Locale;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.network.chat.Component;

public class AutoReconnectModule extends Module {
   static ServerData H;
   static long w;
   static Button U;
   final NumberSetting A = (NumberSetting)this.e(NumberSetting.X("Minutes", 0, 0, 15));
   final NumberSetting O = (NumberSetting)this.e(NumberSetting.l("Seconds", 5.0, 0.0, 59.0));

   public AutoReconnectModule() {
      super("AutoReconnect", Category.PLAYER);
      ClientTickEvents.END_CLIENT_TICK.register(AutoReconnectModule::HctFhSSi);
   }

   public float A() {
      return ((Double)this.O.U()).floatValue() + this.A.c() * 60;
   }

   public static void A(ServerData var0) {
      H = var0;
   }

   public static boolean n() {
      return H != null;
   }

   public static void g() {
      w = System.currentTimeMillis();
   }

   public static void C(Button var0) {
      U = var0;
   }

   public static Component M() {
      boolean var2 = ModuleManager.z(AutoReconnectModule.class);
      String var3 = var2 ? ChatFormatting.GREEN + String.format(Locale.ROOT, "%.1fs", n()) : ChatFormatting.RED + "OFF";
      return Component.literal("AutoReconnect " + var3);
   }

   public static void k() {
      if (H != null) {
         U = null;
         JoinMultiplayerScreen var0 = new JoinMultiplayerScreen(new TitleScreen());
         ConnectScreen.startConnecting(var0, q(), ServerAddress.parseString(H.ip), H, true, null);
      }
   }

   static void b() {
      if (U != null) {
         if (!(q().gui.screen() instanceof DisconnectedScreen)) {
            U = null;
         } else {
            U.setMessage(M());
            if (ModuleManager.z(AutoReconnectModule.class) && n() <= 0.0F) {
               k();
            }
         }
      }
   }

   static float n() {
      float var0 = ((AutoReconnectModule)ModuleManager.O(AutoReconnectModule.class)).A();
      return Math.max(var0 - (float)(System.currentTimeMillis() - w) / 1000.0F, 0.0F);
   }

   static final Minecraft q() {
      return K;
   }

   private static void HctFhSSi(Minecraft var0) {
      b();
   }
}
