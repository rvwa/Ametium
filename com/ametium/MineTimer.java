package com.ametium;

public class MineTimer {
   private long o = System.currentTimeMillis();

   MineTimer() {
   }

   boolean W(long var1) {
      return System.currentTimeMillis() - this.o >= var1;
   }

   void K() {
      this.o = System.currentTimeMillis();
   }
}
