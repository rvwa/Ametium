package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class FastUseModule extends Module {
   final NumberSetting Y = (NumberSetting)this.e(NumberSetting.X("Delay", 0, 0, 3));
   final BooleanSetting Z = (BooleanSetting)this.e(new BooleanSetting("Exp Bottles", true));
   final BooleanSetting d = (BooleanSetting)this.e(new BooleanSetting("Crystals", true));
   final BooleanSetting e = (BooleanSetting)this.e(new BooleanSetting("Blocks", false));
   final BooleanSetting F = (BooleanSetting)this.e(new BooleanSetting("Others", false));

   public FastUseModule() {
      super("FastUse", Category.PLAYER);
   }

   public static int X() {
      SpeedMineModule.y();
      FastUseModule var3 = (FastUseModule)ModuleManager.O(FastUseModule.class);
      if (var3.u() && f().player != null) {
         boolean var4 = var3.Z(f().player.getMainHandItem()) || var3.Z(f().player.getOffhandItem());
         return var4 ? var3.Y.c() : 4;
      } else {
         return 4;
      }
   }

   boolean Z(ItemStack var1) {
      if (var1.isEmpty()) {
         return false;
      } else if (var1.is(Items.EXPERIENCE_BOTTLE)) {
         return this.Z.v();
      } else if (var1.is(Items.END_CRYSTAL)) {
         return this.d.v();
      } else {
         return var1.getItem() instanceof BlockItem ? this.e.v() : this.F.v();
      }
   }

   static final Minecraft f() {
      return K;
   }
}
