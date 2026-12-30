package com.ametium;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;

public class PlaceholderFormatter {
   private static final DateTimeFormatter I = DateTimeFormatter.ofPattern("HH:mm:ss");

   public static String J(String var0) {
      HudElement.Y();
      Minecraft var4 = Minecraft.getInstance();
      boolean var5 = GameInfo.D();
      String var6 = String.valueOf(GameInfo.U());
      return var0.replace("(fps)", String.valueOf(var4.getFps()))
         .replace("(tps)", String.format(Locale.ROOT, "%.1f", TpsTracker.C()))
         .replace("(time)", LocalTime.now().format(I))
         .replace("(server)", GameInfo.F())
         .replace("(name)", GameInfo.i())
         .replace("(x)", var5 ? String.valueOf(var4.player.getBlockX()) : "0")
         .replace("(y)", var5 ? String.valueOf(var4.player.getBlockY()) : "64")
         .replace("(z)", var5 ? String.valueOf(var4.player.getBlockZ()) : "0")
         .replace("(ping)", var6)
         .replace("(ms)", var6)
         .replace("(speed)", String.format(Locale.ROOT, "%.2f", GameInfo.S()))
         .replace("(yaw)", String.format(Locale.ROOT, "%.1f", Mth.wrapDegrees(GameInfo.P())))
         .replace("(pitch)", String.format(Locale.ROOT, "%.1f", GameInfo.n()))
         .replace("(facing)", GameInfo.f(GameInfo.P()))
         .replace("(biome)", GameInfo.q().toLowerCase(Locale.ROOT))
         .replace("(hp)", String.format(Locale.ROOT, "%.1f", GameInfo.s()))
         .replace("(ram)", String.valueOf(GameInfo.g()));
   }
}
