package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;

public class AutoLoginModule extends Module {
   final EnumSetting q = (EnumSetting)this.e(new EnumSetting("Page", AutoLoginPage.General).c());
   final NumberSetting L;
   final NumberSetting F;
   final StringSetting[] G;
   final StringSetting[] u;
   boolean o;
   boolean D;
   int s;
   String Q;

   public AutoLoginModule() {
      super("AutoLogin", Category.PLAYER);
      SpeedMineModule.y();
      this.L = (NumberSetting)this.e(NumberSetting.X("Message Delay", 20, 0, 200));
      this.F = (NumberSetting)this.e(NumberSetting.X("Max Servers", 2, 1, 10));
      this.G = new StringSetting[10];
      this.u = new StringSetting[10];
      this.Q = "";
      this.L.m(c(this.q, AutoLoginPage.General));
      this.F.m(c(this.q, AutoLoginPage.General));

      for (int var4 = 0; var4 < 10; var4++) {
         this.G[var4] = (StringSetting)this.e(new StringSetting("Server " + (var4 + 1) + " IP", "", 256));
         this.u[var4] = (StringSetting)this.e(new StringSetting("Server " + (var4 + 1) + " Command", "/login ", 256));
         this.G[var4].m(this::ghukdMAs);
         this.u[var4].m(this::oyCFMtlB);
      }
   }

   @Override
   protected void u() {
      this.o = false;
      this.D = false;
      this.s = 0;
   }

   @Override
   public void e() {
      if (this.g().player == null || this.g().getConnection() == null) {
         this.o = false;
         this.D = false;
      } else if (!this.g().hasSingleplayerServer()) {
         if (!this.o) {
            this.o = true;
            this.g();
         }

         if (this.D) {
            if (this.s > 0) {
               this.s--;
            } else {
               String var4 = this.Q;
               if (var4.startsWith("/")) {
                  this.g().player.connection.sendCommand(var4.substring(1));
               } else {
                  this.g().player.connection.sendChat(var4);
               }

               this.D = false;
            }
         }
      }
   }

   void g() {
      SpeedMineModule.y();
      ServerData var4 = this.g().getCurrentServer();
      if (var4 != null) {
         String var5 = var4.ip.toLowerCase();
         String var6 = var5.contains(":") ? var5.substring(0, var5.indexOf((int)1271016406414000186L)) : var5;

         for (int var7 = 0; var7 < this.F.c(); var7++) {
            String var8 = ((String)this.G[var7].U()).trim().toLowerCase();
            if (!var8.isEmpty() && (var6.equals(var8) || var5.equals(var8))) {
               this.Q = (String)this.u[var7].U();
               this.D = true;
               this.s = this.L.c();
               break;
            }
         }
      }
   }

   final Minecraft g() {
      return K;
   }

   private boolean oyCFMtlB(int var1) {
      return this.q.n(AutoLoginPage.Servers) && this.F.c() > var1;
   }

   private boolean ghukdMAs(int var1) {
      return this.q.n(AutoLoginPage.Servers) && this.F.c() > var1;
   }
}
