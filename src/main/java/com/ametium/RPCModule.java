package com.ametium;

import com.google.gson.JsonObject;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

public class RPCModule extends Module {
   final StringSetting e = (StringSetting)this.e(new StringSetting("Line 1", "discord.gg/ametium", 128));
   final StringSetting E = (StringSetting)this.e(new StringSetting("Line 2", "ametiumclient.com", 128));
   final DiscordRpc Q = new DiscordRpc(1569188573188722688L);
   long B;
   String S;
   String h;
   int d;

   public RPCModule() {
      super("RPC", Category.CLIENT);
      ClientTickEvents.END_CLIENT_TICK.register(this::SzDzJkEk);
   }

   @Override
   protected void u() {
      this.B = System.currentTimeMillis() / 1000L;
      this.S = this.h = null;
      this.d = 0;
   }

   @Override
   protected void o() {
      this.Q.c();
   }

   void w() {
      SpeedMineModule.y();
      String var4 = ((String)this.e.U()).trim();
      String var5 = ((String)this.E.U()).trim();
      boolean var6 = !var4.equals(this.S) || !var5.equals(this.h);
      if (var6 || ++this.d >= 300) {
         this.d = 0;
         this.S = var4;
         this.h = var5;
         this.Q.L(this.L(var4, var5));
      }
   }

   JsonObject L(String var1, String var2) {
      SpeedMineModule.y();
      JsonObject var6 = new JsonObject();
      if (var1.length() >= 2) {
         var6.addProperty("details", var1);
      }

      if (var2.length() >= 2) {
         var6.addProperty("state", var2);
      }

      JsonObject var7 = new JsonObject();
      var7.addProperty("start", this.B);
      var6.add("timestamps", var7);
      JsonObject var8 = new JsonObject();
      var8.addProperty("large_image", "logo");
      var8.addProperty("large_text", "Ametium Client");
      var6.add("assets", var8);
      return var6;
   }

   private void SzDzJkEk(Minecraft var1) {
      if (this.u()) {
         this.w();
      }
   }
}
