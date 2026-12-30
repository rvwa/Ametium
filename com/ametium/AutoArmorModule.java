package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemAttributeModifiers.Entry;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.equipment.Equippable;

public class AutoArmorModule extends Module {
   static final EquipmentSlot[] N = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   final NumberSetting Z = (NumberSetting)this.e(NumberSetting.X("Delay", 1, 0, 10));
   final BooleanSetting E = (BooleanSetting)this.e(new BooleanSetting("Replace Worse", true));
   final BooleanSetting x = (BooleanSetting)this.e(new BooleanSetting("In Inventory", false));
   int B;

   public AutoArmorModule() {
      super("AutoArmor", Category.COMBAT);
   }

   @Override
   protected void u() {
      this.B = 0;
   }

   @Override
   public void e() {
      long var1 = 5585020613971L;
      String var3 = SpeedMineModule.y();
      if (this.S().player != null && this.S().gameMode != null) {
         if (this.S().gui.screen() == null || this.x.v() && this.S().player.containerMenu == this.S().player.inventoryMenu) {
            if (this.S().player.containerMenu.getCarried().isEmpty()) {
               if (this.B > 0) {
                  this.B--;
               } else {
                  InventoryMenu var4 = this.S().player.inventoryMenu;
                  if (var4 == this.S().player.containerMenu) {
                     for (int var5 = 0; var5 < N.length; var5++) {
                        EquipmentSlot var6 = N[var5];
                        ItemStack var7 = this.S().player.getItemBySlot(var6);
                        boolean var8 = var7.isEmpty();
                        if (var8 || this.E.v()) {
                           double var9 = var8 ? 0.0 : I(var7);
                           short var10000 = 23799;
                           int var11 = -1;
                           long var10001 = 6163527258797934889L ^ var1;
                           double var12 = var9;

                           for (int var14 = 9; var14 < 45; var14++) {
                              ItemStack var15 = var4.getSlot(var14).getItem();
                              if (Z(var15, var6)) {
                                 double var16 = I(var15);
                                 if (var16 > var12) {
                                    var12 = var16;
                                    var11 = var14;
                                 }
                              }
                           }

                           if (var11 != -1) {
                              int var18 = 5 + var5;
                              if (var8) {
                                 this.V(var4, var11, 0, ContainerInput.QUICK_MOVE);
                              } else {
                                 this.V(var4, var11, 0, ContainerInput.PICKUP);
                                 this.V(var4, var18, 0, ContainerInput.PICKUP);
                                 if (!var4.getCarried().isEmpty()) {
                                    this.V(var4, var11, 0, ContainerInput.PICKUP);
                                 }
                              }

                              this.B = this.Z.c();
                              if (this.B > 0) {
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   static boolean Z(ItemStack var0, EquipmentSlot var1) {
      if (var0.isEmpty()) {
         return false;
      } else {
         Equippable var5 = (Equippable)var0.get(DataComponents.EQUIPPABLE);
         return var5 != null && var5.slot() == var1 && b(var0) > 0.0;
      }
   }

   static double I(ItemStack var0) {
      SpeedMineModule.y();
      double var4 = b(var0);
      Holder var6 = (Holder)V().level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(Enchantments.PROTECTION).orElse(null);
      if (var6 != null) {
         var4 += EnchantmentHelper.getItemEnchantmentLevel(var6, var0) * 0.75;
      }

      if (var0.isDamageableItem() && var0.getMaxDamage() > 0) {
         double var7 = 1.0 - (double)var0.getDamageValue() / var0.getMaxDamage();
         var4 *= 0.5 + 0.5 * var7;
      }

      return var4;
   }

   static double b(ItemStack var0) {
      SpeedMineModule.y();
      ItemAttributeModifiers var4 = (ItemAttributeModifiers)var0.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
      double var5 = 0.0;

      for (Entry var8 : var4.modifiers()) {
         if (var8.attribute().is(Attributes.ARMOR) || var8.attribute().is(Attributes.ARMOR_TOUGHNESS)) {
            var5 += var8.modifier().amount();
         }
      }

      return var5;
   }

   void V(InventoryMenu var1, int var2, int var3, ContainerInput var4) {
      this.S().gameMode.handleContainerInput(var1.containerId, var2, var3, var4, this.S().player);
   }

   final Minecraft S() {
      return K;
   }

   static final Minecraft V() {
      return K;
   }
}
