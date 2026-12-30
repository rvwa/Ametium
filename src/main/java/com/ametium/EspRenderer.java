package com.ametium;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class EspRenderer {
   private static final float[] s = new float[]{4.2F, 2.8F, 1.6F};
   private static final float[] n = new float[]{0.1F, 0.24F, 1.0F};
   private static final RenderType Y = RenderType.create(
      "ametium_esp_sides",
      RenderSetup.builder(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.DEBUG_FILLED_SNIPPET})
               .withLocation(Ametium.f("pipeline/esp_sides"))
               .withDepthStencilState(Optional.empty())
               .build()
         )
         .sortOnUpload()
         .createRenderSetup()
   );
   private static final RenderType O = RenderType.create(
      "ametium_esp_lines",
      RenderSetup.builder(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.LINES_SNIPPET})
               .withLocation(Ametium.f("pipeline/esp_lines"))
               .withDepthStencilState(Optional.empty())
               .build()
         )
         .createRenderSetup()
   );
   private static final int[][] Z = new int[][]{{0, 4, 6, 2}, {1, 3, 7, 5}, {0, 1, 5, 4}, {2, 6, 7, 3}, {0, 2, 3, 1}, {4, 5, 7, 6}};
   private static final int[][] G = new int[][]{
      {0, 2, 17}, {4, 6, 33}, {1, 3, 18}, {5, 7, 34}, {0, 4, 5}, {1, 5, 6}, {0, 1, 20}, {4, 5, 36}, {2, 6, 9}, {3, 7, 10}, {2, 3, 24}, {6, 7, 40}
   };

   public static void N(LevelRenderContext var0, Collection var1, EspShape var2) {
      if (!var1.isEmpty()) {
         Vec3 var6 = var0.levelState().cameraRenderState.pos;
         double var7 = var6.x();
         double var9 = var6.y();
         double var11 = var6.z();
         PoseStack var13 = var0.poseStack();
         if (var2.g()) {
            var0.submitNodeCollector().submitCustomGeometry(var13, Y, EspRenderer::BPebswpW);
         }

         if (var2.V()) {
            var0.submitNodeCollector().submitCustomGeometry(var13, O, EspRenderer::VnDxoSye);
         }
      }
   }

   public static void S(LevelRenderContext var0, EspBox var1, EspShape var2) {
      N(var0, List.of(var1), var2);
   }

   public static void b(LevelRenderContext var0, long[] var1, int[] var2, int var3, EspShape var4, ColorProvider var5, ColorProvider var6) {
      if (var3 != 0) {
         Vec3 var10 = var0.levelState().cameraRenderState.pos;
         double var11 = var10.x();
         double var13 = var10.y();
         double var15 = var10.z();
         PoseStack var17 = var0.poseStack();
         if (var4.g()) {
            var0.submitNodeCollector().submitCustomGeometry(var17, Y, EspRenderer::gsVgdRka);
         }

         if (var4.V()) {
            var0.submitNodeCollector().submitCustomGeometry(var17, O, EspRenderer::pCDjfrxd);
         }
      }
   }

   private static void E(ColorProvider var0, double var1, double var3, double var5, double var7, double var9, double var11, int[] var13) {
      EspShape.f();

      for (int var17 = 0; var17 < 8; var17++) {
         var13[var17] = var0.B((var17 & 1) == 0 ? var1 : var7, (var17 & 2) == 0 ? var3 : var9, (var17 & 4) == 0 ? var5 : var11);
      }
   }

   private static boolean t(float[] var0) {
      float var4 = var0[0];
      EspShape.f();
      float var5 = var0[1];
      float var6 = var0[2];
      float var7 = var0[3];
      float var8 = var0[4];
      float var9 = var0[5];
      float var10 = 0.122499995F;
      float var11 = var4 * var4 + var5 * var5 + var6 * var6;
      float var12 = var7 * var7 + var8 * var8 + var9 * var9;
      boolean var13 = var11 < var10;
      boolean var14 = var12 < var10;
      if (!var13 && !var14) {
         return true;
      } else if (var13 && var14) {
         return false;
      } else {
         float var15 = var7 - var4;
         float var16 = var8 - var5;
         float var17 = var9 - var6;
         float var18 = var15 * var15 + var16 * var16 + var17 * var17;
         if (var18 == 0.0F) {
            return false;
         } else {
            float var19 = 2.0F * (var4 * var15 + var5 * var16 + var6 * var17);
            float var20 = var11 - var10;
            float var21 = var19 * var19 - 4.0F * var18 * var20;
            if (var21 < 0.0F) {
               return false;
            } else {
               float var22 = (float)Math.sqrt(var21);
               if (var13) {
                  float var23 = (-var19 + var22) / (2.0F * var18);
                  var0[0] = var4 + var15 * var23;
                  var0[1] = var5 + var16 * var23;
                  var0[2] = var6 + var17 * var23;
               } else {
                  float var24 = (-var19 - var22) / (2.0F * var18);
                  var0[3] = var4 + var15 * var24;
                  var0[4] = var5 + var16 * var24;
                  var0[5] = var6 + var17 * var24;
               }

               return true;
            }
         }
      }
   }

   private static int l(int var0, float var1) {
      int var4 = Math.round((var0 >>> 24) * var1);
      return var4 << 24 | var0 & 16777215;
   }

   private static void O(Pose var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int[] var8, int var9) {
      EspShape.f();

      for (int var13 = 0; var13 < 6; var13++) {
         if ((var9 & 1 << var13) == 0) {
            for (int var17 : Z[var13]) {
               var1.addVertex(var0, (var17 & 1) == 0 ? var2 : var5, (var17 & 2) == 0 ? var3 : var6, (var17 & 4) == 0 ? var4 : var7).setColor(var8[var17]);
            }
         }
      }
   }

   private static void T(Pose var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int[] var8, int var9) {
      int[][] var13 = G;
      EspShape.f();

      for (int[] var16 : var13) {
         if ((var9 & var16[2]) == 0) {
            int var17 = var16[0];
            int var18 = var16[1];
            float var19 = (var18 & 1) - (var17 & 1);
            float var20 = (var18 >> 1 & 1) - (var17 >> 1 & 1);
            float var21 = (var18 >> 2 & 1) - (var17 >> 2 & 1);
            float[] var22 = new float[]{
               (var17 & 1) == 0 ? var2 : var5,
               (var17 & 2) == 0 ? var3 : var6,
               (var17 & 4) == 0 ? var4 : var7,
               (var18 & 1) == 0 ? var2 : var5,
               (var18 & 2) == 0 ? var3 : var6,
               (var18 & 4) == 0 ? var4 : var7
            };
            if (t(var22)) {
               for (int var23 = 0; var23 < s.length; var23++) {
                  float var24 = s[var23];
                  float var25 = n[var23];
                  var1.addVertex(var0, var22[0], var22[1], var22[2]).setColor(l(var8[var17], var25)).setNormal(var0, var19, var20, var21).setLineWidth(var24);
                  var1.addVertex(var0, var22[3], var22[4], var22[5]).setColor(l(var8[var18], var25)).setNormal(var0, var19, var20, var21).setLineWidth(var24);
               }
            }
         }
      }
   }

   private static void pCDjfrxd(int var0, long[] var1, ColorProvider var2, double var3, double var5, double var7, int[] var9, Pose var10, VertexConsumer var11) {
      EspShape.f();
      int[] var15 = new int[8];

      for (int var16 = 0; var16 < var0; var16++) {
         long var17 = var1[var16];
         int var19 = BlockPos.getX(var17);
         int var20 = BlockPos.getY(var17);
         int var21 = BlockPos.getZ(var17);
         E(var2, var19, var20, var21, var19 + 1, var20 + 1, var21 + 1, var15);
         float var22 = (float)(var19 - var3);
         float var23 = (float)(var20 - var5);
         float var24 = (float)(var21 - var7);
         T(var10, var11, var22, var23, var24, var22 + 1.0F, var23 + 1.0F, var24 + 1.0F, var15, var9[var16]);
      }
   }

   private static void gsVgdRka(int var0, int[] var1, long[] var2, ColorProvider var3, double var4, double var6, double var8, Pose var10, VertexConsumer var11) {
      EspShape.f();
      int[] var15 = new int[8];

      for (int var16 = 0; var16 < var0; var16++) {
         if (var1[var16] != 63) {
            long var17 = var2[var16];
            int var19 = BlockPos.getX(var17);
            int var20 = BlockPos.getY(var17);
            int var21 = BlockPos.getZ(var17);
            E(var3, var19, var20, var21, var19 + 1, var20 + 1, var21 + 1, var15);
            float var22 = (float)(var19 - var4);
            float var23 = (float)(var20 - var6);
            float var24 = (float)(var21 - var8);
            O(var10, var11, var22, var23, var24, var22 + 1.0F, var23 + 1.0F, var24 + 1.0F, var15, var1[var16]);
         }
      }
   }

   private static void VnDxoSye(Collection var0, double var1, double var3, double var5, Pose var7, VertexConsumer var8) {
      EspShape.f();
      int[] var12 = new int[8];

      for (EspBox var14 : var0) {
         AABB var15 = var14.u7();
         E(var14.xK(), var15.minX, var15.minY, var15.minZ, var15.maxX, var15.maxY, var15.maxZ, var12);
         T(
            var7,
            var8,
            (float)(var15.minX - var1),
            (float)(var15.minY - var3),
            (float)(var15.minZ - var5),
            (float)(var15.maxX - var1),
            (float)(var15.maxY - var3),
            (float)(var15.maxZ - var5),
            var12,
            var14.g9()
         );
      }
   }

   private static void BPebswpW(Collection var0, double var1, double var3, double var5, Pose var7, VertexConsumer var8) {
      EspShape.f();
      int[] var12 = new int[8];

      for (EspBox var14 : var0) {
         if (var14.g9() != 63) {
            AABB var15 = var14.u7();
            E(var14.xa(), var15.minX, var15.minY, var15.minZ, var15.maxX, var15.maxY, var15.maxZ, var12);
            O(
               var7,
               var8,
               (float)(var15.minX - var1),
               (float)(var15.minY - var3),
               (float)(var15.minZ - var5),
               (float)(var15.maxX - var1),
               (float)(var15.maxY - var3),
               (float)(var15.maxZ - var5),
               var12,
               var14.g9()
            );
         }
      }
   }

   static {
      short var10000 = 10306;
   }
}
