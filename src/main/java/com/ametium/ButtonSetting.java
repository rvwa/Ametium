package com.ametium;

import com.google.gson.JsonElement;

public class ButtonSetting extends Setting {
   public ButtonSetting(String var1, Runnable var2) {
      super(var1, var2);
   }

   public void a() {
      ((Runnable)this.Q).run();
   }

   @Override
   public JsonElement r() {
      return null;
   }

   @Override
   public void b(JsonElement var1) {
   }
}
