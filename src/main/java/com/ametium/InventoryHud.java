package com.ametium;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;

public class InventoryHud extends HudElement {
   private final BooleanSetting x = (BooleanSetting)this.N(new BooleanSetting("Hotbar", false));
   private final HudBackground p = new HudBackground(this, true, 1174405120);

   public InventoryHud() {
      super("Inventory", 0, 0, 0, D(10), false);
   }

   private int J() {
      return this.x.v() ? 4 : 3;
   }

   @Override
   protected void K(boolean var1) {
      this.q = 166;
      this.N = this.J() * 18 + 4;
   }

   @Override
   protected void G(GuiGraphicsExtractor var1, boolean var2) {
      HudElement.Y();
      this.p.q(var1, this.A, this.R, this.A + this.q, this.R + this.N);
      boolean var6 = var2 && C();
      if (var6 || v.player != null) {
         for (int var7 = 0; var7 < this.J(); var7++) {
            for (int var8 = 0; var8 < 9; var8++) {
               int var9 = var7 < 3 ? 9 + var7 * 9 + var8 : var8;
               int var10 = this.A + 2 + var8 * 18 + 1;
               int var11 = this.R + 2 + var7 * 18 + 1;
               if (var6) {
                  ItemSprite var12 = (ItemSprite)ItemSpriteRenderer.J.get(var9);
                  if (var12 != null) {
                     ItemSpriteRenderer.M(var1, var12, var10, var11);
                  }
               } else {
                  ItemStack var13 = v.player.getInventory().getItem(var9);
                  if (!var13.isEmpty()) {
                     var1.item(var13, var10, var11);
                     var1.itemDecorations(v.font, var13, var10, var11);
                  }
               }
            }
         }
      }
   }

   private static boolean C() {
      if (v.player == null) {
         return true;
      } else {
         for (int var3 = 0; var3 < 36; var3++) {
            if (!v.player.getInventory().getItem(var3).isEmpty()) {
               return false;
            }
         }

         return true;
      }
   }
}
