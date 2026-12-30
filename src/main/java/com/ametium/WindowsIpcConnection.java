package com.ametium;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;

public record WindowsIpcConnection() implements IpcConnection {
   private final RandomAccessFile hr;

   WindowsIpcConnection(RandomAccessFile var1) {
      this.hr = var1;
   }

   @Override
   public void D(ByteBuffer var1) throws IOException {
      byte[] var2 = new byte[var1.remaining()];
      var1.get(var2);
      this.hr.write(var2);
   }

   @Override
   public ByteBuffer y(int var1) throws IOException {
      byte[] var2 = new byte[var1];
      this.hr.readFully(var2);
      return ByteBuffer.wrap(var2);
   }

   @Override
   public void Q() {
      try {
         this.hr.close();
      } catch (IOException var2) {
      }
   }

   public RandomAccessFile Hr() {
      return this.hr;
   }
}
