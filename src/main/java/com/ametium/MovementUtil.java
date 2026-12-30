package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class MovementUtil {
   static final Minecraft z = Minecraft.getInstance();

   MovementUtil() {
   }

   public static boolean p() {
      return z.player.input.getMoveVector().lengthSquared() > 1.0E-4F;
   }

   public static Vec3 B() {
      SpeedMineModule.y();
      Vec2 var3 = z.player.input.getMoveVector();
      if (var3.lengthSquared() < 1.0E-4F) {
         return Vec3.ZERO;
      } else {
         double var4 = Math.toRadians(z.player.getYRot());
         double var6 = Math.sin(var4);
         double var8 = Math.cos(var4);
         double var10 = var3.x * var8 - var3.y * var6;
         double var12 = var3.y * var8 + var3.x * var6;
         return new Vec3(var10, 0.0, var12).normalize();
      }
   }

   public static double V() {
      return z.player.getDeltaMovement().horizontalDistance();
   }

   public static void f(double var0) {
      Vec3 var2 = B();
      double var3 = z.player.getDeltaMovement().y;
      z.player.setDeltaMovement(var2.x * var0, var3, var2.z * var0);
   }

   public static double w() {
      return 0.2873 * (z.player.getSpeed() / 0.1);
   }

   public static boolean K() {
      return z.player.isInWater() || z.player.isInLava();
   }
}
