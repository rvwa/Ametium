package com.ametium;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class ModuleConfigImporter {
   private static final String b = "unknown module ";

   public static Module k(String var0) {
      String var4 = var0.trim().replace("\n", "").replace("\r", "");
      JsonElement var5 = JsonParser.parseString(new String(Base64.getDecoder().decode(var4), StandardCharsets.UTF_8));
      byte var3 = 106;
      if (!var5.isJsonObject()) {
         throw new IllegalArgumentException("not an object");
      } else {
         JsonObject var6 = var5.getAsJsonObject();
         String var7 = var6.has("m") ? var6.get("m").getAsString() : (var6.has("module") ? var6.get("module").getAsString() : null);
         if (var7 == null) {
            throw new IllegalArgumentException("missing module");
         } else {
            Module var8 = null;

            for (Module var10 : ModuleManager.P()) {
               if (var10.u().equalsIgnoreCase(var7)) {
                  var8 = var10;
               }
            }

            if (var8 == null) {
               throw new IllegalArgumentException(b + var7);
            } else {
               JsonObject var11 = var6.has(
                        Q(-854404169, new int[]{821768377, -1479374375, -1796861486, 1242711049, -1615331693, -530711900, 84672182, -152118262})
                     )
                     && var6.get(Q(911004080, new int[]{174871891, -2111644232, 1374304366, -1901399462, -55994043, 994591249, -1813450762, 990928461}))
                        .isJsonObject()
                  ? var6.getAsJsonObject(Q(-1288963335, new int[]{-438920551, -640835529, 595060754, -919504377, 416849747, 1175911978, -13279422, -631833288}))
                  : var6;
               JsonObject var12 = new JsonObject();
               var12.add("settings", var11);
               ConfigManager.v(var8, var12, ConfigSection.MODULES);
               ConfigManager.v(var8, var12, ConfigSection.COLORS);
               ConfigManager.V();
               return var8;
            }
         }
      }
   }

   private static String Q(int var0, int[] var1) {
      char[] var5 = new char[var1.length];
      int var7 = var0;
      boolean var4 = false;

      for (int var6 = 0; var6 < var1.length; var6++) {
         int var8 = var1[var6];
         int var9 = var0 ^ var6 * -1640531527 ^ var7 * -2048144789;
         var5[var6] = (char)(var8 ^ var9);
         var7 = var8 ^ var6 + 668265263;
      }

      return new String(var5);
   }
}
