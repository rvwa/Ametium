package com.ametium;

import com.ametium.mixin.LevelRendererAccessor;
import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.GpuBufferSlice.MappedView;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.SamplerCache;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MappableRingBuffer;
import net.minecraft.client.renderer.RenderPipelines;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;

public class ShaderRenderer {
   private static final Minecraft t = Minecraft.getInstance();
   private static final BindGroupLayout z = BindGroupLayout.builder().withSampler("InSampler").withUniform("ShaderConfig", UniformType.UNIFORM_BUFFER).build();
   private static final BindGroupLayout Y = BindGroupLayout.builder()
      .withSampler("InSampler")
      .withSampler("PreSampler")
      .withUniform("ShaderConfig", UniformType.UNIFORM_BUFFER)
      .build();
   private static final RenderPipeline g = RenderPipeline.builder(new Snippet[]{RenderPipelines.POST_PROCESSING_SNIPPET})
      .withLocation(Ametium.f("pipeline/shader_distance"))
      .withVertexShader("core/screenquad")
      .withFragmentShader(Ametium.f("post/shader_distance"))
      .withBindGroupLayout(z)
      .withColorTargetState(ColorTargetState.DEFAULT)
      .build();
   private static final RenderPipeline L = RenderPipeline.builder(new Snippet[]{RenderPipelines.POST_PROCESSING_SNIPPET})
      .withLocation(Ametium.f("pipeline/shader_esp"))
      .withVertexShader("core/screenquad")
      .withFragmentShader(Ametium.f("post/shader_esp"))
      .withBindGroupLayout(Y)
      .withColorTargetState(new ColorTargetState(BlendFunction.ENTITY_OUTLINE_BLIT))
      .build();
   @Nullable
   private static TextureTarget k;
   @Nullable
   private static TextureTarget P;
   @Nullable
   private static MappableRingBuffer J;
   @Nullable
   private static RenderTarget D;

   @Nullable
   public static RenderTarget Q() {
      return D;
   }

   public static boolean P() {
      return ShadersModule.a().j();
   }

   public static void y() {
      ShadersModule var3 = ShadersModule.a();
      EspShape.f();
      boolean var4 = var3.v();
      if (var3.u() && var4) {
         RenderTarget var5 = ((LevelRendererAccessor)t.levelRenderer).ametium$entityOutlineTarget();
         if (var5 != null && var5.getColorTextureView() != null) {
            c(var3, var5);
         }
      }
   }

   public static void s(Runnable var0) {
      ShadersModule var4 = ShadersModule.a();
      EspShape.f();
      RenderTarget var5 = t.gameRenderer.mainRenderTarget();
      TextureTarget var6 = P = z(P, "ametium shader hands", var5, true);
      RenderSystem.getDevice()
         .createCommandEncoder()
         .clearColorAndDepthTextures(var6.getColorTexture(), new Vector4f(0.0F, 0.0F, 0.0F, 0.0F), var6.getDepthTexture(), 0.0);
      D = var6;

      try {
         var0.run();
      } finally {
         D = null;
      }

      c(var4, var6);
   }

   private static void c(ShadersModule var0, RenderTarget var1) {
      RenderTarget var5 = t.gameRenderer.mainRenderTarget();
      EspShape.f();
      TextureTarget var6 = k = z(k, "ametium shader pre", var5, false);
      float var7 = var0.A.v() ? var0.I.q() : 0.0F;
      float var8 = var0.q.v() ? var0.H.q() : 0.0F;
      int var9 = (int)Math.ceil(var7 + var8);
      GpuBuffer var10 = d(var0, var5, var7, var8, var9);
      GpuTextureView var11 = var1.getColorTextureView();
      GpuTextureView var12 = var6.getColorTextureView();
      if (var9 > 0) {
         l(g, var12, true, var11, null, var10);
      }

      l(L, var5.getColorTextureView(), false, var11, var12, var10);
      J.rotate();
   }

   private static void l(RenderPipeline var0, GpuTextureView var1, boolean var2, GpuTextureView var3, @Nullable GpuTextureView var4, GpuBuffer var5) {
      EspShape.f();
      CommandEncoder var9 = RenderSystem.getDevice().createCommandEncoder();
      SamplerCache var10 = RenderSystem.getSamplerCache();
      RenderPass var11 = var9.createRenderPass(ShaderRenderer::UNZDTLvi, var1, var2 ? Optional.of(new Vector4f(0.0F, 0.0F, 0.0F, 0.0F)) : Optional.empty());

      try {
         var11.setPipeline(var0);
         RenderSystem.bindDefaultUniforms(var11);
         var11.setUniform("ShaderConfig", var5);
         var11.bindTexture("InSampler", var3, var10.getClampToEdge(FilterMode.NEAREST));
         if (var4 != null) {
            var11.bindTexture("PreSampler", var4, var10.getClampToEdge(FilterMode.NEAREST));
         }

         var11.draw(3, 1, 0, 0);
      } catch (Throwable var15) {
         if (var11 != null) {
            try {
               var11.close();
            } catch (Throwable var14) {
               var15.addSuppressed(var14);
            }
         }

         throw var15;
      }

      if (var11 != null) {
         var11.close();
      }
   }

   private static GpuBuffer d(ShadersModule var0, RenderTarget var1, float var2, float var3, int var4) {
      if (J == null) {
         J = new MappableRingBuffer(ShaderRenderer::cfNQTbMs, 130, 112);
      }

      float var8 = (float)Math.max(1.0, (double)t.getWindow().getGuiScale());
      float var9 = 1.0F / (var0.B.q() * var8);
      MappedView var10 = J.currentBuffer().map(false, true);

      try {
         Std140Builder var11 = Std140Builder.intoBuffer(var10.data());
         L(var11, var0.s.z());
         L(var11, var0.C.z());
         L(var11, var0.u.z());
         L(var11, var0.v.z());
         var11.putVec2(var1.width, var1.height);
         var11.putFloat(var0.s());
         var11.putFloat(var9);
         var11.putFloat(var2);
         var11.putFloat(var3);
         var11.putFloat(var0.x.c() / 100.0F);
         var11.putFloat(var0.t.c() / 100.0F);
         var11.putInt(((ShaderMode)var0.U.U()).ordinal());
         var11.putInt(var4);
         var11.putInt(var0.M.v() ? 1 : 0);
         var11.putInt(0);
      } catch (Throwable var14) {
         if (var10 != null) {
            try {
               var10.close();
            } catch (Throwable var13) {
               var14.addSuppressed(var13);
            }
         }

         throw var14;
      }

      if (var10 != null) {
         var10.close();
      }

      return J.currentBuffer();
   }

   private static void L(Std140Builder var0, int var1) {
      var0.putVec4((var1 >> 16 & 0xFF) / 255.0F, (var1 >> 8 & 0xFF) / 255.0F, (var1 & 0xFF) / 255.0F, (var1 >>> 24) / 255.0F);
   }

   private static TextureTarget z(@Nullable TextureTarget var0, String var1, RenderTarget var2, boolean var3) {
      if (var0 == null) {
         return new TextureTarget(var1, var2.width, var2.height, var3, GpuFormat.RGBA8_UNORM);
      } else {
         if (var0.width != var2.width || var0.height != var2.height) {
            var0.resize(var2.width, var2.height);
         }

         return var0;
      }
   }

   private static String cfNQTbMs() {
      return "Ametium shader config";
   }

   private static String UNZDTLvi(RenderPipeline var0) {
      return "Ametium shader " + var0.getLocation();
   }
}
