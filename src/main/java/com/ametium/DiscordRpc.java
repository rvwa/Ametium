package com.ametium;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class DiscordRpc {
   static final long v;
   final String A;
   final ExecutorService V = Executors.newSingleThreadExecutor(DiscordRpc::ubsjybon);
   volatile IpcConnection d;
   long m;
   private static final long a = ZkmKeys.a(-5848224381103031392L, 7216092807859129227L, MethodHandles.lookup().lookupClass()).a(22288800791078L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map e = new HashMap(13);

   public DiscordRpc(long var1) {
      this.A = Long.toString(var1);
   }

   public void L(JsonObject var1) {
      this.V.execute(this::wnskxhSW);
   }

   public void c() {
      this.V.execute(DiscordRpc::OWSJGCNG);
   }

   void q(JsonObject var1) {
      if (this.d != null || this.w()) {
         JsonObject var5 = new JsonObject();
         var5.addProperty("pid", ProcessHandle.current().pid());
         if (var1 != null) {
            var5.add("activity", var1);
         }

         JsonObject var6 = new JsonObject();
         var6.addProperty("cmd", "SET_ACTIVITY");
         var6.add("args", var5);
         var6.addProperty("nonce", UUID.randomUUID().toString());

         try {
            this.U(1, var6);
         } catch (IOException var8) {
            this.C();
         }
      }
   }

   boolean w() {
      String var3 = SpeedMineModule.y();
      long var4 = System.currentTimeMillis();
      if (var4 - this.m < 10000L) {
         return false;
      } else {
         this.m = var4;

         for (int var6 = 0; var6 < 10; var6++) {
            IpcConnection var7 = IpcConnection.P(var6);
            if (var7 != null) {
               this.d = var7;

               try {
                  JsonObject var8 = new JsonObject();
                  var8.addProperty("v", 1);
                  var8.addProperty("client_id", this.A);
                  this.U(0, var8);
                  if (b(var7) == 1) {
                     this.Z(var7);
                     return true;
                  }
               } catch (IOException var9) {
               }

               this.C();
            }
         }

         return false;
      }
   }

   void Z(IpcConnection var1) {
      Thread var4 = new Thread(DiscordRpc::aaFzRmeS, "Ametium Discord IPC Reader");
      var4.setDaemon(true);
      var4.start();
   }

   void C() {
      SpeedMineModule.y();
      IpcConnection var4 = this.d;
      this.d = null;
      if (var4 != null) {
         var4.Q();
      }
   }

   void U(int var1, JsonObject var2) throws IOException {
      IpcConnection var5 = this.d;
      if (var5 == null) {
         throw new IOException("Not connected");
      } else {
         byte[] var6 = var2.toString().getBytes(StandardCharsets.UTF_8);
         ByteBuffer var7 = ByteBuffer.allocate(8 + var6.length).order(ByteOrder.LITTLE_ENDIAN);
         var7.putInt(var1).putInt(var6.length).put(var6).flip();
         var5.D(var7);
      }
   }

   static int b(IpcConnection var0) throws IOException {
      ByteBuffer var4 = var0.y(8).order(ByteOrder.LITTLE_ENDIAN);
      SpeedMineModule.y();
      int var5 = var4.getInt();
      int var6 = var4.getInt();
      if (var6 >= 0 && var6 <= 65536) {
         String var7 = StandardCharsets.UTF_8.decode(var0.y(var6)).toString();
         if (var5 == 2) {
            Ametium.M.info("Discord closed the RPC connection: {}", var7);
         } else if (!var7.isEmpty()) {
            JsonParser.parseString(var7);
         }

         return var5;
      } else {
         throw new IOException("Bad frame");
      }
   }

   private void wnskxhSW(JsonObject var1) {
      this.q(var1);
   }

   private static Thread ubsjybon(Runnable var0) {
      Thread var3 = new Thread(var0, "Ametium Discord IPC");
      var3.setDaemon(true);
      return var3;
   }

   static {
      long var7 = a ^ 51668622074436L;
      Cipher var9;
      Cipher var10000 = var9 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var10 = 1; var10 < 8; var10++) {
         var10003[var10] = (byte)(var7 << var10 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var15 = new long[39];
      int var12 = 0;
      String var13 = "+\u0093\u001fÊò&\u0082\r7ë\u0097º7©i2y±\u0019ý\u0011ó\u0084\u0085Óé¥\u0089W\u0019z\u0000Û\\\u0013Âjy\u0002Ï1l\tT\u008f\u00ad\f·;\u0016Á#zÆq÷\u0006.^¤\u009d1rcÐ+¼æ(3H`tç%cö\u0090¤t\u0089A%ª\u0084J\n|dó\u0096\u0097hÓ0\u0006t\u0080´\u0080ágÄ>\u0088¢7ð¬\u0092L\u009cÇ\u008aºd=É\u0083X~\u007f S]£ÔCìØ°\u0000à¡+lñ:\u0086\r|\u0084ÞkXIX+ÙÇ0Þ´Ú(Æ]¬_µuè÷m\u0000×´\u0093ø##õ\u0091¢\u008d¿qI\u007f0¦¢±!\r¦æ7ÅEÁ\u0082åÝ\u0085ÿ!¥\u0018ªÃfø4P*K\u0080¤nõ\u008eB{\u009cfÐ;_¨«ó þ\"\u0096ÀÉ\f\u0091\u0013 A ç*º&aÚ}Ûõ:DÃq&l\u000e6T¾·~\feu\u00122Ôn\u008e\t\u008a\u0094\u0097;\"#\u0016`\u0000\u0093\u000fXT\u008b}Ic\u0091È\u0089¢¨H²`\u009bÍÙ\u0003\u009fæ3";
      int var14 = "+\u0093\u001fÊò&\u0082\r7ë\u0097º7©i2y±\u0019ý\u0011ó\u0084\u0085Óé¥\u0089W\u0019z\u0000Û\\\u0013Âjy\u0002Ï1l\tT\u008f\u00ad\f·;\u0016Á#zÆq÷\u0006.^¤\u009d1rcÐ+¼æ(3H`tç%cö\u0090¤t\u0089A%ª\u0084J\n|dó\u0096\u0097hÓ0\u0006t\u0080´\u0080ágÄ>\u0088¢7ð¬\u0092L\u009cÇ\u008aºd=É\u0083X~\u007f S]£ÔCìØ°\u0000à¡+lñ:\u0086\r|\u0084ÞkXIX+ÙÇ0Þ´Ú(Æ]¬_µuè÷m\u0000×´\u0093ø##õ\u0091¢\u008d¿qI\u007f0¦¢±!\r¦æ7ÅEÁ\u0082åÝ\u0085ÿ!¥\u0018ªÃfø4P*K\u0080¤nõ\u008eB{\u009cfÐ;_¨«ó þ\"\u0096ÀÉ\f\u0091\u0013 A ç*º&aÚ}Ûõ:DÃq&l\u000e6T¾·~\feu\u00122Ôn\u008e\t\u008a\u0094\u0097;\"#\u0016`\u0000\u0093\u000fXT\u008b}Ic\u0091È\u0089¢¨H²`\u009bÍÙ\u0003\u009fæ3"
         .length();
      byte var11 = 0;

      label33:
      while (true) {
         int var10001 = var11;
         var11 += 8;
         byte[] var16 = var13.substring(var10001, var11).getBytes("ISO-8859-1");
         long[] var21 = var15;
         var10001 = var12++;
         long var26 = (var16[0] & 255L) << 56
            | (var16[1] & 255L) << 48
            | (var16[2] & 255L) << 40
            | (var16[3] & 255L) << 32
            | (var16[4] & 255L) << 24
            | (var16[5] & 255L) << 16
            | (var16[6] & 255L) << 8
            | var16[7] & 255L;
         byte var30 = -1;

         while (true) {
            long var17 = var26;
            byte[] var19 = var9.doFinal(
               new byte[]{
                  (byte)(var17 >>> 56),
                  (byte)(var17 >>> 48),
                  (byte)(var17 >>> 40),
                  (byte)(var17 >>> 32),
                  (byte)(var17 >>> 24),
                  (byte)(var17 >>> 16),
                  (byte)(var17 >>> 8),
                  (byte)var17
               }
            );
            long var33 = (var19[0] & 255L) << 56
               | (var19[1] & 255L) << 48
               | (var19[2] & 255L) << 40
               | (var19[3] & 255L) << 32
               | (var19[4] & 255L) << 24
               | (var19[5] & 255L) << 16
               | (var19[6] & 255L) << 8
               | var19[7] & 255L;
            switch (var30) {
               case 0:
                  var21[var10001] = var33;
                  if (var11 >= var14) {
                     b = var15;
                     c = new Integer[39];
                     Cipher var2;
                     var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var3 = 1; var3 < 8; var3++) {
                        var10003[var3] = (byte)(var7 << var3 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var4 = -1870818183980261241L;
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
                     long var29 = (var6[0] & 255L) << 56
                        | (var6[1] & 255L) << 48
                        | (var6[2] & 255L) << 40
                        | (var6[3] & 255L) << 32
                        | (var6[4] & 255L) << 24
                        | (var6[5] & 255L) << 16
                        | (var6[6] & 255L) << 8
                        | var6[7] & 255L;
                     byte var25 = -1;
                     long var0 = var29;
                     v = var0;
                     return;
                  }
                  break;
               default:
                  var21[var10001] = var33;
                  if (var11 < var14) {
                     continue label33;
                  }

                  var13 = "ÍúªÙÀyM\u009b*Bõ\u001e,~öË";
                  var14 = "ÍúªÙÀyM\u009b*Bõ\u001e,~öË".length();
                  var11 = 0;
            }

            byte var24 = var11;
            var11 += 8;
            var16 = var13.substring(var24, var11).getBytes("ISO-8859-1");
            var21 = var15;
            var10001 = var12++;
            var26 = (var16[0] & 255L) << 56
               | (var16[1] & 255L) << 48
               | (var16[2] & 255L) << 40
               | (var16[3] & 255L) << 32
               | (var16[4] & 255L) << 24
               | (var16[5] & 255L) << 16
               | (var16[6] & 255L) << 8
               | var16[7] & 255L;
            var30 = 0;
         }
      }
   }

   static void aaFzRmeS(DiscordRpc var0, IpcConnection var1) {
      try {
         while (var0.d == var1 && b(var1) != 2) {
         }
      } catch (IOException var6) {
      }

      var0.V.execute(DiscordRpc::TRDxgEii);
   }

   static void OWSJGCNG(DiscordRpc var0) {
      if (var0.d != null) {
         var0.q(null);
         var0.C();
      }
   }

   static void TRDxgEii(DiscordRpc var0, IpcConnection var1) {
      if (var0.d == var1) {
         var0.C();
      }
   }
}
