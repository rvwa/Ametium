package com.ametium;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import net.minecraft.util.Mth;

public class NumberSetting extends Setting {
   private final double E;
   private final double c;
   private final boolean X;
   private static final String b = ".0";

   private NumberSetting(String var1, double var2, double var4, double var6, boolean var8) {
      super(var1, var2);
      this.E = var4;
      this.c = var6;
      this.X = var8;
   }

   public static NumberSetting X(String var0, int var1, int var2, int var3) {
      return new NumberSetting(var0, var1, var2, var3, false);
   }

   public static NumberSetting l(String var0, double var1, double var3, double var5) {
      return new NumberSetting(var0, var1, var3, var5, true);
   }

   public void G(Double var1) {
      double var2 = Mth.clamp(var1, this.E, this.c);
      super.w(this.X ? var2 : Math.round(var2));
   }

   public int c() {
      return (int)Math.round((Double)this.Q);
   }

   public float q() {
      return ((Double)this.Q).floatValue();
   }

   public double C() {
      return this.E;
   }

   public double l() {
      return this.c;
   }

   public boolean S() {
      return this.X;
   }

   public String a(double var1) {
      if (!this.X) {
         return String.valueOf(Math.round(var1));
      } else {
         String var6 = String.valueOf(var1);
         return var6.endsWith(b) ? var6.substring(0, var6.length() - 2) : var6;
      }
   }

   @Override
   public JsonElement r() {
      return new JsonPrimitive((Number)this.Q);
   }

   @Override
   public void b(JsonElement var1) {
      this.G(var1.getAsDouble());
   }

   @Override
   public void w(Object var1) {
      this.G((Double)var1);
   }
}
