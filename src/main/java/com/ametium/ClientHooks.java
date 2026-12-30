package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class ClientHooks {
   ClientHooks() {
   }

   public static boolean d(Object var0, boolean var1) {
      return var1 && !NoRenderModule.n(NoRenderModule.y().i);
   }

   public static boolean D(Minecraft var0, BlockState var1) {
      return (var1.is(Blocks.OBSIDIAN) || var1.is(Blocks.BEDROCK)) && var0.player.getMainHandItem().is(Items.END_CRYSTAL);
   }
}
