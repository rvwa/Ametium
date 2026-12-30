package com.ametium;

import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class AimAssistModule extends Module {
   final EnumSetting v = (EnumSetting)this.e(new EnumSetting("Page", AimAssistPage.General).c());
   final NumberSetting c = (NumberSetting)this.e(NumberSetting.l("Range", 4.5, 1.0, 8.0));
   final NumberSetting F = (NumberSetting)this.e(NumberSetting.X("FOV", 60, 5, 180));
   final NumberSetting X = (NumberSetting)this.e(NumberSetting.X("Speed", 40, 1, 100));
   final NumberSetting d = (NumberSetting)this.e(NumberSetting.X("Smoothness", 50, 0, 100));
   final BooleanSetting S = (BooleanSetting)this.e(new BooleanSetting("Only Moving", false));
   final BooleanSetting R = (BooleanSetting)this.e(new BooleanSetting("Predict", true));
   final BooleanSetting t = (BooleanSetting)this.e(new BooleanSetting("Wall Check", true));
   final RegistryListSetting A = (RegistryListSetting)this.e(RegistryListSetting.D("Targets", new EntityType[]{EntityTypes.PLAYER}));
   final BooleanSetting Q = (BooleanSetting)this.e(new BooleanSetting("Ignore Bots", true));
   final BooleanSetting p = (BooleanSetting)this.e(new BooleanSetting("Ignore Invisibles", true));
   final BooleanSetting b = (BooleanSetting)this.e(new BooleanSetting("Ignore Friends", true));
   final Random l = new Random();
   Entity N;
   int a = -1;
   Vec3 U;
   Vec3 w = Vec3.ZERO;
   float s;
   float Z;
   float h;
   float k;
   float Y;
   boolean o;
   float m;
   float B;
   float J;
   float f;
   long q;
   float L;
   float j;
   float z;
   float D;

   public AimAssistModule() {
      super("AimAssist", Category.COMBAT);
      this.c.m(c(this.v, AimAssistPage.General));
      this.F.m(c(this.v, AimAssistPage.General));
      this.X.m(c(this.v, AimAssistPage.General));
      this.d.m(c(this.v, AimAssistPage.General));
      this.S.m(c(this.v, AimAssistPage.General));
      this.R.m(c(this.v, AimAssistPage.General));
      this.t.m(c(this.v, AimAssistPage.General));
      this.A.m(c(this.v, AimAssistPage.Targets));
      this.Q.m(c(this.v, AimAssistPage.Targets));
      this.p.m(c(this.v, AimAssistPage.Targets));
      this.b.m(c(this.v, AimAssistPage.Targets));
   }

   @Override
   protected void u() {
      this.X();
      this.j = this.l.nextFloat() * 100.0F;
      this.z = this.l.nextFloat() * 100.0F;
      this.D = this.l.nextFloat() * 100.0F;
   }

   @Override
   protected void o() {
      this.X();
   }

   void X() {
      this.N = null;
      this.a = -1;
      this.U = null;
      this.w = Vec3.ZERO;
      this.s = this.Z = 0.0F;
      this.h = 0.0F;
      this.k = this.Y = 0.0F;
      this.o = false;
      this.J = this.f = 0.0F;
      this.q = 0L;
   }

   @Override
   public void e() {
      if (this.y().player != null && this.y().level != null) {
         if (this.N == null || !this.u(this.N) || this.w(this.N.getBoundingBox()) > (Double)this.F.U()) {
            this.N = this.p();
         }

         if (this.N != null) {
            this.e(this.N);
         }
      }
   }

   @Override
   public void y(LevelRenderContext var1) {
      SpeedMineModule.y();
      long var5 = System.nanoTime();
      float var7 = this.q == 0L ? 0.0F : (float)(var5 - this.q) / 1.0E9F;
      this.q = var5;
      if (this.y().player != null && this.y().level != null) {
         var7 = Math.min(var7, 0.05F);
         if (this.o && var7 > 0.0F) {
            float var8 = Mth.wrapDegrees(this.y().player.getYRot() - this.m);
            float var9 = this.y().player.getXRot() - this.B;
            float var10 = 1.0F - (float)Math.exp(-var7 * 15.0F);
            this.J = this.J + (var8 / var7 - this.J) * var10;
            this.f = this.f + (var9 / var7 - this.f) * var10;
         }

         if (!(var7 <= 0.0F) && this.y().gui.screen() == null) {
            this.L += var7;
            float var27 = 0.0F;
            float var28 = 0.0F;
            float var29 = 0.0F;
            if (this.N != null && this.u(this.N)) {
               float var11 = this.y().getDeltaTracker().getGameTimeDeltaPartialTick(false);
               Vec3 var12 = this.y().player.getEyePosition(var11);
               Vec3 var13 = this.y().player.getViewVector(var11);
               Vec3 var14 = this.N.getPosition(var11);
               AABB var15 = this.N.getBoundingBox().move(var14.subtract(this.N.position()));
               if (this.R.v()) {
                  var15 = var15.move(this.w.scale(this.j(this.N)));
               }

               Vec3 var16 = W(var15, var12, var13);
               if (!this.t.v() || this.z(var12, var16)) {
                  Vec3 var17 = var16.subtract(var12);
                  float var18 = (float)(Math.toDegrees(Math.atan2(var17.z, var17.x)) - 90.0);
                  float var19 = (float)(-Math.toDegrees(Math.atan2(var17.y, Math.sqrt(var17.x * var17.x + var17.z * var17.z))));
                  double var20 = Math.max(var17.length(), 0.5);
                  float var22 = (float)Math.toDegrees(Math.atan2(var15.getXsize() * 0.5, var20));
                  float var23 = (float)Math.toDegrees(Math.atan2(var15.getYsize() * 0.5, var20));
                  var18 += B(this.L * 0.6F, this.j) * var22 * 0.2F;
                  var19 += B(this.L * 0.5F, this.z) * var23 * 0.1F;
                  var27 = Mth.wrapDegrees(var18 - this.y().player.getYRot());
                  var28 = Mth.clamp(var19, -90.0F, 90.0F) - this.y().player.getXRot();
                  float var24 = (float)Math.sqrt(var27 * var27 + var28 * var28);
                  float var25 = this.F.q();
                  var29 = 1.0F - p(var25 * 0.5F, var25, var24);
                  var29 *= this.I(var27, var28, var24);
               }
            }

            float var31 = var29 > this.h ? 6.0F : 10.0F;
            this.h = this.h + (var29 - this.h) * (1.0F - (float)Math.exp(-var7 * var31));
            float var32 = this.X.q() / 100.0F;
            float var33 = this.d.q() / 100.0F;
            float var34 = (3.0F + 19.0F * var32) * (1.0F + 0.15F * B(this.L * 0.8F, this.D));
            float var35 = Mth.lerp(var33, 1.0F, 0.8F);
            float var36 = 120.0F + 360.0F * var32;
            float var37 = var36 * Mth.lerp(var33, 18.0F, 4.0F);
            float var39 = var7;
            float var41 = 0.0F;
            float var42 = 0.0F;

            while (var39 > 0.0F) {
               float var21 = Math.min(var39, 0.004F);
               var39 -= var21;
               float var43 = var27 - var41;
               float var44 = var28 - var42;
               float var45 = this.h * var34 * var34 * var43 - 2.0F * var35 * var34 * this.s;
               float var47 = this.h * 0.5F * var34 * var34 * var44 - 2.0F * var35 * var34 * this.Z;
               var45 = Mth.clamp(var45, -var37, var37);
               var47 = Mth.clamp(var47, -var37, var37);
               this.s = Mth.clamp(this.s + var45 * var21, -var36, var36);
               this.Z = Mth.clamp(this.Z + var47 * var21, -var36, var36);
               var41 += this.s * var21;
               var42 += this.Z * var21;
            }

            if (this.h < 0.01F && Math.abs(this.s) < 0.5F && Math.abs(this.Z) < 0.5F) {
               this.s = this.Z = 0.0F;
               this.k = this.Y = 0.0F;
               this.D();
            } else {
               this.W(var41, var42);
               this.D();
            }
         } else {
            this.s = this.Z = 0.0F;
            this.h = 0.0F;
            this.D();
         }
      }
   }

   float I(float var1, float var2, float var3) {
      SpeedMineModule.y();
      float var7 = (float)Math.sqrt(this.J * this.J + this.f * this.f);
      float var8 = Mth.clamp((var7 - 5.0F) / 60.0F, 0.0F, 1.0F);
      float var9 = this.S.v() ? 0.0F : 0.7F;
      if (var8 <= 0.0F) {
         return var9;
      } else {
         float var10 = (this.J * var1 + this.f * var2) / (var7 * Math.max(var3, 0.001F));
         float var11 = var10 >= 0.0F ? 1.0F + 0.6F * var10 : 1.0F + 0.85F * var10;
         return Mth.lerp(var8, var9, var11);
      }
   }

   void W(float var1, float var2) {
      float var6 = var1 + this.k;
      float var7 = var2 + this.Y;
      SpeedMineModule.y();
      float var8 = (float)((Double)this.y().options.sensitivity().get() * 0.6 + 0.2);
      float var9 = var8 * var8 * var8 * 8.0F;
      float var10 = Math.max(var9 * 0.15F, 1.0E-4F);
      int var11 = Math.round(var6 / var10);
      int var12 = Math.round(var7 / var10);
      this.k = var6 - var11 * var10;
      this.Y = var7 - var12 * var10;
      if (var11 != 0 || var12 != 0) {
         this.y().player.turn(var11 * var9, var12 * var9);
      }
   }

   void D() {
      this.m = this.y().player.getYRot();
      this.B = this.y().player.getXRot();
      this.o = true;
   }

   Entity p() {
      SpeedMineModule.y();
      Entity var4 = null;
      double var5 = (Double)this.F.U();

      for (Entity var8 : this.y().level.entitiesForRendering()) {
         if (this.u(var8)) {
            double var9 = this.w(var8.getBoundingBox());
            if (var9 < var5) {
               var5 = var9;
               var4 = var8;
            }
         }
      }

      return var4;
   }

   boolean u(Entity var1) {
      if (!(var1 instanceof LivingEntity var5)) {
         return false;
      } else if (var5 != this.y().player && var5.isAlive()) {
         if (!this.A.A(var1.getType())) {
            return false;
         } else if (this.y().player.distanceTo(var5) > (Double)this.c.U()) {
            return false;
         } else if (this.p.v() && var5.isInvisible()) {
            return false;
         } else {
            if (var5 instanceof Player var6) {
               if (var6.isCreative() || var6.isSpectator()) {
                  return false;
               }

               if (this.Q.v() && PlayerInfoUtil.h(var6)) {
                  return false;
               }

               if (this.b.v() && FriendManager.B(var6)) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   void e(Entity var1) {
      String var4 = SpeedMineModule.y();
      Vec3 var5 = var1.position();
      if (var1.getId() == this.a && this.U != null) {
         Vec3 var6 = var5.subtract(this.U);
         if (var6.lengthSqr() > 4.0) {
            var6 = Vec3.ZERO;
         }

         this.w = this.w.scale(0.5).add(var6.scale(0.5));
      } else {
         this.a = var1.getId();
         this.w = Vec3.ZERO;
      }

      this.U = var5;
   }

   double j(Entity var1) {
      double var5 = var1 instanceof Player var7 && !PlayerInfoUtil.h(var7) ? PlayerInfoUtil.t(var7) / 50.0 : 1.0;
      return Mth.clamp(var5, 0.0, 3.0);
   }

   double w(AABB var1) {
      Vec3 var2 = this.y().player.getEyePosition();
      Vec3 var3 = this.y().player.getViewVector(1.0F);
      Vec3 var4 = K(var1, var2).subtract(var2).normalize();
      return Math.toDegrees(Math.acos(Mth.clamp(var3.dot(var4), -1.0, 1.0)));
   }

   static Vec3 K(AABB var0, Vec3 var1) {
      return new Vec3(Mth.clamp(var1.x, var0.minX, var0.maxX), Mth.clamp(var1.y, var0.minY, var0.maxY), Mth.clamp(var1.z, var0.minZ, var0.maxZ));
   }

   static Vec3 W(AABB var0, Vec3 var1, Vec3 var2) {
      AABB var3 = var0.deflate(var0.getXsize() * 0.25, var0.getYsize() * 0.25, var0.getZsize() * 0.25);
      double var4 = var1.distanceTo(var0.getCenter());
      return K(var3, var1.add(var2.scale(var4)));
   }

   boolean z(Vec3 var1, Vec3 var2) {
      BlockHitResult var3 = this.y().level.clip(new ClipContext(var1, var2, Block.COLLIDER, Fluid.NONE, this.y().player));
      return var3.getType() != Type.BLOCK;
   }

   static float B(float var0, float var1) {
      double var2 = Math.sin(var0 * 1.3 + var1) + Math.sin(var0 * 2.9 + var1 * 1.7) * 0.5 + Math.sin(var0 * 0.7 + var1 * 2.3) * 0.7;
      return (float)(var2 / 2.2);
   }

   static float p(float var0, float var1, float var2) {
      float var3 = Mth.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   final Minecraft y() {
      return K;
   }
}
