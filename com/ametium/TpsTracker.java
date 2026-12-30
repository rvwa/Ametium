package com.ametium;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class TpsTracker {
   private static final float[] h;
   private static int F;
   private static int d;
   private static long B;
   private static final long a = ZkmKeys.a(5979472300016136854L, 6616093440421974674L, MethodHandles.lookup().lookupClass()).a(10062135898774L);

   public static void H() {
      String[] var2 = HudElement.Y();
      long var3 = System.nanoTime();
      if (B != 0L) {
         double var5 = (var3 - B) / 1.0E9;
         if (var5 > 10.0) {
            F = 0;
            d = 0;
         } else if (var5 > 0.0) {
            h[d] = (float)Math.clamp(20.0 / var5, 0.0, 20.0);
            d = (d + 1) % h.length;
            F = Math.min(F + 1, h.length);
         }
      }

      B = var3;
   }

   public static float C() {
      String[] var2 = HudElement.Y();
      if (F == 0) {
         return 20.0F;
      } else {
         float var3 = 0.0F;

         for (int var4 = 0; var4 < F; var4++) {
            var3 += h[var4];
         }

         return var3 / F;
      }
   }

   static {
      long var7 = a ^ 71646052220062L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var7 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 880119423693509615L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var9 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      long var0 = var9;
      h = new float[(int)var0];
   }
}
