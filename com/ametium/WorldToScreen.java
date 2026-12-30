package com.ametium;

import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;

public class WorldToScreen {
   private static final Matrix4f C = new Matrix4f();
   private static Vec3 y = Vec3.ZERO;
   private static boolean Q;

   public static void J(LevelRenderContext var0) {
      String[] var3 = EspShape.f();
      CameraRenderState var4 = var0.levelState().cameraRenderState;
      if (!var4.initialized) {
         Q = false;
      } else {
         var4.projectionMatrix.mul(var4.viewRotationMatrix, C);
         y = var4.pos;
         Q = true;
      }
   }

   public static Vector2f r(Vec3 var0) {
      if (!Q) {
         return null;
      } else {
         Minecraft var4 = Minecraft.getInstance();
         Vec3 var5 = var0.subtract(y);
         Vector4f var6 = C.transform(new Vector4f((float)var5.x, (float)var5.y, (float)var5.z, 1.0F));
         if (var6.w <= 0.0F) {
            return null;
         } else {
            float var7 = var6.x / var6.w;
            float var8 = var6.y / var6.w;
            return !(Math.abs(var7) > 1.1F) && !(Math.abs(var8) > 1.1F)
               ? new Vector2f((var7 + 1.0F) / 2.0F * var4.getWindow().getGuiScaledWidth(), (1.0F - var8) / 2.0F * var4.getWindow().getGuiScaledHeight())
               : null;
         }
      }
   }
}
