package com.ametium;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public record CustomFontNametagRenderer() implements NametagTextRenderer {
   private final CustomFont rv;

   CustomFontNametagRenderer(CustomFont var1) {
      this.rv = var1;
   }

   private static float M(float var0) {
      return Mth.clamp((float)Math.ceil(var0 * 2.0F) / 2.0F, 1.0F, 8.0F);
   }

   @Override
   public float W(String var1, float var2) {
      return this.rv.J(var1, M(var2));
   }

   @Override
   public float L() {
      return this.rv.y();
   }

   @Override
   public void z(SubmitNodeStorage var1, PoseStack var2, String var3, float var4, float var5, int var6, float var7) {
      if (!var3.isEmpty()) {
         float var8 = M(var7);
         HashMap var9 = new HashMap();
         int var10 = NametagTextRenderer.p(var6);
         this.rv.O(var3, var4 + 0.75F, var5 + 0.75F, var8, CustomFontNametagRenderer::RUMaeyFa);
         this.rv.O(var3, var4, var5, var8, CustomFontNametagRenderer::cITtrhBR);
         var9.forEach(CustomFontNametagRenderer::WnxnOYbs);
      }
   }

   private static void WnxnOYbs(SubmitNodeStorage var0, PoseStack var1, Identifier var2, List var3) {
      var0.submitCustomGeometry(var1, NametagsModule.n(var2), CustomFontNametagRenderer::bzaZmXUg);
   }

   private static void bzaZmXUg(List var0, Pose var1, VertexConsumer var2) {
      SpeedMineModule.y();

      for (GlyphQuad var7 : var0) {
         var2.addVertex(var1, var7.c2(), var7.c0(), 0.0F).setColor(var7.dL()).setUv(var7.cg(), var7.ce()).setLight(15728880);
         var2.addVertex(var1, var7.co(), var7.c0(), 0.0F).setColor(var7.dL()).setUv(var7.ct(), var7.ce()).setLight(15728880);
         var2.addVertex(var1, var7.co(), var7.cx(), 0.0F).setColor(var7.dL()).setUv(var7.ct(), var7.c8()).setLight(15728880);
         var2.addVertex(var1, var7.c2(), var7.cx(), 0.0F).setColor(var7.dL()).setUv(var7.cg(), var7.c8()).setLight(15728880);
      }
   }

   private static void cITtrhBR(
      Map var0, int var1, Identifier var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10
   ) {
      var0.computeIfAbsent(var2, CustomFontNametagRenderer::vxByHKrk).add(new GlyphQuad(var3, var4, var5, var6, var7, var8, var9, var10, var1));
   }

   private static List vxByHKrk(Identifier var0) {
      return new ArrayList<>();
   }

   private static void RUMaeyFa(
      Map var0, int var1, Identifier var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10
   ) {
      var0.computeIfAbsent(var2, CustomFontNametagRenderer::jDHcnaVF).add(new GlyphQuad(var3, var4, var5, var6, var7, var8, var9, var10, var1));
   }

   private static List jDHcnaVF(Identifier var0) {
      return new ArrayList<>();
   }
}
