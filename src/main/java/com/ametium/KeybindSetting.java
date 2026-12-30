package com.ametium;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class KeybindSetting extends Setting {
   public KeybindSetting(int var1) {
      this("Bind", var1);
   }

   public KeybindSetting(String var1, int var2) {
      super(var1, var2);
   }

   public boolean g() {
      return KeyNames.m((Integer)this.Q);
   }

   @Override
   public JsonElement r() {
      return new JsonPrimitive((Number)this.Q);
   }

   @Override
   public void b(JsonElement var1) {
      this.w(var1.getAsInt());
   }
}
