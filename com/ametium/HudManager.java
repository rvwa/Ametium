package com.ametium;

import java.lang.invoke.MethodHandles;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class HudManager {
   private static final List p;
   private static final long a = ZkmKeys.a(-8770633621774520062L, 1522268562693816914L, MethodHandles.lookup().lookupClass()).a(58399344152757L);

   public static List x() {
      return p;
   }

   public static void A(GuiGraphicsExtractor var0) {
      HudElement.Y();
      Minecraft var4 = Minecraft.getInstance();
      if (ModuleManager.z(HUDModule.class)) {
         if (!(var4.gui.screen() instanceof ClickGuiScreen) && !(var4.gui.screen() instanceof HudEditorScreen)) {
            for (HudElement var6 : p) {
               if (var6.r()) {
                  var6.n(var0, false);
               }
            }
         }
      }
   }

   static {
      long var11 = a ^ 125513750255451L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[14];
      int var4 = 0;
      String var5 = "it`¤CH\u0001Ñ×\u0004\u0014~$V\u008e\bãÝ\fÜ\b\u0087LrWÄÐ.x\u001cw\u008b»~SHpô\u00870.B\u0016ë\u0093×¬?$\b½\u009die¬z®ô\u0002í¶õ\u0098Opö\u007f\u008dçLþóbÔO¶°8\u0006ÔX¨ÑïÖQ\u0014ºK©\u008f ¹©ß\u008e";
      int var6 = "it`¤CH\u0001Ñ×\u0004\u0014~$V\u008e\bãÝ\fÜ\b\u0087LrWÄÐ.x\u001cw\u008b»~SHpô\u00870.B\u0016ë\u0093×¬?$\b½\u009die¬z®ô\u0002í¶õ\u0098Opö\u007f\u008dçLþóbÔO¶°8\u0006ÔX¨ÑïÖQ\u0014ºK©\u008f ¹©ß\u008e"
         .length();
      byte var3 = 0;

      label24:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var14 = var0;
         var10001 = var4++;
         long var18 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var20 = -1;

         while (true) {
            long var8 = var18;
            byte[] var10 = var1.doFinal(
               new byte[]{
                  (byte)(var8 >>> 56),
                  (byte)(var8 >>> 48),
                  (byte)(var8 >>> 40),
                  (byte)(var8 >>> 32),
                  (byte)(var8 >>> 24),
                  (byte)(var8 >>> 16),
                  (byte)(var8 >>> 8),
                  (byte)var8
               }
            );
            long var22 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var20) {
               case 0:
                  var14[var10001] = var22;
                  if (var3 >= var6) {
                     HudElement[] var15 = new HudElement[(int)var0[11]];
                     var15[0] = new WatermarkHud();
                     var15[1] = new WelcomerHud();
                     var15[2] = new CustomTextHud();
                     var15[3] = new ModulesHud();
                     var15[4] = new EffectsHud();
                     var15[5] = new FPSHud();
                     var15[(int)var0[9]] = new PingHud();
                     var15[(int)var0[13]] = new TPSHud();
                     var15[(int)var0[6]] = new SpeedHud();
                     var15[(int)var0[4]] = new TimeHud();
                     var15[(int)var0[2]] = new ServerHud();
                     var15[(int)var0[8]] = new BiomeHud();
                     var15[(int)var0[7]] = new MemoryHud();
                     var15[(int)var0[5]] = new DurabilityHud();
                     var15[(int)var0[3]] = new CoordsHud();
                     var15[(int)var0[12]] = new DirectionHud();
                     var15[(int)var0[1]] = new HealthHud();
                     var15[(int)var0[0]] = new ArmorHud();
                     var15[(int)var0[10]] = new InventoryHud();
                     p = List.of(var15);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var22;
                  if (var3 < var6) {
                     continue label24;
                  }

                  var5 = "{µf[\u0013\u008dÎ»3¡)wãYãÂ";
                  var6 = "{µf[\u0013\u008dÎ»3¡)wãYãÂ".length();
                  var3 = 0;
            }

            byte var17 = var3;
            var3 += 8;
            var7 = var5.substring(var17, var3).getBytes("ISO-8859-1");
            var14 = var0;
            var10001 = var4++;
            var18 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var20 = 0;
         }
      }
   }
}
