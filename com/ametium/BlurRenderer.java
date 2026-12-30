package com.ametium;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.GpuBufferSlice.MappedView;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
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

public class BlurRenderer {
   private static final Minecraft l = Minecraft.getInstance();
   private static final BindGroupLayout Y = BindGroupLayout.builder().withSampler("InSampler").withUniform("BlurConfig", UniformType.UNIFORM_BUFFER).build();
   private static final RenderPipeline x = RenderPipeline.builder(new Snippet[]{RenderPipelines.POST_PROCESSING_SNIPPET})
      .withLocation(Ametium.f("pipeline/blur"))
      .withVertexShader("core/screenquad")
      .withFragmentShader(Ametium.f("post/blur"))
      .withBindGroupLayout(Y)
      .withColorTargetState(ColorTargetState.DEFAULT)
      .build();
   @Nullable
   private static TextureTarget c;
   @Nullable
   private static MappableRingBuffer e;
   @Nullable
   private static MappableRingBuffer q;
   private static float[] a = new float[0];
   private static float M = 1.0F;
   private static int N = 10;

   public static void s(@Nullable float[] var0, float var1, int var2) {
      a = var0 == null ? new float[0] : var0;
      M = var1;
      N = var2;
   }

   public static void z() {
      a = new float[0];
   }

   public static void R() {
      if (a.length != 0) {
         RenderTarget var3 = l.gameRenderer.mainRenderTarget();
         if (var3.getColorTextureView() != null) {
            TextureTarget var4 = c = K(c, var3);
            int var5 = Math.max(1, Math.min(32, Math.round(N * 0.3F * M)));
            int var6 = Math.min(16, a.length / 4);
            if (e == null) {
               e = v("Ametium blur horizontal");
            }

            if (q == null) {
               q = v("Ametium blur vertical");
            }

            GpuBuffer var7 = b(e, var3, 1.0F, 0.0F, 0, var5);
            GpuBuffer var8 = b(q, var3, 0.0F, 1.0F, var6, var5);
            C(var4.getColorTextureView(), true, var3.getColorTextureView(), var7);
            C(var3.getColorTextureView(), false, var4.getColorTextureView(), var8);
            e.rotate();
            q.rotate();
         }
      }
   }

   private static void C(GpuTextureView var0, boolean var1, GpuTextureView var2, GpuBuffer var3) {
      EspShape.f();
      CommandEncoder var7 = RenderSystem.getDevice().createCommandEncoder();
      SamplerCache var8 = RenderSystem.getSamplerCache();
      RenderPass var9 = var7.createRenderPass(BlurRenderer::WeskETHA, var0, var1 ? Optional.of(new Vector4f(0.0F, 0.0F, 0.0F, 0.0F)) : Optional.empty());

      try {
         var9.setPipeline(x);
         RenderSystem.bindDefaultUniforms(var9);
         var9.setUniform("BlurConfig", var3);
         var9.bindTexture("InSampler", var2, var8.getClampToEdge(FilterMode.LINEAR));
         var9.draw(3, 1, 0, 0);
      } catch (Throwable var13) {
         if (var9 != null) {
            try {
               var9.close();
            } catch (Throwable var12) {
               var13.addSuppressed(var12);
            }
         }

         throw var13;
      }

      if (var9 != null) {
         var9.close();
      }
   }

   private static GpuBuffer b(MappableRingBuffer var0, RenderTarget var1, float var2, float var3, int var4, int var5) {
      EspShape.f();
      MappedView var9 = var0.currentBuffer().map(false, true);

      try {
         Std140Builder var10 = Std140Builder.intoBuffer(var9.data());

         for (int var11 = 0; var11 < 16; var11++) {
            if (var11 < var4) {
               var10.putVec4(a[var11 * 4], a[var11 * 4 + 1], a[var11 * 4 + 2], a[var11 * 4 + 3]);
            } else {
               var10.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
            }
         }

         var10.putVec2(var1.width, var1.height);
         var10.putVec2(var2, var3);
         var10.putInt(var4);
         var10.putInt(var5);
         var10.putInt(0);
         var10.putInt(0);
      } catch (Throwable var13) {
         if (var9 != null) {
            try {
               var9.close();
            } catch (Throwable var12) {
               var13.addSuppressed(var12);
            }
         }

         throw var13;
      }

      if (var9 != null) {
         var9.close();
      }

      return var0.currentBuffer();
   }

   private static MappableRingBuffer v(String var0) {
      return new MappableRingBuffer(BlurRenderer::AMTUOOHJ, 130, 288);
   }

   private static TextureTarget K(@Nullable TextureTarget var0, RenderTarget var1) {
      if (var0 == null) {
         return new TextureTarget("ametium blur", var1.width, var1.height, false, GpuFormat.RGBA8_UNORM);
      } else {
         if (var0.width != var1.width || var0.height != var1.height) {
            var0.resize(var1.width, var1.height);
         }

         return var0;
      }
   }

   private static String AMTUOOHJ(String var0) {
      return var0;
   }

   private static String WeskETHA() {
      return "Ametium blur";
   }

   static {
      short var10000 = 26491;
      long var10001 = 9000835197207607660L ^ 116411727661147L;
   }
}
