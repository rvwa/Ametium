package com.ametium;

public class SpeedMineTimer {
   private long S = System.currentTimeMillis();

   SpeedMineTimer() {
   }

   boolean q(long var1) {
      return System.currentTimeMillis() - this.S >= var1;
   }

   boolean l(long var1) {
      if (!this.q(var1)) {
         return false;
      } else {
         this.d();
         return true;
      }
   }

   void d() {
      this.S = System.currentTimeMillis();
   }

   void q() {
      this.S = 0L;
   }
}
