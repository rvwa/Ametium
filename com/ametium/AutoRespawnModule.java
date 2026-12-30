package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;

public class AutoRespawnModule extends Module {
   long B = -1L;

   public AutoRespawnModule() {
      super("AutoRespawn", Category.PLAYER);
   }

   @Override
   protected void u() {
      this.B = -1L;
   }

   @Override
   public void h() {
      this.B = -1L;
   }

   @Override
   public void e() {
      if (!(this.w().gui.screen() instanceof DeathScreen)) {
         this.B = -1L;
      } else {
         long var4 = System.currentTimeMillis();
         if (this.B < 0L) {
            this.B = var4;
         }

         if (var4 - this.B >= 100L) {
            this.w().player.respawn();
            this.B = -1L;
         }
      }
   }

   final Minecraft w() {
      return K;
   }
}
