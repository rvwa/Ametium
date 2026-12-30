package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class FreecamModule extends Module {
   static FreecamModule d;
   final NumberSetting X = (NumberSetting)this.e(NumberSetting.l("Speed", 1.0, 0.1, 20.0));
   final NumberSetting G = (NumberSetting)this.e(NumberSetting.l("Smoothing", 12.0, 1.0, 30.0));
   Vec3 x = Vec3.ZERO;
   Vec3 m = Vec3.ZERO;
   Vec3 y;
   float l;
   float O;
   long R;
   final ClientInput n = new ClientInput();

   public FreecamModule() {
      super("Freecam", Category.RENDER);
      this.x();
      d = this;
   }

   public static boolean Y() {
      return d != null && d.u() && K.player != null;
   }

   public static FreecamModule L() {
      return d;
   }

   public Vec3 F() {
      return this.x;
   }

   public float J() {
      return this.l;
   }

   public float r() {
      return this.O;
   }

   @Override
   protected void u() {
      if (this.f().player != null) {
         this.x = this.f().player.getEyePosition();
         this.y = this.f().player.position();
         this.l = this.f().player.getYRot();
         this.O = this.f().player.getXRot();
         this.m = Vec3.ZERO;
         this.R = 0L;
         this.f().player.input = this.n;
         if (this.f().gameMode != null) {
            this.f().gameMode.stopDestroyBlock();
         }
      }
   }

   @Override
   protected void o() {
      SpeedMineModule.y();
      this.y = null;
      if (this.f().player != null && this.f().player.input == this.n) {
         this.f().player.input = new KeyboardInput(this.f().options);
      }
   }

   @Override
   public void e() {
      if (this.f().player != null) {
         if (this.f().player.input != this.n) {
            this.f().player.input = this.n;
         }

         this.f().player.setDeltaMovement(Vec3.ZERO);
         if (this.y != null) {
            this.f().player.setPos(this.y);
         }
      }
   }

   public void s(double var1, double var3) {
      this.l += (float)var1 * 0.15F;
      this.O = Mth.clamp(this.O + (float)var3 * 0.15F, -90.0F, 90.0F);
   }

   public void C() {
      SpeedMineModule.y();
      long var4 = System.nanoTime();
      double var6 = this.R == 0L ? 0.0 : Math.min((var4 - this.R) / 1.0E9, 0.1);
      this.R = var4;
      Vec3 var8 = this.Z().scale((Double)this.X.U() * 10.0);
      double var9 = Math.min(1.0, (Double)this.G.U() * var6);
      this.m = this.m.add(var8.subtract(this.m).scale(var9));
      this.x = this.x.add(this.m.scale(var6));
      this.K();
   }

   public void K() {
      String var3 = SpeedMineModule.y();
      if (this.f().player != null && this.f().level != null) {
         Vec3 var4 = Vec3.directionFromRotation(this.O, this.l);
         Vec3 var5 = this.x.add(var4.scale(this.f().player.blockInteractionRange()));
         BlockHitResult var6 = this.f().level.clip(new ClipContext(this.x, var5, Block.OUTLINE, Fluid.NONE, this.f().player));
         if (var6.getType() == Type.BLOCK
            && new AABB(var6.getBlockPos()).distanceToSqr(this.f().player.getEyePosition()) >= Mth.square(this.f().player.blockInteractionRange() + 1.0)) {
            var6 = BlockHitResult.miss(var6.getLocation(), var6.getDirection(), var6.getBlockPos());
         }

         this.f().hitResult = var6;
      }
   }

   Vec3 Z() {
      if (this.f().gui.screen() != null) {
         return Vec3.ZERO;
      } else {
         double var4 = Math.toRadians(this.l);
         Vec3 var6 = new Vec3(-Math.sin(var4), 0.0, Math.cos(var4));
         Vec3 var7 = new Vec3(var6.z, 0.0, -var6.x);
         Vec3 var8 = Vec3.ZERO;
         if (this.f().options.keyUp.isDown()) {
            var8 = var8.add(var6);
         }

         if (this.f().options.keyDown.isDown()) {
            var8 = var8.subtract(var6);
         }

         if (this.f().options.keyLeft.isDown()) {
            var8 = var8.add(var7);
         }

         if (this.f().options.keyRight.isDown()) {
            var8 = var8.subtract(var7);
         }

         double var9 = 0.0;
         if (this.f().options.keyJump.isDown()) {
            var9++;
         }

         if (this.f().options.keyShift.isDown()) {
            var9--;
         }

         return var8.normalize().add(0.0, var9, 0.0);
      }
   }

   final Minecraft f() {
      return K;
   }
}
