package com.ametium;

import com.ametium.mixin.LivingEntityAccessor;
import com.ametium.mixin.MultiPlayerGameModeAccessor;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemAttributeModifiers.Entry;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class KillAuraModule extends Module {
   final EnumSetting U = (EnumSetting)this.e(new EnumSetting("Page", KillAuraPage.General).c());
   final NumberSetting O = (NumberSetting)this.e(NumberSetting.l("Range", 3.0, 1.0, 6.0));
   final BooleanSetting y = (BooleanSetting)this.e(new BooleanSetting("Custom Delay", false));
   final NumberSetting N = (NumberSetting)this.e(NumberSetting.l("Delay", 0.93, 0.0, 1.0));
   final EnumSetting T = (EnumSetting)this.e(new EnumSetting("Rotate", KillAuraRotate.Silent));
   final EnumSetting S = (EnumSetting)this.e(new EnumSetting("Priority", KillAuraPriority.Distance));
   final BooleanSetting Q = (BooleanSetting)this.e(new BooleanSetting("Wall Check", true));
   final RegistryListSetting f = (RegistryListSetting)this.e(RegistryListSetting.D("Targets", new EntityType[]{EntityTypes.PLAYER}));
   final BooleanSetting E = (BooleanSetting)this.e(new BooleanSetting("Ignore Bots", true));
   final BooleanSetting s = (BooleanSetting)this.e(new BooleanSetting("Ignore Invisibles", false));
   final BooleanSetting p = (BooleanSetting)this.e(new BooleanSetting("Ignore Creative", true));
   final BooleanSetting F = (BooleanSetting)this.e(new BooleanSetting("Ignore Naked", false));
   final BooleanSetting C = (BooleanSetting)this.e(new BooleanSetting("Ignore Friends", true));
   final RegistryListSetting l = (RegistryListSetting)this.e(
      RegistryListSetting.d(
         "Weapons",
         new Item[]{
            Items.WOODEN_SWORD,
            Items.STONE_SWORD,
            Items.IRON_SWORD,
            Items.GOLDEN_SWORD,
            Items.DIAMOND_SWORD,
            Items.NETHERITE_SWORD,
            Items.WOODEN_AXE,
            Items.STONE_AXE,
            Items.IRON_AXE,
            Items.GOLDEN_AXE,
            Items.DIAMOND_AXE,
            Items.NETHERITE_AXE,
            Items.MACE
         }
      )
   );
   final EnumSetting i = (EnumSetting)this.e(new EnumSetting("Switch", SwitchMode.Silent));
   final BooleanSetting Y = (BooleanSetting)this.e(new BooleanSetting("Render", true));
   final ColorSetting t = (ColorSetting)this.e(new ColorSetting("Side Color", 173670550));
   final ColorSetting g = (ColorSetting)this.e(new ColorSetting("Line Color", -10878826));
   LivingEntity w;
   int j = -1;
   boolean D;
   Vec3 e;
   volatile float J = Float.NaN;

   public KillAuraModule() {
      super("KillAura", Category.COMBAT);
      this.O.m(c(this.U, KillAuraPage.General));
      this.y.m(c(this.U, KillAuraPage.General));
      this.N.m(this::DbREonbR);
      this.T.m(c(this.U, KillAuraPage.General));
      this.S.m(c(this.U, KillAuraPage.General));
      this.Q.m(c(this.U, KillAuraPage.General));
      this.f.m(c(this.U, KillAuraPage.Targets));
      this.E.m(c(this.U, KillAuraPage.Targets));
      this.s.m(c(this.U, KillAuraPage.Targets));
      this.p.m(c(this.U, KillAuraPage.Targets));
      this.F.m(c(this.U, KillAuraPage.Targets));
      this.C.m(c(this.U, KillAuraPage.Targets));
      this.l.m(c(this.U, KillAuraPage.Weapons));
      this.i.m(c(this.U, KillAuraPage.Weapons));
      this.Y.m(c(this.U, KillAuraPage.Render));
      this.t.m(c(this.U, KillAuraPage.Render));
      this.g.m(c(this.U, KillAuraPage.Render));
   }

   @Override
   protected void u() {
      this.b();
   }

   @Override
   protected void o() {
      this.b();
   }

   void b() {
      this.w = null;
      this.D = false;
      this.j = -1;
      this.e = null;
   }

   @Override
   public void e() {
      String var3 = SpeedMineModule.y();
      this.D = false;
      this.e = null;
      if (this.L().player != null && this.L().level != null && this.L().gameMode != null && this.L().getConnection() != null && !this.L().player.isSpectator()) {
         this.w = this.v();
         if (this.w != null) {
            this.e = r(this.w, this.L().player.getEyePosition());
            int var4 = this.r();
            if (var4 != -1) {
               if (var4 != this.L().player.getInventory().getSelectedSlot() && this.i.n(SwitchMode.Normal)) {
                  l(var4);
               } else if (this.I(this.L().player.getInventory().getItem(var4), 1)) {
                  this.j = var4;
                  this.D = true;
               }
            }
         }
      } else {
         this.w = null;
      }
   }

   public void w() {
      if (this.D) {
         this.D = false;
         LivingEntity var4 = this.w;
         if (var4 != null && var4.isAlive() && this.L().player != null && this.L().gameMode != null) {
            int var5 = this.j;
            if (var5 >= 0 && var5 <= (int)4581434038320889864L) {
               ItemStack var6 = this.L().player.getInventory().getItem(var5);
               if (this.H(var6) && this.I(var6, 0)) {
                  int var7 = this.L().player.getInventory().getSelectedSlot();
                  boolean var8 = var5 != var7;
                  if (var8) {
                     l(var5);
                  }

                  this.L().gameMode.attack(this.L().player, var4);
                  this.L().player.swing(InteractionHand.MAIN_HAND);
                  if (var8) {
                     l(var7);
                  }
               }
            }
         }
      }
   }

   public float[] t() {
      SpeedMineModule.y();
      Vec3 var4 = this.e;
      if (var4 == null || this.L().player == null || this.w == null) {
         return null;
      } else if (this.T.n(KillAuraRotate.Silent) && !this.D) {
         return null;
      } else {
         float var5 = this.L().getDeltaTracker().getGameTimeDeltaPartialTick(false);
         Vec3 var6 = var4.subtract(this.L().player.getEyePosition(var5));
         double var7 = Math.sqrt(var6.x * var6.x + var6.z * var6.z);
         float var9 = (float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(var6.z, var6.x)) - 90.0);
         float var10 = (float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(-var6.y, var7)));
         float var11 = Float.isNaN(this.J) ? this.L().player.getYRot() : this.J;
         var9 = var11 + Mth.wrapDegrees(var9 - var11);
         return new float[]{var9, Mth.clamp(var10, -90.0F, 90.0F)};
      }
   }

   public void Y(float var1) {
      this.J = var1;
   }

   LivingEntity v() {
      Vec3 var4 = this.L().player.getEyePosition();
      Vec3 var5 = this.L().player.getViewVector(1.0F);
      SpeedMineModule.y();
      LivingEntity var6 = null;
      double var7 = Double.MAX_VALUE;

      for (Entity var10 : this.L().level.entitiesForRendering()) {
         if (var10 instanceof LivingEntity var11 && this.Y(var11)) {
            AABB var12 = var11.getBoundingBox();
            Vec3 var13 = X(var12, var4);
            double var14 = var4.distanceTo(var13);
            if (!(var14 > (Double)this.O.U()) && (!this.Q.v() || this.k(var4, var13))) {
               double var16 = switch (KillAuraSwitchMap.u[((KillAuraPriority)this.S.U()).ordinal()]) {
                  case 1 -> var14;
                  case 2 -> var11.getHealth() + var11.getAbsorptionAmount();
                  case 3 -> Math.toDegrees(Math.acos(Mth.clamp(var5.dot(var12.getCenter().subtract(var4).normalize()), -1.0, 1.0)));
                  default -> throw new MatchException(null, null);
               };
               if (var16 < var7) {
                  var7 = var16;
                  var6 = var11;
               }
            }
         }
      }

      return var6;
   }

   boolean Y(LivingEntity var1) {
      if (var1 != this.L().player && var1.isAlive()) {
         if (!this.f.A(var1.getType())) {
            return false;
         } else if (this.s.v() && var1.isInvisible()) {
            return false;
         } else {
            if (var1 instanceof Player var5) {
               if (var5.isSpectator()) {
                  return false;
               }

               if (this.p.v() && var5.isCreative()) {
                  return false;
               }

               if (this.E.v() && PlayerInfoUtil.h(var5)) {
                  return false;
               }

               if (this.F.v() && !DamageCalculator.L(var5)) {
                  return false;
               }

               if (this.C.v() && FriendManager.B(var5)) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   boolean k(Vec3 var1, Vec3 var2) {
      BlockHitResult var3 = this.L().level.clip(new ClipContext(var1, var2, Block.COLLIDER, Fluid.NONE, this.L().player));
      return var3.getType() != Type.BLOCK;
   }

   static Vec3 r(Entity var0, Vec3 var1) {
      SpeedMineModule.y();
      AABB var5 = var0.getBoundingBox();
      Vec3 var6 = X(var5, var1);
      return var6.distanceToSqr(var1) < 1.0E-4 ? var5.getCenter() : var6;
   }

   static Vec3 X(AABB var0, Vec3 var1) {
      return new Vec3(Mth.clamp(var1.x, var0.minX, var0.maxX), Mth.clamp(var1.y, var0.minY, var0.maxY), Mth.clamp(var1.z, var0.minZ, var0.maxZ));
   }

   boolean H(ItemStack var1) {
      return !var1.isEmpty() && this.l.A(var1.getItem());
   }

   int r() {
      SpeedMineModule.y();
      int var4 = this.L().player.getInventory().getSelectedSlot();
      if (this.i.n(SwitchMode.Off)) {
         return this.H(this.L().player.getMainHandItem()) ? var4 : -1;
      } else {
         int var5 = -1;
         double var6 = -1.0;

         for (int var8 = 0; var8 < (int)4631338070786965513L; var8++) {
            ItemStack var9 = this.L().player.getInventory().getItem(var8);
            if (this.H(var9)) {
               double var10 = this.S(var9);
               if (var10 > var6 + 1.0E-6 || var8 == var4 && var10 >= var6 - 1.0E-6) {
                  var5 = var8;
                  var6 = var10;
               }
            }
         }

         return var5;
      }
   }

   double S(ItemStack var1) {
      double var2 = this.L().player.getAttributeBaseValue(Attributes.ATTACK_DAMAGE) + k(var1, Attributes.ATTACK_DAMAGE);
      double var4 = this.L().player.getAttributeBaseValue(Attributes.ATTACK_SPEED) + k(var1, Attributes.ATTACK_SPEED);
      return var2 * Math.max(var4, 0.1);
   }

   double Z(ItemStack var1) {
      double var2 = this.L().player.getAttributeValue(Attributes.ATTACK_SPEED)
         - k(this.L().player.getMainHandItem(), Attributes.ATTACK_SPEED)
         + k(var1, Attributes.ATTACK_SPEED);
      return 20.0 / Math.max(var2, 0.1);
   }

   boolean I(ItemStack var1, int var2) {
      int var6 = ((LivingEntityAccessor)K.player).ametium$getAttackStrengthTicker() + var2;
      SpeedMineModule.y();
      double var7 = this.Z(var1);
      return this.y.v() ? var6 / var7 >= (Double)this.N.U() : (var6 + 0.5) / var7 >= 0.93;
   }

   static double k(ItemStack var0, Holder var1) {
      if (var0.isEmpty()) {
         return 0.0;
      } else {
         double var5 = 0.0;

         for (Entry var8 : ((ItemAttributeModifiers)var0.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY)).modifiers()) {
            if (var8.attribute().is(var1) && var8.slot().test(EquipmentSlot.MAINHAND) && var8.modifier().operation() == Operation.ADD_VALUE) {
               var5 += var8.modifier().amount();
            }
         }

         return var5;
      }
   }

   static void l(int var0) {
      if (var0 >= 0 && var0 < 9 && K.player.getInventory().getSelectedSlot() != var0) {
         K.player.getInventory().setSelectedSlot(var0);
         ((MultiPlayerGameModeAccessor)K.gameMode).invokeEnsureHasSentCarriedItem();
      }
   }

   @Override
   public void y(LevelRenderContext var1) {
      if (this.Y.v() && this.L().player != null) {
         LivingEntity var5 = this.w;
         if (var5 != null && var5.isAlive()) {
            float var6 = this.L().getDeltaTracker().getGameTimeDeltaPartialTick(false);
            AABB var7 = var5.getBoundingBox().move(var5.getPosition(var6).subtract(var5.position()));
            EspRenderer.S(var1, new EspBox(var7, this.t.X(), this.g.X()), EspShape.Both);
         }
      }
   }

   final Minecraft L() {
      return K;
   }

   static final Minecraft s() {
      return K;
   }

   private boolean DbREonbR() {
      return this.U.n(KillAuraPage.General) && this.y.v();
   }
}
