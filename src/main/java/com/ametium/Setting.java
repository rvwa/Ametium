package com.ametium;

import com.google.gson.JsonElement;
import java.util.function.BooleanSupplier;

public abstract class Setting {
   private final String v;
   protected Object Q;
   private BooleanSupplier A = Setting::BiNKQrJG;
   private static Module[] H;

   protected Setting(String var1, Object var2) {
      this.v = var1;
      this.Q = var2;
   }

   public String f() {
      return this.v;
   }

   public Object U() {
      return this.Q;
   }

   public void w(Object var1) {
      this.Q = var1;
   }

   public Setting m(BooleanSupplier var1) {
      this.A = var1;
      return this;
   }

   public boolean z() {
      return this.A.getAsBoolean();
   }

   public abstract JsonElement r();

   public abstract void b(JsonElement var1);

   private static boolean BiNKQrJG() {
      return true;
   }

   public static Module[] y() {
      return H;
   }

   static {
      H = new Module[5];
   }
}
