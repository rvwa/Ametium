package com.ametium;

import com.mojang.authlib.GameProfile;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.function.BiConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class FakePlayerModule extends Module {
   static final EquipmentSlot[] r = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   final StringSetting m = (StringSetting)this.e(new StringSetting("Name", "Ametium", 16));
   final BooleanSetting T = (BooleanSetting)this.e(new BooleanSetting("Armor", true));
   final BooleanSetting Q = (BooleanSetting)this.e(new BooleanSetting("AutoTotem", false));
   RemotePlayer Y;
   int q;
   boolean D;
   int Z;
   Player f;
   int e;
   int z;
   int V;
   Item I;
   boolean i;
   int H;
   int O;
   int b;
   int R;
   float v;
   int A;
   int p;
   int B;
   int C;
   int u;
   int X;
   Map j = new HashMap();
   Map k = new HashMap();

   public FakePlayerModule() {
      super("FakePlayer", Category.RENDER);
      this.x();
   }

   @Override
   protected void u() {
      if (this.V().player != null && this.V().level != null) {
         Objects.requireNonNull(this);
         this.Y = new FakePlayerEntity(this, this.V().level, new GameProfile(UUID.randomUUID(), (String)this.m.U()));
         this.Y.setId(-1337);
         this.Y.snapTo(this.V().player.getX(), this.V().player.getY(), this.V().player.getZ(), this.V().player.getYRot(), this.V().player.getXRot());
         this.Y.yHeadRot = this.V().player.yHeadRot;
         this.Y.yBodyRot = this.V().player.yBodyRot;
         this.f = this.V().player;
         this.e = 0;
         int var4 = this.S();
         this.q = 2;
         this.D = false;
         this.Z = 0;
         this.V = var4 - 1000;
         this.I = this.V().player.getMainHandItem().getItem();
         this.i = false;
         this.H = var4 - 1000;
         this.O = var4 - 1000;
         this.b = var4 - 1000;
         this.R = var4 - 100000;
         this.v = 0.0F;
         this.A = 0;
         this.p = 0;
         this.B = 0;
         this.C = var4;
         this.u = var4;
         this.X = var4;
         this.j = new HashMap();
         this.k = new HashMap();
         this.t();
         this.A();
         this.V().level.addEntity(this.Y);
      }
   }

   @Override
   protected void o() {
      if (this.Y != null) {
         this.Y.discard();
      }

      this.Y = null;
   }

   @Override
   public void e() {
      if (this.Y != null && this.V().player != null && this.V().level != null) {
         if (this.Y.level() != this.V().level) {
            this.E(false);
         } else {
            int var4 = this.S();
            if (this.D) {
               if (var4 - this.Z >= 30) {
                  this.E(false);
               }
            } else {
               Item var5 = this.V().player.getMainHandItem().getItem();
               if (var5 != this.I) {
                  this.I = var5;
                  this.V = var4;
               }

               this.t();
               this.A();
               this.O(var4);
               this.z(var4);
               this.Y(var4);
               this.a(var4);
            }
         }
      }
   }

   int S() {
      if (this.V().player == null) {
         return this.z;
      } else {
         if (this.V().player != this.f) {
            this.e = this.z - this.V().player.tickCount;
            this.f = this.V().player;
         }

         this.z = this.e + this.V().player.tickCount;
         return this.z;
      }
   }

   void t() {
      String var3 = SpeedMineModule.y();
      boolean var4 = !this.Y.getItemBySlot(EquipmentSlot.HEAD).isEmpty();
      if (this.T.v() && !var4) {
         this.Y.setItemSlot(EquipmentSlot.HEAD, this.q(Items.NETHERITE_HELMET, Enchantments.PROTECTION));
         this.Y.setItemSlot(EquipmentSlot.CHEST, this.q(Items.NETHERITE_CHESTPLATE, Enchantments.PROTECTION));
         this.Y.setItemSlot(EquipmentSlot.LEGS, this.q(Items.NETHERITE_LEGGINGS, Enchantments.BLAST_PROTECTION));
         this.Y.setItemSlot(EquipmentSlot.FEET, this.q(Items.NETHERITE_BOOTS, Enchantments.BLAST_PROTECTION));
      } else if (!this.T.v() && var4) {
         for (EquipmentSlot var8 : r) {
            this.Y.setItemSlot(var8, ItemStack.EMPTY);
         }
      }
   }

   void B() {
      int var4 = this.S();
      SpeedMineModule.y();
      float var5 = this.V().player.getAttackStrengthScale(0.5F);
      this.O = var4;
      this.V = var4;
      this.H = var4;
      if (!this.D && this.Y != null) {
         if (this.b == var4) {
            K("vanilla attack ignorado: el respaldo ya contó este clic");
         } else {
            short var10000 = 4025;
            float var10002 = this.Y.getHealth();
            int var6 = this.q;
            float var7 = var10002;
            K("attack via=vanilla charge=" + var5 + " fakeHealth=" + var7 + " totems=" + var6);
            this.F(var5, var4);
         }
      }
   }

   void a(int var1) {
      SpeedMineModule.y();
      boolean var5 = this.V().options.keyAttack.isDown();
      boolean var6 = var5 && !this.i;
      this.i = var5;
      boolean var7 = !var6 && !var5 && this.V().player.swinging && this.V().player.swingTime == 0 && !this.V().options.keyUse.isDown() && var1 - this.H > 1;
      if (var6 || var7) {
         if (this.V().gui.screen() == null) {
            this.H = var1;
            if (var1 - this.O > 1) {
               if (!(this.V().hitResult instanceof EntityHitResult var8 && var8.getEntity() == this.Y)) {
                  if (this.R()) {
                     float var15 = this.W(var1);
                     String var10000 = var6 ? "key" : "swing";
                     String var10001 = s(this.V().hitResult);
                     float var10003 = this.Y.getHealth();
                     int var10 = this.q;
                     float var11 = var10003;
                     String var13 = var10001;
                     String var14 = var10000;
                     K("attack via=fallback(" + var14 + ") vanillaTarget=" + var13 + " charge=" + var15 + " fakeHealth=" + var11 + " totems=" + var10);
                     this.b = var1;
                     this.F(var15, var1);
                     this.V = var1;
                  } else if (this.V().hitResult == null || this.V().hitResult.getType() != Type.BLOCK) {
                     this.V = var1;
                  }
               }
            }
         }
      }
   }

   float W(int var1) {
      float var2 = this.V().player.getCurrentItemAttackStrengthDelay();
      return Mth.clamp((var1 - this.V + 0.5F) / var2, 0.0F, 1.0F);
   }

   boolean R() {
      SpeedMineModule.y();
      if (this.V().hitResult instanceof EntityHitResult var4 && var4.getEntity() == this.Y) {
         return true;
      } else {
         Vec3 var9 = this.V().player.getEyePosition();
         Vec3 var10 = var9.add(this.V().player.getViewVector(1.0F).scale(this.V().player.entityInteractionRange()));
         AABB var6 = this.Y.getBoundingBox().inflate(this.Y.getPickRadius());
         Vec3 var7 = var6.contains(var9) ? var9 : (Vec3)var6.clip(var9, var10).orElse(null);
         if (var7 == null) {
            return false;
         } else {
            BlockHitResult var8 = this.V().level.clip(new ClipContext(var9, var10, Block.OUTLINE, Fluid.NONE, this.V().player));
            return var8.getType() == Type.MISS || var8.getLocation().distanceToSqr(var9) >= var7.distanceToSqr(var9);
         }
      }
   }

   void F(float var1, int var2) {
      SpeedMineModule.y();
      LocalPlayer var6 = this.V().player;
      ItemStack var7 = var6.getMainHandItem();
      float var8 = this.H(var6, var7);
      float var9 = this.N(var7);
      var8 *= 0.2F + var1 * var1 * 0.8F;
      var9 *= var1;
      if (!(var8 <= 0.0F) || !(var9 <= 0.0F)) {
         boolean var10 = var1 > 0.9F;
         boolean var11 = var10 && var6.isSprinting();
         if (var11) {
            this.p(var6, SoundEvents.PLAYER_ATTACK_KNOCKBACK, 1.0F, 1.0F);
         }

         float var12 = (float)var6.fallDistance;
         boolean var13 = var7.is(Items.MACE) && var12 > 1.5F && !var6.isFallFlying();
         if (var13) {
            var8 += this.h(var7, var12);
         }

         boolean var14 = var10
            && var12 > 0.0F
            && !var6.onGround()
            && !var6.onClimbable()
            && !var6.isInWater()
            && !var6.hasEffect(MobEffects.BLINDNESS)
            && !var6.isPassenger()
            && !var6.isSprinting();
         if (var14) {
            var8 *= 1.5F;
         }

         float var15 = var8 + var9;
         boolean var16 = var10 && !var14 && !var11 && var6.onGround() && var7.is(ItemTags.SWORDS);
         K(
            String.format(
               "  weapon=%s charge=%.3f base=%.2f enchant=%.2f crit=%b smash=%b sprint=%b total=%.2f",
               var7.getItem(),
               var1,
               var8,
               var9,
               var14,
               var13,
               var11,
               var15
            )
         );
         boolean var17 = this.L(var15, FakeDamageType.MELEE, var7, var2);
         if (!var17) {
            this.p(var6, SoundEvents.PLAYER_ATTACK_NODAMAGE, 1.0F, 1.0F);
         } else {
            if (var16) {
               this.p(var6, SoundEvents.PLAYER_ATTACK_SWEEP, 1.0F, 1.0F);
            }

            if (var14) {
               this.p(var6, SoundEvents.PLAYER_ATTACK_CRIT, 1.0F, 1.0F);
               var6.crit(this.Y);
            }

            if (!var14 && !var16) {
               this.p(var6, var10 ? SoundEvents.PLAYER_ATTACK_STRONG : SoundEvents.PLAYER_ATTACK_WEAK, 1.0F, 1.0F);
            }

            if (var9 > 0.0F) {
               var6.magicCrit(this.Y);
            }

            if (var13) {
               this.p(this.Y, var12 > 5.0F ? SoundEvents.MACE_SMASH_GROUND_HEAVY : SoundEvents.MACE_SMASH_GROUND, 1.0F, 1.0F);
               var6.resetFallDistance();
            }

            int var18 = this.S(Enchantments.FIRE_ASPECT, var7);
            if (var18 > 0 && !this.D) {
               this.L(var18 * 80, var2);
            }
         }
      }
   }

   float H(Player var1, ItemStack var2) {
      long var3 = 54565764124695L;
      SpeedMineModule.y();
      AttributeInstance var6 = var1.getAttribute(Attributes.ATTACK_DAMAGE);
      double var7 = var6 != null ? var6.getBaseValue() : 1.0;
      double[] var9 = new double[3];
      double[] var10 = new double[]{1.0};
      BiConsumer var11 = FakePlayerModule::ViIJAIZb;
      var2.forEachModifier(EquipmentSlot.MAINHAND, var11);

      for (MobEffectInstance var13 : var1.getActiveEffects()) {
         ((MobEffect)var13.getEffect().value()).createModifiers(var13.getAmplifier(), var11);
      }

      double var15 = var7 + var9[0];
      short var10000 = 18486;
      var15 += var15 * var9[1];
      long var10001 = 980217876498315992L ^ var3;
      var15 *= var10[0];
      float var14 = (float)Mth.clamp(var15, 0.0, 2048.0);
      K(String.format("  attackDamage=%.2f (atributo del cliente=%.2f)", var14, var1.getAttributeValue(Attributes.ATTACK_DAMAGE)));
      return var14;
   }

   void L(int var1, int var2) {
      SpeedMineModule.y();
      double var6 = 0.0;

      for (EquipmentSlot var11 : r) {
         var6 += 0.15 * this.S(Enchantments.FIRE_PROTECTION, this.Y.getItemBySlot(var11));
      }

      var1 = (int)Math.floor(var1 * Math.max(0.0, 1.0 - var6));
      if (var1 > 0) {
         int var13 = this.u - var2;
         if (var1 > var13) {
            boolean var14 = var13 > 0;
            this.u = var2 + var1;
            if (!var14) {
               this.X = var2 - 1;
            }
         }
      }
   }

   void z(int var1) {
      SpeedMineModule.y();

      for (int var5 = this.X + 1; var5 <= var1 && !this.D; var5++) {
         int var6 = this.u - var5;
         if (var6 > 0 && var6 % 20 == 0) {
            this.L(1.0F, FakeDamageType.FIRE, null, var5);
         }
      }

      this.X = Math.max(this.X, var1);
      this.Y.setSharedFlagOnFire(!this.D && this.u > var1);
   }

   void Y(int var1) {
      SpeedMineModule.y();
      HashMap var5 = new HashMap();

      for (Entity var7 : this.V().level.entitiesForRendering()) {
         if (var7 instanceof EndCrystal) {
            var5.put(var7.getId(), var7.position());
         }
      }

      this.j.forEach(FakePlayerModule::LFqfgRKX);
      this.j = var5;
      this.k.forEach(FakePlayerModule::NmtVQUbb);
      HashMap var11 = new HashMap();
      BlockPos var12 = this.V().player.blockPosition();

      for (BlockPos var9 : BlockPos.betweenClosed(var12.offset(-8, -6, -8), var12.offset(8, 6, 8))) {
         BlockState var10 = this.V().level.getBlockState(var9);
         if (var10.is(Blocks.RESPAWN_ANCHOR)) {
            var11.put(var9.immutable(), (Integer)var10.getValue(RespawnAnchorBlock.CHARGE));
         }
      }

      this.k = var11;
   }

   void B(Vec3 var1, float var2, int var3) {
      if (!this.D) {
         double var7 = var2 * 2.0F;
         double var9 = Math.sqrt(this.Y.distanceToSqr(var1)) / var7;
         if (!(var9 > 1.0)) {
            double var11 = (1.0 - var9) * this.k(var1);
            float var13 = (float)((var11 * var11 + var11) / 2.0 * 7.0 * var7 + 1.0);
            var13 = this.b(var13);
            if (var13 > 0.0F) {
               this.L(var13, FakeDamageType.EXPLOSION, null, var3);
            }
         }
      }
   }

   float b(float var1) {
      Difficulty var2 = this.V().level.getDifficulty();

      return switch (FakePlayerSwitchMap.q[var2.ordinal()]) {
         case 1 -> 0.0F;
         case 2 -> Math.min(var1 / 2.0F + 1.0F, var1);
         case 3 -> var1 * 1.5F;
         default -> var1;
      };
   }

   float k(Vec3 var1) {
      AABB var5 = this.Y.getBoundingBox();
      double var6 = 1.0 / ((var5.maxX - var5.minX) * 2.0 + 1.0);
      double var8 = 1.0 / ((var5.maxY - var5.minY) * 2.0 + 1.0);
      SpeedMineModule.y();
      double var10 = 1.0 / ((var5.maxZ - var5.minZ) * 2.0 + 1.0);
      double var12 = (1.0 - Math.floor(1.0 / var6) * var6) / 2.0;
      double var14 = (1.0 - Math.floor(1.0 / var10) * var10) / 2.0;
      int var16 = 0;
      int var17 = 0;

      for (double var18 = 0.0; var18 <= 1.0; var18 += var6) {
         for (double var20 = 0.0; var20 <= 1.0; var20 += var8) {
            for (double var22 = 0.0; var22 <= 1.0; var22 += var10) {
               Vec3 var24 = new Vec3(
                  Mth.lerp(var18, var5.minX, var5.maxX) + var12, Mth.lerp(var20, var5.minY, var5.maxY), Mth.lerp(var22, var5.minZ, var5.maxZ) + var14
               );
               ClipContext var25 = new ClipContext(var24, var1, Block.COLLIDER, Fluid.NONE, this.Y);
               if (this.V().level.clip(var25).getType() == Type.MISS) {
                  var16++;
               }

               var17++;
            }
         }
      }

      return var17 == 0 ? 0.0F : (float)var16 / var17;
   }

   boolean L(float var1, FakeDamageType var2, ItemStack var3, int var4) {
      String var7 = SpeedMineModule.y();
      if (this.D) {
         return false;
      } else {
         K(String.format("hurt raw=%.2f kind=%s windowLeft=%dt lastHitDamage=%.2f", var1, var2, Math.max(0, 10 - (var4 - this.R)), this.v));
         if (var2 == FakeDamageType.FIRE && var4 < this.C) {
            return false;
         } else {
            float var8;
            boolean var9;
            if (var4 - this.R < 10) {
               if (var1 <= this.v) {
                  return false;
               }

               var8 = var1 - this.v;
               this.v = var1;
               var9 = false;
            } else {
               var8 = var1;
               this.v = var1;
               this.R = var4;
               var9 = true;
            }

            if (var9) {
               this.Y.handleDamageEvent(this.I(var2));
               SoundEvent var10 = var2 == FakeDamageType.FIRE ? SoundEvents.PLAYER_HURT_ON_FIRE : SoundEvents.PLAYER_HURT;
               this.p(this.Y, var10, 1.0F, 1.0F + (this.V().player.getRandom().nextFloat() - this.V().player.getRandom().nextFloat()) * 0.2F);
            }

            float var12 = this.H(var8, var2, var3);
            float var11 = this.Y.getAbsorptionAmount();
            this.Y.setAbsorptionAmount(Math.max(0.0F, var11 - var12));
            short var10000 = 31699;
            this.Y.setHealth(Math.max(0.0F, this.Y.getHealth() - Math.max(0.0F, var12 - var11)));
            K(
               String.format(
                  "  -> applied=%.2f afterArmor=%.2f health=%.2f absorption=%.2f newHit=%b",
                  var8,
                  var12,
                  this.Y.getHealth(),
                  this.Y.getAbsorptionAmount(),
                  var9
               )
            );
            if (this.Y.getHealth() <= 0.0F) {
               if (this.q <= 0 && !this.Q.v()) {
                  this.i(var4);
               } else {
                  this.s(var4);
               }
            }

            return true;
         }
      }
   }

   DamageSource I(FakeDamageType var1) {
      return switch (FakePlayerSwitchMap3.x[var1.ordinal()]) {
         case 1 -> this.V().level.damageSources().playerAttack(this.V().player);
         case 2 -> this.V().level.damageSources().explosion(null, null);
         case 3 -> this.V().level.damageSources().onFire();
         default -> throw new MatchException(null, null);
      };
   }

   float H(float var1, FakeDamageType var2, ItemStack var3) {
      if (var2 != FakeDamageType.FIRE && this.T.v()) {
         float var7 = Mth.clamp(20.0F - var1 / (2.0F + 12.0F / 4.0F), 20.0F * 0.2F, 20.0F) / 25.0F;
         if (var3 != null) {
            var7 = Mth.clamp(var7 - 0.15F * this.S(Enchantments.BREACH, var3), 0.0F, 1.0F);
         }

         var1 *= 1.0F - var7;
      }

      int var13 = 0;

      for (EquipmentSlot var11 : r) {
         ItemStack var12 = this.Y.getItemBySlot(var11);
         var13 += this.S(Enchantments.PROTECTION, var12);
         if (var2 == FakeDamageType.EXPLOSION) {
            var13 += 2 * this.S(Enchantments.BLAST_PROTECTION, var12);
         }

         if (var2 == FakeDamageType.FIRE) {
            var13 += 2 * this.S(Enchantments.FIRE_PROTECTION, var12);
         }
      }

      return Math.max(0.0F, var1 * (1.0F - Mth.clamp(var13, 0, 20) / 25.0F));
   }

   void s(int var1) {
      if (!this.Q.v()) {
         this.q--;
      }

      if (this.Y.getMainHandItem().is(Items.TOTEM_OF_UNDYING)) {
         this.Y.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
      } else {
         this.Y.setItemInHand(InteractionHand.OFF_HAND, ItemStack.EMPTY);
      }

      this.Y.setHealth(1.0F);
      this.P(8.0F);
      this.B = var1 + 100;
      this.A = var1 + 900;
      this.p = var1 + 25;
      this.C = var1 + 800;
      new ClientboundEntityEventPacket(this.Y, (byte)35).handle(this.V().getConnection());
   }

   void P(float var1) {
      String var4 = SpeedMineModule.y();
      AttributeInstance var5 = this.Y.getAttribute(Attributes.MAX_ABSORPTION);
      if (var5 != null) {
         var5.setBaseValue(var1);
      }

      this.Y.setAbsorptionAmount(var1);
   }

   void i(int var1) {
      this.D = true;
      this.Z = var1;
      this.Y.setHealth(0.0F);
      this.Y.setSharedFlagOnFire(false);
      this.p(this.Y, SoundEvents.PLAYER_DEATH, 1.0F, 1.0F);
   }

   void O(int var1) {
      String var4 = SpeedMineModule.y();
      if (this.B != 0 && var1 >= this.B) {
         this.P(0.0F);
         this.B = 0;
      }

      if (this.A != 0) {
         while (this.p <= var1 && this.p <= this.A) {
            this.Y.setHealth(Math.min(this.Y.getMaxHealth(), this.Y.getHealth() + 1.0F));
            this.p += (int)-399947410438094823L;
         }

         if (var1 >= this.A) {
            this.A = 0;
         }
      }
   }

   void A() {
      if (this.Q.v() && this.q < 2) {
         this.q = (int)-4020982175317884926L;
      }

      this.q(InteractionHand.OFF_HAND, this.q >= 1);
      this.q(InteractionHand.MAIN_HAND, this.q >= 2);
   }

   void q(InteractionHand var1, boolean var2) {
      SpeedMineModule.y();
      boolean var6 = this.Y.getItemInHand(var1).is(Items.TOTEM_OF_UNDYING);
      if (var2 && !var6) {
         this.Y.setItemInHand(var1, new ItemStack(Items.TOTEM_OF_UNDYING));
      } else if (!var2 && var6) {
         this.Y.setItemInHand(var1, ItemStack.EMPTY);
      }
   }

   void p(Entity var1, SoundEvent var2, float var3, float var4) {
      this.V().level.playSound(this.V().player, var1.getX(), var1.getY(), var1.getZ(), var2, SoundSource.PLAYERS, var3, var4);
   }

   static void K(String var0) {
   }

   static String s(HitResult var0) {
      if (var0 == null) {
         return "null";
      } else {
         return var0 instanceof EntityHitResult var4 ? "entity#" + var4.getEntity().getId() : var0.getType().toString();
      }
   }

   ItemStack q(Item var1, ResourceKey var2) {
      ItemStack var3 = new ItemStack(var1);
      this.d(var2).ifPresent(FakePlayerModule::aAJusbOC);
      return var3;
   }

   float N(ItemStack var1) {
      int var2 = this.S(Enchantments.SHARPNESS, var1);
      return var2 > 0 ? 0.5F * var2 + 0.5F : 0.0F;
   }

   float h(ItemStack var1, float var2) {
      float var6 = var2 <= 3.0F ? 4.0F * var2 : (var2 <= 8.0F ? 12.0F + 2.0F * (var2 - 3.0F) : 22.0F + (var2 - 8.0F));
      return var6 + this.S(Enchantments.DENSITY, var1) * 0.5F * var2;
   }

   int S(ResourceKey var1, ItemStack var2) {
      return var2 != null && !var2.isEmpty() ? this.d(var1).map(FakePlayerModule::CMstgFzs).orElse(0) : 0;
   }

   Optional d(ResourceKey var1) {
      return this.V().level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(var1);
   }

   final Minecraft V() {
      return K;
   }

   static void NmtVQUbb(FakePlayerModule var0, int var1, BlockPos var2, Integer var3) {
      if (var3 > 0) {
         BlockState var7 = var0.V().level.getBlockState(var2);
         if (!var7.is(Blocks.RESPAWN_ANCHOR) || (Integer)var7.getValue(RespawnAnchorBlock.CHARGE) == 0) {
            var0.B(Vec3.atCenterOf(var2), 5.0F, var1);
         }
      }
   }

   static void LFqfgRKX(Map var0, FakePlayerModule var1, int var2, Integer var3, Vec3 var4) {
      if (!var0.containsKey(var3)) {
         var1.B(var4, 6.0F, var2);
      }
   }

   static Integer CMstgFzs(ItemStack var0, Reference var1) {
      return EnchantmentHelper.getItemEnchantmentLevel(var1, var0);
   }

   static void aAJusbOC(ItemStack var0, Reference var1) {
      var0.enchant(var1, 4);
   }

   static void ViIJAIZb(double[] var0, double[] var1, Holder var2, AttributeModifier var3) {
      if (var2.value() == Attributes.ATTACK_DAMAGE.value()) {
         switch (FakePlayerSwitchMap2.X[var3.operation().ordinal()]) {
            case 1:
               var0[0] += var3.amount();
               break;
            case 2:
               var0[1] += var3.amount();
               break;
            case 3:
               var1[0] *= 1.0 + var3.amount();
         }
      }
   }
}
