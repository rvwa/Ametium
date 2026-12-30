package com.ametium;

import com.ametium.mixin.ChatComponentAccessor;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class ChatMessages {
   static final Map n = new HashMap();

   ChatMessages() {
   }

   public static void Y(Module var0) {
      SpeedMineModule.y();
      Minecraft var4 = Minecraft.getInstance();
      if (var4.gui != null) {
         ChatComponent var5 = var4.gui.hud.getChat();
         boolean var6 = var0.u();
         MutableComponent var7 = Component.empty()
            .append(e())
            .append(Component.literal(" toggled ").withColor(11184810))
            .append(Component.literal(var0.u()).withStyle(ChatFormatting.WHITE))
            .append(Component.literal(var6 ? " on" : " off").withColor(var6 ? 2260510 : 8265248));
         Component var8 = (Component)n.put(var0, var7);
         if (var8 != null) {
            ChatComponentAccessor var9 = (ChatComponentAccessor)var5;
            if (var9.getAllMessages().removeIf(ChatMessages::pctDjQTh)) {
               var9.invokeRefreshTrimmedMessages();
            }
         }

         var5.addClientSystemMessage(var7);
      }
   }

   public static void D(Component var0) {
      Z(var0, 11184810);
   }

   public static void n(String var0) {
      D(Component.literal(var0));
   }

   public static void k(String var0) {
      Z(Component.literal(var0), 16733525);
   }

   static void Z(Component var0, int var1) {
      SpeedMineModule.y();
      Minecraft var5 = Minecraft.getInstance();
      if (var5.gui != null) {
         var5.gui
            .hud
            .getChat()
            .addClientSystemMessage(Component.empty().append(e()).append(Component.literal(" ")).append(Component.empty().withColor(var1).append(var0)));
      }
   }

   static MutableComponent e() {
      SpeedMineModule.y();
      MutableComponent var3 = Component.empty();
      int var4 = "AMETIUM".length() - 1;

      for (int var5 = 0; var5 <= var4; var5++) {
         int var6 = a(7099799, 16777215, (float)var5 / var4);
         var3.append(Component.literal(String.valueOf("AMETIUM".charAt(var5))).withColor(var6).withStyle(ChatFormatting.BOLD));
      }

      return var3;
   }

   static int a(int var0, int var1, float var2) {
      int var5 = Math.round((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var2);
      int var6 = Math.round((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var2);
      int var7 = Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var2);
      return var5 << 16 | var6 << 8 | var7;
   }

   private static boolean pctDjQTh(Component var0, GuiMessage var1) {
      return var1.content() == var0;
   }
}
