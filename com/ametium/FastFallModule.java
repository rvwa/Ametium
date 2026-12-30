package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class FastFallModule extends Module {
   final NumberSetting f = (NumberSetting)this.e(NumberSetting.l("Speed", 1.0, 0.1, 5.0));
   final NumberSetting L = (NumberSetting)this.e(NumberSetting.l("Max Height", 3.0, 1.0, 10.0));
   boolean D;

   public FastFallModule() {
      super("FastFall", Category.MOVEMENT);
   }

   @Override
   protected void u() {
      this.D = false;
   }

   @Override
   public void e() {
      SpeedMineModule.y();
      boolean var4 = this.u().player.onGround();
      boolean var5 = this.D && !var4 && this.u().player.getDeltaMovement().y <= 0.0 && !this.u().options.keyJump.isDown();
      this.D = var4;
      if (var5 && p() && f((Double)this.L.U())) {
         Vec3 var6 = this.u().player.getDeltaMovement();
         this.u().player.setDeltaMovement(var6.x, -(Double)this.f.U(), var6.z);
      }
   }

   static boolean p() {
      return !MovementUtil.K() && !C().player.getAbilities().flying && !C().player.isFallFlying() && !C().player.onClimbable() && !C().player.isPassenger();
   }

   static boolean f(double var0) {
      AABB var5 = C().player.getBoundingBox();
      SpeedMineModule.y();

      for (double var6 = 0.25; var6 <= var0; var6 += 0.25) {
         if (!C().level.noCollision(C().player, var5.move(0.0, -var6, 0.0))) {
            return true;
         }
      }

      return false;
   }

   final Minecraft u() {
      return K;
   }

   static final Minecraft C() {
      return K;
   }
}
