package com.ametium;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class EnumSetting extends Setting {
   private final Enum[] M;
   private boolean k;

   public EnumSetting(String var1, Enum var2) {
      super(var1, var2);
      this.M = (Enum[])var2.getDeclaringClass().getEnumConstants();
   }

   public EnumSetting c() {
      this.k = true;
      return this;
   }

   public boolean G() {
      return this.k;
   }

   public Enum[] J() {
      return this.M;
   }

   public boolean n(Enum var1) {
      return this.Q == var1;
   }

   public void U() {
      this.w(this.M[(((Enum)this.Q).ordinal() + 1) % this.M.length]);
   }

   @Override
   public JsonElement r() {
      return new JsonPrimitive(((Enum)this.Q).name());
   }

   @Override
   public void b(JsonElement var1) {
      Setting.y();

      for (Enum var8 : this.M) {
         if (var8.name().equalsIgnoreCase(var1.getAsString())) {
            this.w(var8);
         }
      }
   }
}
