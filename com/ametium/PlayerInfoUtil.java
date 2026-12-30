package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.entity.player.Player;

public class PlayerInfoUtil {
   PlayerInfoUtil() {
   }

   public static boolean h(Player var0) {
      return Q(var0) == null;
   }

   public static int t(Player var0) {
      SpeedMineModule.y();
      PlayerInfo var4 = Q(var0);
      return var4 == null ? 0 : var4.getLatency();
   }

   static PlayerInfo Q(Player var0) {
      SpeedMineModule.y();
      ClientPacketListener var4 = Minecraft.getInstance().getConnection();
      return var4 == null ? null : var4.getPlayerInfo(var0.getUUID());
   }
}
