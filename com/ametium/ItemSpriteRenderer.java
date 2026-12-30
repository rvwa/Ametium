package com.ametium;

import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.data.AtlasIds;
import net.minecraft.resources.Identifier;

public class ItemSpriteRenderer {
   static final List H = List.of(
      new ItemSprite("netherite_helmet", 1),
      new ItemSprite("netherite_chestplate", 1),
      new ItemSprite("netherite_leggings", 1),
      new ItemSprite("netherite_boots", 1)
   );
   static final Map J = Map.ofEntries(
      Map.entry(0, new ItemSprite("netherite_sword", 1)),
      Map.entry(1, new ItemSprite("end_crystal", 64)),
      Map.entry(2, new ItemSprite("golden_apple", 64)),
      Map.entry(3, new ItemSprite("experience_bottle", 64)),
      Map.entry(4, new ItemSprite("ender_pearl", 16)),
      Map.entry(5, new ItemSprite("netherite_pickaxe", 1)),
      Map.entry(8, new ItemSprite("totem_of_undying", 1)),
      Map.entry(9, new ItemSprite("totem_of_undying", 1)),
      Map.entry(10, new ItemSprite("totem_of_undying", 1)),
      Map.entry(11, new ItemSprite("totem_of_undying", 1)),
      Map.entry(12, new ItemSprite("totem_of_undying", 1)),
      Map.entry(18, new ItemSprite("end_crystal", 64)),
      Map.entry(19, new ItemSprite("end_crystal", 64)),
      Map.entry(20, new ItemSprite("experience_bottle", 64)),
      Map.entry(21, new ItemSprite("golden_apple", 64)),
      Map.entry(27, new ItemSprite("glowstone_dust", 64)),
      Map.entry(28, new ItemSprite("firework_rocket", 64))
   );
   private static final String b = "item/";

   static void A(GuiGraphicsExtractor var0, String var1, int var2, int var3) {
      Minecraft var6 = Minecraft.getInstance();
      TextureAtlasSprite var7 = var6.getAtlasManager().getAtlasOrThrow(AtlasIds.ITEMS).getSprite(Identifier.withDefaultNamespace(b + var1));
      var0.blitSprite(RenderPipelines.GUI_TEXTURED, var7, var2, var3, 16, 16);
   }

   static void M(GuiGraphicsExtractor var0, ItemSprite var1, int var2, int var3) {
      A(var0, var1.li(), var2, var3);
      if (var1.uY() != 1) {
         Minecraft var6 = Minecraft.getInstance();
         String var7 = String.valueOf(var1.uY());
         var0.text(var6.font, var7, var2 + 17 - var6.font.width(var7), var3 + 9, -1, true);
      }
   }
}
