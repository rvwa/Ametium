package com.ametium;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class FriendManager {
   private static final Path b = ConfigManager.h.resolve("friends.json");
   private static final Map C = new LinkedHashMap();

   public static boolean H(String var0) {
      return var0 != null && C.containsKey(var0.toLowerCase(Locale.ROOT));
   }

   public static boolean B(Entity var0) {
      return var0 instanceof Player var4 && H(var4.getGameProfile().name());
   }

   public static boolean V(String var0) {
      boolean var3 = false;
      String var4 = var0.toLowerCase(Locale.ROOT);
      if (C.containsKey(var4)) {
         return false;
      } else {
         C.put(var4, var0);
         o();
         return true;
      }
   }

   public static boolean j(String var0) {
      if (C.remove(var0.toLowerCase(Locale.ROOT)) == null) {
         return false;
      } else {
         o();
         return true;
      }
   }

   public static int l() {
      int var0 = C.size();
      C.clear();
      o();
      return var0;
   }

   public static List J() {
      return new ArrayList(C.values());
   }

   public static void g() {
      boolean var2 = false;
      C.clear();
      if (Files.exists(b)) {
         try {
            JsonArray var3 = (JsonArray)ConfigManager.D.fromJson(Files.readString(b), JsonArray.class);
            if (var3 == null) {
               return;
            }

            for (JsonElement var5 : var3) {
               String var6 = var5.getAsString();
               if (!var6.isBlank()) {
                  C.put(var6.toLowerCase(Locale.ROOT), var6);
               }
            }
         } catch (Exception var7) {
            Ametium.M.error("Could not load the friends list", var7);
         }
      }
   }

   private static void o() {
      try {
         JsonArray var2 = new JsonArray();
         C.values().forEach(var2::add);
         Files.createDirectories(b.getParent());
         Files.writeString(b, ConfigManager.D.toJson(var2));
      } catch (IOException var3) {
         Ametium.M.error("Could not save the friends list", var3);
      }
   }
}
