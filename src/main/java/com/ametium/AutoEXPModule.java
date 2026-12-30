package com.ametium;

import com.ametium.mixin.MultiPlayerGameModeAccessor;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;

public class AutoEXPModule extends Module {
   static final EquipmentSlot[] j = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   static final EquipmentSlot[] h = new EquipmentSlot[]{
      EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND, EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
   };
   final EnumSetting Q = (EnumSetting)this.e(new EnumSetting("Mode", AutoEXPMode.Silent));
   final NumberSetting B = (NumberSetting)this.e(NumberSetting.X("Delay", 0, 0, 5));
   final NumberSetting v = (NumberSetting)this.e(NumberSetting.X("Min Durability", 70, 1, 99));
   final NumberSetting w = (NumberSetting)this.e(NumberSetting.X("Max Durability", 100, 2, 100));
   final BooleanSetting A = (BooleanSetting)this.e(new BooleanSetting("Pause Air", false));
   final BooleanSetting f = (BooleanSetting)this.e(new BooleanSetting("Rotate", true));
   final BooleanSetting p = (BooleanSetting)this.e(new BooleanSetting("Inventory", false));
   final NumberSetting l = (NumberSetting)this.e(NumberSetting.X("Bottle Slot", 9, 1, 9));
   boolean D;
   double q;
   long O;
   long x;
   final ItemStack[] r = new ItemStack[h.length];
   final int[] V = new int[h.length];
   int F = -1;
   int R = -1;
   int U = -1;

   public AutoEXPModule() {
      super("AutoEXP", Category.COMBAT);
      this.l.m(this.p::v);
   }

   @Override
   protected void u() {
      SpeedMineModule.y();
      this.D = false;
      this.q = 0.0;
      this.x = 0L;
      this.F = -1;
      this.U = -1;
      Arrays.fill(this.r, null);
      this.R = this.z().player == null ? -1 : this.z().player.getInventory().getSelectedSlot();
   }

   @Override
   protected void o() {
      if (this.z().player != null && this.z().gameMode != null && this.R != -1) {
         if (this.Q.n(AutoEXPMode.Normal) && this.z().player.getInventory().getSelectedSlot() != this.R) {
            B(this.R);
         }

         this.R = -1;
      }
   }

   @Override
   public void e() {
      String var3 = SpeedMineModule.y();
      if (K.player != null && K.level != null && K.gameMode != null && K.getConnection() != null) {
         this.w();
         if (!K.player.isSpectator() && !this.i()) {
            double var4 = this.P();
            if (var4 <= 0.0) {
               this.D = false;
               this.q = 0.0;
            } else {
               if (!this.D) {
                  if (this.K() > this.v.c()) {
                     return;
                  }

                  this.D = true;
               }

               if (!(this.q + 3.5 >= var4)) {
                  if (System.currentTimeMillis() - this.x >= this.B.c() * 50L) {
                     if (this.p.v()) {
                        this.H();
                     }

                     int var7 = -1;
                     InteractionHand var6;
                     if (K.player.getMainHandItem().is(Items.EXPERIENCE_BOTTLE)) {
                        var6 = InteractionHand.MAIN_HAND;
                        this.U = K.player.getInventory().getSelectedSlot();
                     } else if (K.player.getOffhandItem().is(Items.EXPERIENCE_BOTTLE)) {
                        var6 = InteractionHand.OFF_HAND;
                     } else {
                        var7 = this.h();
                        if (var7 == -1) {
                           return;
                        }

                        var6 = InteractionHand.MAIN_HAND;
                        this.U = var7;
                     }

                     int var8 = K.player.getInventory().getSelectedSlot();
                     if (var7 != -1) {
                        B(var7);
                     }

                     float var9 = K.player.getYRot();
                     float var10 = this.f.v() ? 90.0F : K.player.getXRot();
                     ((MultiPlayerGameModeAccessor)K.gameMode).invokeStartPrediction(K.level, AutoEXPModule::VwFnvHAU);
                     K.player.swing(var6);
                     if (var7 != -1 && this.Q.n(AutoEXPMode.Silent)) {
                        B(var8);
                     }

                     long var11 = System.currentTimeMillis();
                     if (this.q <= 0.0) {
                        this.O = var11;
                     }

                     this.q += 7.0;
                     this.x = var11;
                  }
               }
            }
         }
      }
   }

   void w() {
      SpeedMineModule.y();
      double var4 = 0.0;

      for (int var6 = 0; var6 < h.length; var6++) {
         ItemStack var7 = this.z().player.getItemBySlot(h[var6]);
         int var8 = var7.isDamageableItem() ? var7.getDamageValue() : 0;
         if (this.r[var6] != null && ItemStack.isSameItem(this.r[var6], var7) && var8 < this.V[var6]) {
            var4 += (this.V[var6] - var8) / 2.0;
         }

         this.r[var6] = var7.copy();
         this.V[var6] = var8;
      }

      int var9 = this.z().player.totalExperience;
      if (this.F >= 0 && var9 > this.F) {
         var4 += var9 - this.F;
      }

      this.F = var9;
      long var10 = System.currentTimeMillis();
      if (var4 > 0.0) {
         this.q = Math.max(0.0, this.q - var4);
         this.O = var10;
      } else if (this.q > 0.0 && var10 - this.O > 1500L + PlayerInfoUtil.t(this.z().player)) {
         this.q = 0.0;
      }
   }

   void H() {
      if (!this.z().player.getOffhandItem().is(Items.EXPERIENCE_BOTTLE) && this.h() == -1) {
         for (int var4 = 9; var4 < 36; var4++) {
            if (this.z().player.getInventory().getItem(var4).is(Items.EXPERIENCE_BOTTLE)) {
               int var5 = Math.clamp(this.U != -1 ? this.U : this.l.c() - 1, 0, 8);
               this.z().gameMode.handleContainerInput(this.z().player.inventoryMenu.containerId, var4, var5, ContainerInput.SWAP, this.z().player);
               this.U = var5;
               return;
            }
         }
      }
   }

   boolean i() {
      if (this.z().player.isFallFlying()) {
         return true;
      } else if (!this.A.v()) {
         return false;
      } else {
         HitResult var4 = this.z().hitResult;
         return var4 != null && var4.getType() != Type.MISS
            ? var4 instanceof BlockHitResult var5 && this.z().level.getBlockState(var5.getBlockPos()).canBeReplaced()
            : true;
      }
   }

   double K() {
      double var4 = 100.0;

      for (EquipmentSlot var9 : j) {
         ItemStack var10 = this.z().player.getItemBySlot(var9);
         if (w(var10)) {
            var4 = Math.min(var4, 100.0 * (var10.getMaxDamage() - var10.getDamageValue()) / var10.getMaxDamage());
         }
      }

      return var4;
   }

   double P() {
      int var4 = Math.max(this.w.c(), this.v.c() + 1);
      double var5 = 0.0;

      for (EquipmentSlot var10 : j) {
         ItemStack var11 = this.z().player.getItemBySlot(var10);
         if (w(var11)) {
            double var12 = var11.getDamageValue() - var11.getMaxDamage() * (1.0 - var4 / 100.0);
            if (var12 > 0.0) {
               var5 += var12 / 2.0;
            }
         }
      }

      return var5;
   }

   static boolean w(ItemStack var0) {
      if (!var0.isEmpty() && var0.isDamageableItem()) {
         Reference var4 = X().level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.MENDING);
         return EnchantmentHelper.getItemEnchantmentLevel(var4, var0) > 0;
      } else {
         return false;
      }
   }

   int h() {
      SpeedMineModule.y();

      for (int var4 = 0; var4 < 9; var4++) {
         if (this.z().player.getInventory().getItem(var4).is(Items.EXPERIENCE_BOTTLE)) {
            return var4;
         }
      }

      return -1;
   }

   static void B(int var0) {
      if (var0 >= 0 && var0 < 9) {
         K.player.getInventory().setSelectedSlot(var0);
         ((MultiPlayerGameModeAccessor)K.gameMode).invokeEnsureHasSentCarriedItem();
      }
   }

   final Minecraft z() {
      return K;
   }

   static final Minecraft X() {
      return K;
   }

   private static Packet VwFnvHAU(InteractionHand var0, float var1, float var2, int var3) {
      return new ServerboundUseItemPacket(var0, var3, var1, var2);
   }
}
