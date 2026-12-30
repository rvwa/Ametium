package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public class CrystalMacroHooks {
   CrystalMacroHooks() {
   }

   public static boolean P(Object var0) {
      SpeedMineModule.y();
      Minecraft var4 = (Minecraft)var0;
      if (var4.level != null && var4.player != null && ModuleManager.z(CrystalMacroModule.class)) {
         if (!var4.player.getMainHandItem().is(Items.END_CRYSTAL)) {
            return false;
         } else if (!var4.options.keyUse.isDown()) {
            return false;
         } else if (var4.hitResult instanceof EntityHitResult var7) {
            return var7.getEntity() instanceof EndCrystal;
         } else {
            return var4.hitResult instanceof BlockHitResult var5 ? ClientHooks.D(var4, var4.level.getBlockState(var5.getBlockPos())) : false;
         }
      } else {
         return false;
      }
   }
}
