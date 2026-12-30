package com.ametium;

import com.google.gson.JsonObject;

public non-sealed record LoadConfigChange() implements ConfigChange {
   private final String f;
   private final JsonObject a;

   public LoadConfigChange(String var1, JsonObject var2) {
      this.f = var1;
      this.a = var2;
   }
}
