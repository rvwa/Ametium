package com.ametium;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

public record UnixIpcConnection() implements IpcConnection {
   private final SocketChannel k;

   UnixIpcConnection(SocketChannel var1) {
      this.k = var1;
   }

   @Override
   public void D(ByteBuffer var1) throws IOException {
      while (var1.hasRemaining()) {
         this.k.write(var1);
      }
   }

   @Override
   public ByteBuffer y(int var1) throws IOException {
      ByteBuffer var4 = ByteBuffer.allocate(var1);

      while (var4.hasRemaining()) {
         if (this.k.read(var4) < 0) {
            throw new IOException("Closed");
         }
      }

      return var4.flip();
   }

   @Override
   public void Q() {
      try {
         this.k.close();
      } catch (IOException var2) {
      }
   }
}
