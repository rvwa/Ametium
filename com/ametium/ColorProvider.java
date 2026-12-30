package com.ametium;

@FunctionalInterface
public interface ColorProvider {
   int B(double var1, double var3, double var5);

   static ColorProvider w(int var0) {
      return ColorProvider::lPJTSIXx;
   }

   private static int lPJTSIXx(int var0, double var1, double var3, double var5) {
      return var0;
   }
}
