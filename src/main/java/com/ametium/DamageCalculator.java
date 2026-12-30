package com.ametium;

import java.lang.invoke.MethodHandles;
import java.util.Collection;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.CombatRules;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlocksAttacks;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class DamageCalculator {
   static final Minecraft l;
   static final int Z;

   DamageCalculator() {
   }

   public static float r(Vec3 var0, LivingEntity var1) {
      return A(var0, var1, var1.getBoundingBox());
   }

   public static float A(Vec3 var0, LivingEntity var1, AABB var2) {
      return g(var0, var1, var2, 6.0, true, List.of(), null, false);
   }

   public static float h(Vec3 var0, LivingEntity var1) {
      return g(var0, var1, var1.getBoundingBox(), 5.0, true, List.of(), null, false);
   }

   public static float g(Vec3 var0, LivingEntity var1, AABB var2, double var3, boolean var5, Collection var6, BlockPos var7, boolean var8) {
      if (l.player == var1 && l.player.isCreative()) {
         return 0.0F;
      } else {
         Vec3 var12 = new Vec3(Mth.lerp(0.5, var2.minX, var2.maxX), var2.minY, Mth.lerp(0.5, var2.minZ, var2.maxZ));
         double var13 = var3 * 2.0;
         double var15 = var12.distanceTo(var0) / var13;
         if (var15 > 1.0) {
            return 0.0F;
         } else {
            float var17 = R(var0, var1, var2, var6, var7, var5);
            double var18 = (1.0 - var15) * var17;
            double var20 = var18 * var18 + var18;
            double var22 = var20 / 2.0 * 7.0 * var13;
            float var24 = (float)(var22 + 1.0);
            var24 = o(var24);
            var24 = J(var1, var24, var8);
            var24 = f(var1, var0, var24);
            return Math.max(var24, 0.0F);
         }
      }
   }

   public static float R(Vec3 var0, Entity var1, AABB var2, Collection var3, BlockPos var4, boolean var5) {
      SpeedMineModule.y();
      double var9 = 1.0 / ((var2.maxX - var2.minX) * 2.0 + 1.0);
      double var11 = 1.0 / ((var2.maxY - var2.minY) * 2.0 + 1.0);
      double var13 = 1.0 / ((var2.maxZ - var2.minZ) * 2.0 + 1.0);
      if (!(var9 < 0.0) && !(var11 < 0.0) && !(var13 < 0.0)) {
         double var15 = (1.0 - Math.floor(1.0 / var9) * var9) / 2.0;
         double var17 = (1.0 - Math.floor(1.0 / var13) * var13) / 2.0;
         CollisionContext var19 = CollisionContext.of(var1);
         int var20 = 0;
         int var21 = 0;

         for (double var22 = 0.0; var22 <= 1.0; var22 += var9) {
            for (double var24 = 0.0; var24 <= 1.0; var24 += var11) {
               for (double var26 = 0.0; var26 <= 1.0; var26 += var13) {
                  double var28 = Mth.lerp(var22, var2.minX, var2.maxX) + var15;
                  double var30 = Mth.lerp(var24, var2.minY, var2.maxY);
                  double var32 = Mth.lerp(var26, var2.minZ, var2.maxZ) + var17;
                  Vec3 var34 = new Vec3(var28, var30, var32);
                  if (Q(var34, var0, var19, var3, var4, var5).getType() == Type.MISS) {
                     var20++;
                  }

                  var21++;
               }
            }
         }

         return (float)var20 / var21;
      } else {
         return 0.0F;
      }
   }

   static BlockHitResult Q(Vec3 var0, Vec3 var1, CollisionContext var2, Collection var3, BlockPos var4, boolean var5) {
      ExposureRaycast var6 = new ExposureRaycast(var0, var1, var2, var3, var4, var5);
      return (BlockHitResult)BlockGetter.traverseBlocks(var0, var1, var6, DamageCalculator::ALCFqmBI, DamageCalculator::TmMaMuKG);
   }

   public static float J(LivingEntity var0, float var1, boolean var2) {
      DamageSource var6 = l.level.damageSources().explosion((Explosion)null);
      SpeedMineModule.y();
      float var7 = var0.getArmorValue();
      float var8 = (float)var0.getAttributeValue(Attributes.ARMOR_TOUGHNESS);
      var1 = CombatRules.getDamageAfterAbsorb(var0, var1, var6, var7, var8);
      if (var0.hasEffect(MobEffects.RESISTANCE) || var2) {
         MobEffectInstance var9 = var0.getEffect(MobEffects.RESISTANCE);
         float var10 = var9 != null ? var9.getAmplifier() : 1.0F;
         float var11 = var10 + 1.0F;
         var1 = var1 * (25.0F - var11 * 5.0F) / 25.0F;
      }

      int var19 = 0;
      if (var0 instanceof Player) {
         int var20 = 1;
         Holder var21 = F(Enchantments.PROTECTION);
         Holder var12 = F(Enchantments.BLAST_PROTECTION);

         for (ItemStack var14 : j(var0)) {
            if (!var14.isEmpty()) {
               if (var14.is(ItemTags.HEAD_ARMOR)) {
                  var20--;
               }

               int var15 = var12 != null ? EnchantmentHelper.getItemEnchantmentLevel(var12, var14) * 2 : 0;
               int var16 = var21 != null ? EnchantmentHelper.getItemEnchantmentLevel(var21, var14) : 0;
               var19 += var15 + var16;
               var20++;
            }
         }

         if (var2) {
            var19 = (int)(var20 / 4.0F * 20.0F);
         }
      }

      if (var19 > 20) {
         var19 = 20;
      }

      var1 *= 1.0F - var19 / 25.0F;
      return var1 < 0.0F ? 0.0F : var1;
   }

   static Holder F(ResourceKey var0) {
      return (Holder)l.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(var0).orElse(null);
   }

   static float f(LivingEntity var0, Vec3 var1, float var2) {
      if (!var0.isUsingItem()) {
         return var2;
      } else {
         BlocksAttacks var6 = (BlocksAttacks)var0.getUseItem().get(DataComponents.BLOCKS_ATTACKS);
         if (var6 == null) {
            return var2;
         } else {
            DamageSource var7 = l.level.damageSources().explosion((Explosion)null);
            Vec3 var8 = var0.calculateViewVector(0.0F, var0.getYHeadRot());
            Vec3 var9 = var1.subtract(var0.position());
            var9 = new Vec3(var9.x, 0.0, var9.z).normalize();
            double var10 = Math.acos(var9.dot(var8));
            return var6.resolveBlockedDamage(var7, var2, var10);
         }
      }
   }

   public static float o(float var0) {
      return switch (DamageCalculatorSwitchMap.m[l.level.getDifficulty().ordinal()]) {
         case 1 -> 0.0F;
         case 2 -> Math.min(var0 / 2.0F + 1.0F, var0);
         case 3 -> var0 * 1.5F;
         default -> var0;
      };
   }

   public static boolean L(LivingEntity var0) {
      if (var0 instanceof Player) {
         for (ItemStack var5 : j(var0)) {
            if (!var5.isEmpty()) {
               return true;
            }
         }
      }

      return false;
   }

   public static List j(LivingEntity var0) {
      return List.of(
         var0.getItemBySlot(EquipmentSlot.HEAD),
         var0.getItemBySlot(EquipmentSlot.CHEST),
         var0.getItemBySlot(EquipmentSlot.LEGS),
         var0.getItemBySlot(EquipmentSlot.FEET)
      );
   }

   public static boolean i(BlockPos var0) {
      SpeedMineModule.y();
      Block var4 = l.level.getBlockState(var0).getBlock();
      return var4 == Blocks.BEDROCK || var4 == Blocks.OBSIDIAN;
   }

   static {
      long var2 = ZkmKeys.a(-5324990315056234136L, 6450983709373938102L, MethodHandles.lookup().lookupClass()).a(41485084796489L) ^ 2097895711049L;
      Cipher var4;
      Cipher var10000 = var4 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var5 = 1; var5 < 8; var5++) {
         var10003[var5] = (byte)(var2 << var5 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var6 = -3623846154130967232L;
      byte[] var8 = var4.doFinal(
         new byte[]{
            (byte)(var6 >>> 56),
            (byte)(var6 >>> 48),
            (byte)(var6 >>> 40),
            (byte)(var6 >>> 32),
            (byte)(var6 >>> 24),
            (byte)(var6 >>> 16),
            (byte)(var6 >>> 8),
            (byte)var6
         }
      );
      long var9 = (var8[0] & 255L) << 56
         | (var8[1] & 255L) << 48
         | (var8[2] & 255L) << 40
         | (var8[3] & 255L) << 32
         | (var8[4] & 255L) << 24
         | (var8[5] & 255L) << 16
         | (var8[6] & 255L) << 8
         | var8[7] & 255L;
      byte var10001 = -1;
      long var0 = var9;
      Z = (int)var0;
      l = Minecraft.getInstance();
   }

   static BlockHitResult TmMaMuKG(ExposureRaycast var0) {
      return BlockHitResult.miss(
         var0.e, Direction.getApproximateNearest(var0.F.x - var0.e.x, var0.F.y - var0.e.y, var0.F.z - var0.e.z), BlockPos.containing(var0.e)
      );
   }

   static BlockHitResult ALCFqmBI(ExposureRaycast var0, BlockPos var1) {
      SpeedMineModule.y();
      BlockState var5 = l.level.getBlockState(var1);
      int var6 = var0.y(var1, var5);
      if (var6 == 1) {
         var5 = Blocks.AIR.defaultBlockState();
      } else if (var6 == 2) {
         var5 = Blocks.BEDROCK.defaultBlockState();
      }

      VoxelShape var7 = net.minecraft.world.level.ClipContext.Block.COLLIDER.get(var5, l.level, var1, var0.z);
      return l.level.clipWithInteractionOverride(var0.F, var0.e, var1, var7, var5);
   }
}
