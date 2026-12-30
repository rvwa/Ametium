package com.ametium;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;

public record ContainerTooltip() implements TooltipComponent, ClientTooltipComponent {
   private final List l;
   private final int V;

   public ContainerTooltip(List var1, int var2) {
      this.l = var1;
      this.V = var2;
   }

   public int getWidth(Font var1) {
      return 168;
   }

   public int getHeight(Font var1) {
      return 62;
   }

   public void extractImage(Font var1, int var2, int var3, int var4, int var5, GuiGraphicsExtractor var6) {
      EspShape.f();
      int var10 = var3 + 2;
      var6.fill(var2, var10, var2 + this.getWidth(var1), var10 + 54 + 6, this.V);

      for (int var11 = 0; var11 < 27; var11++) {
         int var12 = var2 + 3 + var11 % 9 * 18;
         int var13 = var10 + 3 + var11 / 9 * 18;
         var6.fill(var12, var13, var12 + 18 - 1, var13 + 18 - 1, 1073741824);
         if (var11 < this.l.size() && !((ItemStack)this.l.get(var11)).isEmpty()) {
            ItemStack var14 = (ItemStack)this.l.get(var11);
            var6.item(var14, var12, var13);
            var6.itemDecorations(Minecraft.getInstance().font, var14, var12, var13);
         }
      }
   }
}
