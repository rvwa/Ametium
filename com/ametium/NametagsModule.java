package com.ametium;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.renderer.fog.FogRenderer.FogMode;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryStack;

public class NametagsModule extends Module {
   static NametagsModule Z;
   static final RenderType A = RenderType.create(
      "ametium_nametag_rects",
      RenderSetup.builder(
            RenderPipeline.builder(new Snippet[]{RenderPipelines.DEBUG_FILLED_SNIPPET})
               .withLocation(Ametium.f("pipeline/nametag_rects"))
               .withDepthStencilState(Optional.empty())
               .build()
         )
         .createRenderSetup()
   );
   final EnumSetting u = (EnumSetting)this.e(new EnumSetting("Page", NametagsPage.General).c());
   final NumberSetting H = (NumberSetting)this.e(NumberSetting.X("Range", 300, 1, 300));
   final NumberSetting w = (NumberSetting)this.e(NumberSetting.l("Scale", 1.2, 0.1, 3.0));
   final BooleanSetting o = (BooleanSetting)this.e(new BooleanSetting("Name", true));
   final BooleanSetting a = (BooleanSetting)this.e(new BooleanSetting("Gamemode", true));
   final BooleanSetting l = (BooleanSetting)this.e(new BooleanSetting("Ping", true));
   final BooleanSetting p = (BooleanSetting)this.e(new BooleanSetting("PingColor", true));
   final BooleanSetting P;
   final BooleanSetting S;
   final BooleanSetting R;
   final BooleanSetting j;
   final EnumSetting G;
   final BooleanSetting Q;
   final BooleanSetting E;
   final BooleanSetting k;
   final BooleanSetting i;
   final BooleanSetting n;
   final BooleanSetting J;
   final BooleanSetting N;
   final RegistryListSetting v;
   final ColorSetting I;
   final BooleanSetting W;
   final ColorSetting F;
   final ColorSetting d;
   final ColorSetting B;
   final ColorSetting c;
   final ColorSetting L;
   final SubmitNodeStorage h;
   final SubmitNodeStorage Y;
   final SubmitNodeStorage m;
   final SubmitNodeStorage t;
   FogRenderer b;
   boolean C;
   boolean y;
   float D;
   NametagTextRenderer U;
   NametagBuffers T;
   static final Map e = new HashMap();

   public NametagsModule() {
      super("Nametags", Category.RENDER);
      SpeedMineModule.y();
      this.P = (BooleanSetting)this.e(new BooleanSetting("Distance", true));
      this.S = (BooleanSetting)this.e(new BooleanSetting("Health", true));
      this.R = (BooleanSetting)this.e(new BooleanSetting("Decimals", true));
      this.j = (BooleanSetting)this.e(new BooleanSetting("Armor", true));
      this.G = (EnumSetting)this.e(new EnumSetting("Durability", NametagDurability.Show));
      this.Q = (BooleanSetting)this.e(new BooleanSetting("Hands", true));
      this.E = (BooleanSetting)this.e(new BooleanSetting("ShowEating", false));
      this.k = (BooleanSetting)this.e(new BooleanSetting("ItemName", true));
      this.i = (BooleanSetting)this.e(new BooleanSetting("Amount", true));
      this.n = (BooleanSetting)this.e(new BooleanSetting("Self", false));
      this.J = (BooleanSetting)this.e(new BooleanSetting("Bots", true));
      this.N = (BooleanSetting)this.e(new BooleanSetting("Dead", true));
      this.v = (RegistryListSetting)this.e(RegistryListSetting.D("Targets", new EntityType[]{EntityTypes.PLAYER}));
      this.I = (ColorSetting)this.e(new ColorSetting("Light", 2013923850));
      this.W = (BooleanSetting)this.e(new BooleanSetting("Outline", true));
      this.F = (ColorSetting)this.e(new ColorSetting("Text", -1));
      this.d = (ColorSetting)this.e(new ColorSetting("Sneak", -28416));
      this.B = (ColorSetting)this.e(new ColorSetting("Invisibles", -65536));
      this.c = (ColorSetting)this.e(new ColorSetting("Friends", -11141121));
      this.L = (ColorSetting)this.e(new ColorSetting("Eating", 855703296));
      this.h = new SubmitNodeStorage();
      this.Y = new SubmitNodeStorage();
      this.m = new SubmitNodeStorage();
      this.t = new SubmitNodeStorage();
      Z = this;
      this.H.m(c(this.u, NametagsPage.General));
      this.w.m(c(this.u, NametagsPage.General));
      this.o.m(c(this.u, NametagsPage.General));
      this.a.m(c(this.u, NametagsPage.General));
      this.l.m(c(this.u, NametagsPage.General));
      this.p.m(this::hQyIMrXz);
      this.P.m(c(this.u, NametagsPage.General));
      this.S.m(c(this.u, NametagsPage.General));
      this.R.m(this::dlIxebAx);
      this.j.m(c(this.u, NametagsPage.Items));
      this.G.m(this::LFZnWbMK);
      this.Q.m(c(this.u, NametagsPage.Items));
      this.E.m(this::epEoGntx);
      this.k.m(c(this.u, NametagsPage.Items));
      this.i.m(c(this.u, NametagsPage.Items));
      this.n.m(c(this.u, NametagsPage.Targets));
      this.J.m(this::zpVJsSpz);
      this.N.m(this::HjcVbcQk);
      this.v.m(c(this.u, NametagsPage.Targets));
      this.I.m(c(this.u, NametagsPage.Colors));
      this.W.m(c(this.u, NametagsPage.Colors));
      this.F.m(c(this.u, NametagsPage.Colors));
      this.d.m(c(this.u, NametagsPage.Colors));
      this.B.m(c(this.u, NametagsPage.Colors));
      this.c.m(c(this.u, NametagsPage.Colors));
      this.L.m(this::dFIzmSDE);
   }

   public static NametagsModule l() {
      return Z != null ? Z : (NametagsModule)ModuleManager.O(NametagsModule.class);
   }

   public static boolean O(Entity var0) {
      SpeedMineModule.y();
      NametagsModule var4 = l();
      return var4 != null && var4.u() && var4.r(var0);
   }

   public static void h(CameraRenderState var0) {
      SpeedMineModule.y();
      NametagsModule var4 = l();
      if (var4 != null && var4.u() && A().level != null && A().player != null && var0.initialized) {
         var4.t(var0);
      }
   }

   boolean o() {
      return ModuleManager.z(FreecamModule.class) ? true : this.n.v() && !this.F().options.getCameraType().isFirstPerson();
   }

   boolean r(Entity var1) {
      if (this.F().player != null && var1 instanceof LivingEntity var5) {
         if (var1 == this.F().player) {
            if (!this.o()) {
               return false;
            }
         } else if (!this.v.A(var1.getType())) {
            return false;
         }

         if (var1 instanceof Player var6) {
            return var6.isDeadOrDying() && !this.N.v() ? false : var6 == this.F().player || this.J.v() || !A(var6);
         } else {
            return !var5.isDeadOrDying();
         }
      } else {
         return false;
      }
   }

   static boolean A(Player var0) {
      return var0.getClass().getName().startsWith(FakePlayerModule.class.getName()) ? false : PlayerInfoUtil.h(var0);
   }

   void t(CameraRenderState var1) {
      SpeedMineModule.y();
      float var5 = this.F().getDeltaTracker().getGameTimeDeltaPartialTick(false);
      Vec3 var6 = var1.pos;
      double var7 = (Double)this.H.U();
      ArrayList var9 = new ArrayList();

      for (Entity var11 : this.F().level.entitiesForRendering()) {
         if (this.r(var11)) {
            Vec3 var12 = var11.getPosition(var5);
            double var13 = var12.x - var6.x;
            double var15 = var12.z - var6.z;
            if (!(Math.sqrt(var13 * var13 + var15 * var15) > var7) && var1.cullFrustum.isVisible(var11.getBoundingBox().inflate(0.5, 1.5, 0.5))) {
               var9.add((LivingEntity)var11);
            }
         }
      }

      if (!var9.isEmpty()) {
         var9.sort(Comparator.comparingDouble(NametagsModule::IumjGwqa));
         this.U = NametagTextRenderer.v();
         PoseStack var17 = new PoseStack();

         for (LivingEntity var19 : var9) {
            Vec3 var20 = var19.getPosition(var5);
            this.s(var17, var19, var1, var20);
         }

         this.L(var1);
      }
   }

   void L(CameraRenderState var1) {
      SpeedMineModule.y();
      GpuTexture var5 = K.gameRenderer.mainRenderTarget().getDepthTexture();
      if (var5 != null) {
         RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(var5, 0.0);
      }

      if (this.b == null) {
         this.b = new FogRenderer();
      }

      GpuBufferSlice var6 = RenderSystem.getShaderFog();
      RenderSystem.setShaderFog(this.b.getBuffer(FogMode.NONE));
      FeatureRenderDispatcher var7 = K.gameRenderer.featureRenderDispatcher();
      Lighting var8 = K.gameRenderer.lighting();

      try {
         NametagBuffers var9 = this.z();
         RenderSystem.setShaderLights(var9.g8().slice(0L, Lighting.UBO_SIZE));
         var7.renderAllFeatures(this.h);
         RenderSystem.setShaderLights(var9.gw().slice(0L, Lighting.UBO_SIZE));
         var7.renderAllFeatures(this.Y);
         var8.setupFor(Entry.LEVEL);
         var7.renderAllFeatures(this.m);
         var7.renderAllFeatures(this.t);
      } finally {
         RenderSystem.setShaderFog(var6);
      }
   }

   NametagBuffers z() {
      if (this.T != null) {
         return this.T;
      } else {
         Vector3f var4 = new Vector3f(0.2F, 1.0F, -0.7F).normalize();
         Vector3f var5 = new Vector3f(-0.2F, 1.0F, 0.7F).normalize();
         Matrix4f var6 = new Matrix4f().rotationY((float) (-Math.PI / 8)).rotateX((float) (Math.PI * 3.0 / 4.0));
         Matrix4f var7 = new Matrix4f()
            .scaling(1.0F, -1.0F, 1.0F)
            .rotateYXZ(1.0821041F, 3.2375858F, 0.0F)
            .rotateYXZ((float) (-Math.PI / 8), (float) (Math.PI * 3.0 / 4.0), 0.0F);
         this.T = new NametagBuffers(Y("flat", var6, var4, var5), Y("block", var7, var4, var5));
         return this.T;
      }
   }

   static GpuBuffer Y(String var0, Matrix4f var1, Vector3f var2, Vector3f var3) {
      Vector3f var7 = var1.transformDirection(var2, new Vector3f()).mul(1.0F, -1.0F, 1.0F);
      Vector3f var8 = var1.transformDirection(var3, new Vector3f()).mul(1.0F, -1.0F, 1.0F);
      SpeedMineModule.y();
      MemoryStack var9 = MemoryStack.stackPush();

      GpuBuffer var11;
      try {
         ByteBuffer var10 = Std140Builder.onStack(var9, Lighting.UBO_SIZE).putVec3(var7).putVec3(var8).get();
         var11 = RenderSystem.getDevice().createBuffer(NametagsModule::gOvOEeof, 128, var10);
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

      return var11;
   }

   void s(PoseStack var1, LivingEntity var2, CameraRenderState var3, Vec3 var4) {
      this.y = this.C = false;
      float var8 = (float)s(var3.pos, var4, (Double)this.w.U());
      float var9 = var2.getBbHeight() + 0.5F;
      Vector3f var10 = new Vector3f((float)(var4.x - var3.pos.x), (float)(var4.y - var3.pos.y) + var9 + (var8 - 1.0F) * 0.25F, (float)(var4.z - var3.pos.z));
      var3.viewRotationMatrix.transformPosition(var10);
      var1.pushPose();
      var1.translate(var10.x, var10.y, var10.z);
      float var11 = var8 * 0.025F;
      SpeedMineModule.y();
      var1.scale(var11, -var11, -var11);
      double var12 = Math.max(0.05, var3.pos.distanceTo(var4.add(0.0, var9, 0.0)));
      this.D = (float)(var11 * var3.projectionMatrix.m11() * K.getWindow().getHeight() * 0.5 / var12);
      List var14 = this.Q(var2);
      if (!var14.isEmpty()) {
         float var15 = this.U.L();
         float var16 = 0.0F;

         for (NametagPart var18 : var14) {
            var16 += this.U.W(var18.JC(), this.D);
         }

         float var22 = -var16 * 0.5F;
         this.w(var1, var22 - 1.0F, -1.0F, -var22 + 1.0F, var15 + 1.0F, this.I.z());
         if (this.W.v()) {
            this.T(var1, var22 - 1.0F, -1.0F, -var22 + 1.0F, var15 + 1.0F, 0xFF000000 | this.I.z());
         }

         float var23 = var22;

         for (NametagPart var20 : var14) {
            this.U.z(this.t, var1, var20.JC(), var23, 0.0F, var20.E7(), this.D);
            var23 += this.U.W(var20.JC(), this.D);
         }
      }

      if (var2 instanceof Player var21 && (this.j.v() || this.Q.v())) {
         this.d(var1, var21);
      }

      var1.popPose();
   }

   static double s(Vec3 var0, Vec3 var1, double var2) {
      double var4 = var0.distanceTo(var1);
      double var6 = Math.max(1.0, ((Integer)A().options.fov().get()).intValue() / 110.0);
      return var2 / 1.2 * var6 * Math.max(1.0, var4 / 6.0);
   }

   List Q(LivingEntity var1) {
      SpeedMineModule.y();
      ArrayList var5 = new ArrayList();
      int var6 = this.v(var1);
      Player var7 = var1 instanceof Player var8 ? var8 : null;
      if (this.o.v()) {
         var5.add(new NametagPart(var7 != null ? var7.getGameProfile().name() : var1.getName().getString(), var6));
      }

      if (var7 != null && this.a.v()) {
         var5.add(new NametagPart(" [" + e(var7) + "]", var6));
      }

      if (var7 != null && this.l.v()) {
         int var11 = PlayerInfoUtil.t(var7);
         if (var11 > 0) {
            var5.add(new NametagPart(" " + var11 + "ms", this.p.v() ? b(var11) : var6));
         }
      }

      if (this.P.v() && var1 != K.player) {
         double var12 = K.gameRenderer.mainCamera().position().distanceTo(var1.position());
         var5.add(new NametagPart(" " + Math.round(var12) + "m", var6));
      }

      if (this.S.v()) {
         float var13 = var1.getHealth() + var1.getAbsorptionAmount();
         float var9 = Mth.clamp(var13 / var1.getMaxHealth(), 0.0F, 1.0F);
         String var10 = this.R.v() ? "%.1f" : "%.0f";
         var5.add(new NametagPart(" " + String.format(Locale.ROOT, var10, var13), p(var9)));
      }

      if (!var5.isEmpty() && !this.o.v()) {
         NametagPart var14 = (NametagPart)var5.getFirst();
         var5.set(0, new NametagPart(var14.JC().stripLeading(), var14.E7()));
      }

      return var5;
   }

   int v(LivingEntity var1) {
      if (FriendManager.B(var1)) {
         return this.c.z();
      } else if (var1.isInvisible()) {
         return this.B.z();
      } else {
         return var1.isShiftKeyDown() ? this.d.z() : this.F.z();
      }
   }

   static String e(Player var0) {
      PlayerInfo var4 = A().getConnection() == null ? null : A().getConnection().getPlayerInfo(var0.getUUID());
      GameType var5 = var4 == null ? GameType.SURVIVAL : var4.getGameMode();

      return switch (NametagsSwitchMap.N[var5.ordinal()]) {
         case 1 -> "S";
         case 2 -> "C";
         case 3 -> "A";
         case 4 -> "SP";
         default -> throw new MatchException(null, null);
      };
   }

   float F() {
      if (!this.W.v()) {
         return this.I.z() >>> (int)-2377580546583691240L == 0 ? 0.54F : 0.58F;
      } else {
         return 0.6F;
      }
   }

   void d(PoseStack var1, Player var2) {
      SpeedMineModule.y();
      ArrayList var6 = new ArrayList(6);
      if (this.Q.v() && !var2.getOffhandItem().isEmpty()) {
         var6.add(var2.getOffhandItem());
      }

      if (this.j.v()) {
         for (EquipmentSlot var10 : new EquipmentSlot[]{EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD}) {
            ItemStack var11 = var2.getItemBySlot(var10);
            if (!var11.isEmpty()) {
               var6.add(var11);
            }
         }
      }

      if (this.Q.v() && !var2.getMainHandItem().isEmpty()) {
         var6.add(var2.getMainHandItem());
      }

      float var13 = -this.F();

      for (int var14 = 0; var14 < var6.size(); var14++) {
         ItemStack var16 = (ItemStack)var6.get(var6.size() - 1 - var14);
         float var18 = var14 + 0.5F - var6.size() * 0.5F;
         this.J(var1, var2, var16, var18, var13, 17.25F);
      }

      ItemStack var15 = var2.getMainHandItem();
      if (!var15.isEmpty() && this.k.v()) {
         float var17 = this.U.L();
         float var19 = var13 * 17.25F - 4.0F - var17;
         boolean var20 = this.j.v() ? this.C && this.G.U() != NametagDurability.Only : this.C;
         if (!var20) {
            var19 = -var17;
         }

         if (this.y) {
            var19 -= var17 * 0.5F;
            if (!var20) {
               var19--;
            }
         }

         String var12 = ChatFormatting.stripFormatting(var15.getHoverName().getString());
         this.q(var1, var12, 0.0F, var19, 22.424999177455902, v(var15), TextAlignment.Center);
      }
   }

   void J(PoseStack var1, Player var2, ItemStack var3, float var4, float var5, float var6) {
      if (this.Q.v() && this.E.v() && var2.isUsingItem() && var2.getItemInHand(var2.getUsedItemHand()) == var3 && var3.has(DataComponents.FOOD)) {
         float var10 = Math.max(1, var3.getUseDuration(var2));
         float var11 = Mth.clamp(var2.getTicksUsingItem() / var10, 0.0F, 1.0F);
         this.w(var1, (var4 - 0.45F) * var6, var5 * var6 - 7.55F, (var4 - 0.45F + 0.9F * var11) * var6, var5 * var6 + 7.55F, this.L.z());
      }

      boolean var13 = this.G.U() != NametagDurability.Only || !var3.has(DataComponents.EQUIPPABLE) && !var3.is(Items.ELYTRA);
      if (var13) {
         this.C = true;
         ItemStackRenderState var14 = new ItemStackRenderState();
         this.F().getItemModelResolver().updateForTopItem(var14, var3, ItemDisplayContext.GUI, this.F().level, null, 0);
         var1.pushPose();
         var1.translate(var4 * var6, var5 * var6, 0.0F);
         var1.scale(var6, -var6, -var6);
         var14.submit(var1, var14.usesBlockLight() ? this.Y : this.h, 15728880, OverlayTexture.NO_OVERLAY, 0);
         var1.popPose();
      }

      if (this.i.v() && var3.getCount() > 1) {
         this.q(var1, String.valueOf(var3.getCount()), (var4 + 0.5F) * var6, var5 * var6 + 1.5F, var6 * 2.25, -1, TextAlignment.Right);
      }

      if (var3.isBarVisible() && var13) {
         float var15 = var5 * var6 + 5.5F;
         this.w(var1, (var4 - 0.45F) * var6, var15 - 0.05F, (var4 + 0.45F) * var6, var15 + 2.0F, -16777216);
         float var12 = var3.getBarWidth() / 13.0F;
         this.w(var1, (var4 - 0.45F) * var6, var15 - 0.05F, (var4 + Mth.lerp(var12, -0.45F, 0.45F)) * var6, var15 + 1.05F, 0xFF000000 | var3.getBarColor());
      }

      if (var3.isDamageableItem() && this.G.U() != NametagDurability.Hide) {
         float var16 = this.U.L();
         float var17 = var13 ? var5 * var6 - 4.0F - var16 : var5 - var16;
         this.y = true;
         this.q(var1, D(var3) + "%", (var4 - 0.5F) * var6 + 1.0F, var17, var6 * 1.5, 0xFF000000 | var3.getBarColor(), TextAlignment.Left);
      }
   }

   static int D(ItemStack var0) {
      float var3 = 1.0F - (float)(var0.getMaxDamage() - var0.getDamageValue()) / var0.getMaxDamage();
      return Mth.clamp(100 - (int)Math.ceil(var3 * 100.0F), 1, 100);
   }

   static int v(ItemStack var0) {
      return switch (NametagsSwitchMap3.M[var0.getRarity().ordinal()]) {
         case 1 -> -1;
         case 2 -> -171;
         case 3 -> -11141121;
         case 4 -> -43521;
         default -> throw new MatchException(null, null);
      };
   }

   void q(PoseStack var1, String var2, float var3, float var4, double var5, int var7, TextAlignment var8) {
      float var9 = 0.025F * (float)var5;
      float var10 = this.U.W(var2, this.D * var9);

      float var11 = switch (NametagsSwitchMap2.O[var8.ordinal()]) {
         case 1 -> -var10 * 0.5F;
         case 2 -> 0.0F;
         case 3 -> -var10;
         default -> throw new MatchException(null, null);
      };
      var1.pushPose();
      var1.translate(var3, var4, 0.0F);
      var1.scale(var9, var9, 1.0F);
      this.U.z(this.t, var1, var2, var11, 0.0F, var7, this.D * var9);
      var1.popPose();
   }

   void w(PoseStack var1, float var2, float var3, float var4, float var5, int var6) {
      if (var6 >>> (int)5079476088028004376L != 0) {
         this.m.submitCustomGeometry(var1, A, NametagsModule::MCqDrFFi);
      }
   }

   void T(PoseStack var1, float var2, float var3, float var4, float var5, int var6) {
      if (var6 >>> 24 != 0) {
         float var9 = Math.max(0.05F, 1.0F / Math.max(this.D, 0.001F));
         this.w(var1, var2, var3, var4, var3 + var9, var6);
         this.w(var1, var2, var5 - var9, var4, var5, var6);
         this.w(var1, var2, var3 + var9, var2 + var9, var5 - var9, var6);
         this.w(var1, var4 - var9, var3 + var9, var4, var5 - var9, var6);
      }
   }

   static int p(float var0) {
      SpeedMineModule.y();
      float var4 = Mth.clamp(var0 - 0.2F, 0.0F, 1.0F);
      float var5 = var0 <= 0.2F ? Mth.clamp(var0 / 0.2F, 0.5F, 1.0F) : 1.0F;
      float var6 = Mth.clamp(2.0F * (1.0F - var4), 0.3F, 1.0F) * var5;
      float var7 = Math.min(2.0F * var4, 1.0F) * var5;
      return ARGB.colorFromFloat(1.0F, var6, var7, 0.3F * var5);
   }

   static int b(int var0) {
      SpeedMineModule.y();
      float var4 = Mth.clamp((var0 - 30.0F) / 120.0F, 0.0F, 1.0F);
      return var4 <= 0.5F ? ARGB.colorFromFloat(1.0F, var4 * 2.0F, 1.0F, 0.0F) : ARGB.colorFromFloat(1.0F, 0.8F, 1.0F - (var4 - 0.5F) * 2.0F, 0.0F);
   }

   static RenderType n(Identifier var0) {
      return e.computeIfAbsent(var0, NametagsModule::kVtHZMKT);
   }

   final Minecraft F() {
      return K;
   }

   static final Minecraft A() {
      return K;
   }

   private boolean dFIzmSDE() {
      return this.u.n(NametagsPage.Colors) && this.Q.v() && this.E.v();
   }

   private boolean HjcVbcQk() {
      return this.u.n(NametagsPage.Targets) && this.v.A(EntityTypes.PLAYER);
   }

   private boolean zpVJsSpz() {
      return this.u.n(NametagsPage.Targets) && this.v.A(EntityTypes.PLAYER);
   }

   private boolean epEoGntx() {
      return this.u.n(NametagsPage.Items) && this.Q.v();
   }

   private boolean LFZnWbMK() {
      return this.u.n(NametagsPage.Items) && this.j.v();
   }

   private boolean dlIxebAx() {
      return this.u.n(NametagsPage.General) && this.S.v();
   }

   private boolean hQyIMrXz() {
      return this.u.n(NametagsPage.General) && this.l.v();
   }

   static String gOvOEeof(String var0) {
      return "Ametium nametag " + var0 + " lights";
   }

   static double IumjGwqa(Vec3 var0, LivingEntity var1) {
      return -var1.position().distanceToSqr(var0);
   }

   static void MCqDrFFi(float var0, float var1, int var2, float var3, float var4, Pose var5, VertexConsumer var6) {
      var6.addVertex(var5, var0, var1, 0.0F).setColor(var2);
      var6.addVertex(var5, var3, var1, 0.0F).setColor(var2);
      var6.addVertex(var5, var3, var4, 0.0F).setColor(var2);
      var6.addVertex(var5, var0, var4, 0.0F).setColor(var2);
   }

   static RenderType kVtHZMKT(Identifier var0) {
      return RenderType.create(
         "ametium_nametag_text",
         RenderSetup.builder(RenderPipelines.TEXT_SEE_THROUGH).withTexture("Sampler0", var0, NametagsModule::xKqMhQad).useLightmap().createRenderSetup()
      );
   }

   static GpuSampler xKqMhQad() {
      return RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
   }
}
