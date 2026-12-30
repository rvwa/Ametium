package com.ametium;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public interface IpcConnection {
   void D(ByteBuffer var1) throws IOException;

   ByteBuffer y(int var1) throws IOException;

   void Q();

   static IpcConnection P(int var0) {
      SpeedMineModule.y();
      String var4 = "discord-ipc-" + var0;
      if (System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win")) {
         try {
            return new WindowsIpcConnection(new RandomAccessFile("\\\\.\\pipe\\" + var4, "rw"));
         } catch (IOException var9) {
            return null;
         }
      } else {
         for (Path var6 : S()) {
            Path var7 = var6.resolve(var4);
            if (Files.exists(var7)) {
               try {
                  return new UnixIpcConnection(SocketChannel.open(UnixDomainSocketAddress.of(var7)));
               } catch (IOException var10) {
               }
            }
         }

         return null;
      }
   }

   private static List S() {
      ArrayList var3 = new ArrayList();
      SpeedMineModule.y();

      for (String var7 : new String[]{"XDG_RUNTIME_DIR", "TMPDIR", "TMP", "TEMP"}) {
         String var8 = System.getenv(var7);
         if (var8 != null && !var8.isBlank()) {
            var3.add(Path.of(var8));
         }
      }

      var3.add(Path.of("/tmp"));
      ArrayList var9 = new ArrayList();

      for (Path var11 : var3) {
         var9.add(var11);
         var9.add(var11.resolve("app/com.discordapp.Discord"));
         var9.add(var11.resolve("snap.discord"));
      }

      return var9;
   }
}
