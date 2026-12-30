package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public class FlightModule extends Module {
   final EnumSetting r = (EnumSetting)this.e(new EnumSetting("Mode", FlightMode.Vanilla));
   final NumberSetting l = (NumberSetting)this.e(NumberSetting.l("Speed", 1.0, 0.1, 100.0));

   public FlightModule() {
      super("Flight", Category.MOVEMENT, 70);
   }

   @Override
   public void e() {
      this.L().player.getAbilities().flying = true;
      if (this.r.n(FlightMode.Vanilla)) {
         this.L().player.getAbilities().setFlyingSpeed(this.l.q() / 10.0F);
      } else {
         this.L().player.getAbilities().setFlyingSpeed(0.05F);
         this.L().player.fallDistance = 0.0;
         this.L().player.setDeltaMovement(this.p().scale((Double)this.l.U()));
      }
   }

   @Override
   protected void o() {
      if (this.L().player != null) {
         this.L().player.getAbilities().flying = false;
         this.L().player.getAbilities().setFlyingSpeed(0.05F);
         if (this.r.n(FlightMode.Velocity)) {
            this.L().player.setDeltaMovement(Vec3.ZERO);
         }
      }
   }

   Vec3 p() {
      SpeedMineModule.y();
      double var4 = Math.toRadians(this.L().player.getYRot());
      Vec3 var6 = new Vec3(-Math.sin(var4), 0.0, Math.cos(var4));
      Vec3 var7 = new Vec3(var6.z, 0.0, -var6.x);
      Vec3 var8 = Vec3.ZERO;
      if (this.L().options.keyUp.isDown()) {
         var8 = var8.add(var6);
      }

      if (this.L().options.keyDown.isDown()) {
         var8 = var8.subtract(var6);
      }

      if (this.L().options.keyLeft.isDown()) {
         var8 = var8.add(var7);
      }

      if (this.L().options.keyRight.isDown()) {
         var8 = var8.subtract(var7);
      }

      if (this.L().options.keyJump.isDown()) {
         var8 = var8.add(0.0, 1.0, 0.0);
      }

      if (this.L().options.keyShift.isDown()) {
         var8 = var8.add(0.0, -1.0, 0.0);
      }

      return var8.normalize();
   }

   final Minecraft L() {
      return K;
   }
}
