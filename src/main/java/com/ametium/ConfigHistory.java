package com.ametium;

import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;

public class ConfigHistory {
   private static final Deque M = new ArrayDeque();

   public static List t() {
      Path var3 = ConfigManager.K;
      boolean var2 = false;
      if (!Files.isDirectory(var3)) {
         return List.of();
      } else {
         try {
            List var5;
            try (Stream var4 = Files.list(var3)) {
               var5 = var4.filter(ConfigHistory::MgeMJZoW)
                  .map(ConfigHistory::TssleVyr)
                  .map(ConfigHistory::QgsiOkQz)
                  .sorted(String.CASE_INSENSITIVE_ORDER)
                  .toList();
            }

            return var5;
         } catch (IOException var9) {
            return List.of();
         }
      }
   }

   public static String k(String var0) {
      Iterator var4 = t().iterator();
      byte var3 = 106;

      while (var4.hasNext()) {
         String var5 = (String)var4.next();
         if (var5.equalsIgnoreCase(var0)) {
            return var5;
         }
      }

      return null;
   }

   public static boolean e(String var0) {
      return "default".equalsIgnoreCase(var0);
   }

   public static void w(String var0) throws IOException {
      if (e(var0)) {
         ConfigManager.V();
      } else {
         String var4 = k(var0);
         String var5 = var4 != null ? Q(var4) : null;
         if (var4 != null && !var4.equals(var0)) {
            Files.deleteIfExists(N(var4));
         }

         S(var0, ConfigManager.D.toJson(ConfigManager.p(ConfigSection.ALL)));
         m(new SaveConfigChange(var0, var4, var5));
      }
   }

   public static boolean z(String var0) throws IOException {
      String var4 = k(var0);
      boolean var3 = false;
      if (var4 == null) {
         return false;
      } else {
         JsonObject var5 = (JsonObject)ConfigManager.D.fromJson(Q(var4), JsonObject.class);
         JsonObject var6 = ConfigManager.p(ConfigSection.ALL);
         ConfigManager.p(var5, ConfigSection.ALL);
         ConfigManager.V();
         m(new LoadConfigChange(var4, var6));
         return true;
      }
   }

   public static boolean x(String var0) throws IOException {
      String var4 = k(var0);
      byte var3 = 106;
      if (var4 != null && !e(var4)) {
         String var5 = Q(var4);
         Files.deleteIfExists(N(var4));
         m(new DeleteConfigChange(var4, var5));
         return true;
      } else {
         return false;
      }
   }

   public static boolean q(String var0, String var1) throws IOException {
      String var5 = k(var0);
      byte var4 = 106;
      if (var5 != null && !var5.equals(var1) && !e(var5) && !e(var1)) {
         String var6 = k(var1);
         String var7 = var6 != null && !var6.equalsIgnoreCase(var5) ? Q(var6) : null;
         String var8 = Q(var5);
         if (var6 != null) {
            Files.deleteIfExists(N(var6));
         }

         Files.deleteIfExists(N(var5));
         S(var1, var8);
         m(new RenameConfigChange(var5, var1, var7 != null ? var6 : null, var7));
         return true;
      } else {
         return false;
      }
   }

   public static String p() throws IOException {
      Object var3 = (ConfigChange)M.pollFirst();
      byte var2 = 106;
      if (var3 == null) {
         return null;
      } else {
         switch (var3) {
            case LoadConfigChange var6:
               ConfigManager.p(var6.a(), ConfigSection.ALL);
               ConfigManager.V();
               return "Restored config before loading " + var6.f() + ".";
            case SaveConfigChange var7:
               Files.deleteIfExists(N(var7.y()));
               if (var7.C() != null) {
                  S(var7.d(), var7.C());
               }

               return "Restored state before saving " + var7.y() + ".";
            case DeleteConfigChange var8:
               S(var8.M(), var8.l());
               return "Restored deleted config " + var8.M() + ".";
            case RenameConfigChange var9:
               String var10 = Q(var9.V());
               Files.deleteIfExists(N(var9.V()));
               S(var9.E(), var10);
               if (var9.p() != null) {
                  S(var9.O(), var9.p());
               }

               return "Restored name " + var9.E() + " for " + var9.V() + ".";
            default:
               throw new MatchException(null, null);
         }
      }
   }

   private static void m(ConfigChange var0) {
      M.addFirst(var0);
      byte var3 = 106;

      while (M.size() > 20) {
         M.pollLast();
      }
   }

   public static Path N(String var0) {
      return ConfigManager.K.resolve(var0 + ".json");
   }

   private static String Q(String var0) throws IOException {
      return Files.readString(N(var0));
   }

   private static void S(String var0, String var1) throws IOException {
      Files.createDirectories(ConfigManager.K);
      Files.writeString(N(var0), var1);
   }

   private static String QgsiOkQz(String var0) {
      return var0.substring(0, var0.length() - ".json".length());
   }

   private static String TssleVyr(Path var0) {
      return var0.getFileName().toString();
   }

   private static boolean MgeMJZoW(Path var0) {
      return Files.isRegularFile(var0) && var0.getFileName().toString().endsWith(".json");
   }
}
