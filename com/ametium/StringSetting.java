package com.ametium;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class StringSetting extends Setting {
   private final int I;

   public StringSetting(String var1, String var2, int var3) {
      super(var1, var2);
      this.I = var3;
   }

   public int C() {
      return this.I;
   }

   @Override
   public JsonElement r() {
      return new JsonPrimitive((String)this.Q);
   }

   @Override
   public void b(JsonElement var1) {
      this.w(var1.getAsString());
   }
}
