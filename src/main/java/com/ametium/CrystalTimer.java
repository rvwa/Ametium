package com.ametium;

public class CrystalTimer {
   private volatile long b = System.currentTimeMillis();

   CrystalTimer() {
   }

   boolean u(long var1) {
      return System.currentTimeMillis() - this.b >= var1;
   }

   boolean G(long var1) {
      if (!this.u(var1)) {
         return false;
      } else {
         this.E();
         return true;
      }
   }

   void E() {
      this.b = System.currentTimeMillis();
   }

   void a() {
      this.b = 0L;
   }
}
