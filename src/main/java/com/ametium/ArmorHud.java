package com.ametium;

import java.util.Arrays;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public class ArmorHud extends HudElement {
   private static final EquipmentSlot[] M = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   private final BooleanSetting s = (BooleanSetting)this.N(new BooleanSetting("Horizontal", true));

   public ArmorHud() {
      super("Armor", 1, 2, 51, -40, false);
   }

   @Override
   protected void K(boolean var1) {
      this.q = this.s.v() ? M.length * 18 : 18;
      this.N = this.s.v() ? 18 : M.length * 18;
   }

   @Override
   protected void G(GuiGraphicsExtractor var1, boolean var2) {
      HudElement.Y();
      List var6 = D();
      if (var2 && var6.stream().allMatch(ItemStack::isEmpty)) {
         for (int var9 = 0; var9 < ItemSpriteRenderer.H.size(); var9++) {
            ItemSpriteRenderer.M(var1, (ItemSprite)ItemSpriteRenderer.H.get(var9), this.i(var9), this.R(var9));
         }
      } else {
         for (int var7 = 0; var7 < var6.size(); var7++) {
            ItemStack var8 = (ItemStack)var6.get(var7);
            if (!var8.isEmpty()) {
               var1.item(var8, this.i(var7), this.R(var7));
               var1.itemDecorations(v.font, var8, this.i(var7), this.R(var7));
            }
         }
      }
   }

   private int i(int var1) {
      return this.A + 1 + (this.s.v() ? var1 * 18 : 0);
   }

   private int R(int var1) {
      return this.R + 1 + (this.s.v() ? 0 : var1 * 18);
   }

   private static List D() {
      return v.player == null ? List.of() : Arrays.stream(M).map(v.player::getItemBySlot).toList();
   }
}
