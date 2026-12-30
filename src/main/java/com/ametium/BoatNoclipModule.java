package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.phys.Vec3;

public class BoatNoclipModule extends Module {
   final EnumSetting y = (EnumSetting)this.e(new EnumSetting("Page", BoatNoclipPage.General).c());
   final BooleanSetting E = (BooleanSetting)this.e(new BooleanSetting("Speed", true));
   final NumberSetting A = (NumberSetting)this.e(NumberSetting.l("Horizontal Speed", 10.0, 0.0, 50.0));
   final NumberSetting l = (NumberSetting)this.e(NumberSetting.l("Inside Blocks Speed", 5.0, 0.0, 50.0));
   final NumberSetting p = (NumberSetting)this.e(NumberSetting.l("Vertical Speed", 6.0, 0.0, 20.0));
   final KeybindSetting e;
   final KeybindSetting W;
   final BooleanSetting G;
   final NumberSetting b;
   Boat v;
   boolean D;
   int w;
   private static final String c = "Up";

   public BoatNoclipModule() {
      super("BoatNoclip", Category.MOVEMENT);
      this.e = (KeybindSetting)this.e(new KeybindSetting(c, 32));
      this.W = (KeybindSetting)this.e(new KeybindSetting("Down", 342));
      this.G = (BooleanSetting)this.e(new BooleanSetting("Anti Kick", true));
      this.b = (NumberSetting)this.e(NumberSetting.X("Anti Kick Interval", 40, 1, 79));
      this.E.m(c(this.y, BoatNoclipPage.General));
      this.A.m(this::Epwreloy);
      this.l.m(this::kUDWOSSe);
      this.p.m(c(this.y, BoatNoclipPage.General));
      this.e.m(c(this.y, BoatNoclipPage.Keys));
      this.W.m(c(this.y, BoatNoclipPage.Keys));
      this.G.m(c(this.y, BoatNoclipPage.AntiKick));
      this.b.m(this::nBXubNGd);
   }

   @Override
   protected void o() {
      this.r();
   }

   @Override
   public void e() {
      SpeedMineModule.y();
      Boat var4 = this.z().player.getVehicle() instanceof Boat var5 ? var5 : null;
      if (var4 != this.v) {
         this.r();
         this.v = var4;
      }

      if (this.v != null) {
         this.v.noPhysics = true;
         this.v.setNoGravity(true);
      }
   }

   public void Y(Entity var1) {
      if (this.v != null && var1 == this.v) {
         this.D = !this.z().level.noCollision(this.v, this.v.getBoundingBox().deflate(0.0625));
         Vec3 var5 = this.E.v() ? this.w() : this.v.getDeltaMovement();
         double var6 = this.f();
         if (this.G.v()) {
            var6 = this.Q(var6);
         }

         float var8 = this.z().player.getYRot();
         this.v.setYRot(var8);
         this.v.setYBodyRot(var8);
         this.v.yRotO = var8;
         this.v.setDeltaMovement(var5.x, var6, var5.z);
      }
   }

   Vec3 w() {
      SpeedMineModule.y();
      double var4 = 0.0;
      double var6 = 0.0;
      if (this.z().options.keyUp.isDown()) {
         var4++;
      }

      if (this.z().options.keyDown.isDown()) {
         var4--;
      }

      if (this.z().options.keyLeft.isDown()) {
         var6++;
      }

      if (this.z().options.keyRight.isDown()) {
         var6--;
      }

      if (var4 == 0.0 && var6 == 0.0) {
         return Vec3.ZERO;
      } else {
         double var8 = this.D ? (Double)this.l.U() : (Double)this.A.U();
         double var10 = var8 / 20.0 / Math.sqrt(var4 * var4 + var6 * var6);
         double var12 = Math.toRadians(this.z().player.getYRot());
         double var14 = Math.sin(var12);
         double var16 = Math.cos(var12);
         return new Vec3((var6 * var16 - var4 * var14) * var10, 0.0, (var4 * var16 + var6 * var14) * var10);
      }
   }

   double f() {
      if (this.z().gui.screen() != null) {
         return 0.0;
      } else {
         double var4 = 0.0;
         if (this.e.g()) {
            var4 += this.p.U() / 20.0;
         }

         if (this.W.g()) {
            var4 -= this.p.U() / 20.0;
         }

         return var4;
      }
   }

   double Q(double var1) {
      if (!(var1 <= -0.04) && !this.D) {
         if (++this.w < this.b.c()) {
            return var1;
         } else {
            this.w = 0;
            return -0.04;
         }
      } else {
         this.w = 0;
         return var1;
      }
   }

   void r() {
      if (this.v != null) {
         this.v.noPhysics = false;
         this.v.setNoGravity(false);
      }

      this.v = null;
      this.D = false;
      this.w = 0;
   }

   final Minecraft z() {
      return K;
   }

   private boolean nBXubNGd() {
      return this.y.n(BoatNoclipPage.AntiKick) && this.G.v();
   }

   private boolean kUDWOSSe() {
      return this.y.n(BoatNoclipPage.General) && this.E.v();
   }

   private boolean Epwreloy() {
      return this.y.n(BoatNoclipPage.General) && this.E.v();
   }
}
