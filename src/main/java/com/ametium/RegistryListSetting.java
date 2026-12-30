package com.ametium;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;

public class RegistryListSetting extends Setting {
   private final Registry j;
   private final Function K;
   private final Function s;
   private final Predicate r;

   private RegistryListSetting(String var1, Registry var2, Function var3, Function var4, Predicate var5, Set var6) {
      super(var1, var6);
      this.j = var2;
      this.K = var3;
      this.s = var4;
      this.r = var5;
      this.Q = new HashSet(var6);
   }

   public static RegistryListSetting D(String var0, EntityType[] var1) {
      Setting.y();
      HashSet var5 = new HashSet();

      for (EntityType var9 : var1) {
         var5.add(BuiltInRegistries.ENTITY_TYPE.getKey(var9));
      }

      return new RegistryListSetting(
         var0, BuiltInRegistries.ENTITY_TYPE, EntityType::getDescription, RegistryListSetting::BGdFKVqQ, RegistryListSetting::ljMZehIP, var5
      );
   }

   public static RegistryListSetting f(String var0, Block[] var1) {
      Setting.y();
      HashSet var5 = new HashSet();

      for (Block var9 : var1) {
         var5.add(BuiltInRegistries.BLOCK.getKey(var9));
      }

      return new RegistryListSetting(var0, BuiltInRegistries.BLOCK, Block::getName, ItemStack::new, RegistryListSetting::OQpKceNR, var5);
   }

   public static RegistryListSetting d(String var0, Item[] var1) {
      Setting.y();
      HashSet var5 = new HashSet();

      for (Item var9 : var1) {
         var5.add(BuiltInRegistries.ITEM.getKey(var9));
      }

      return new RegistryListSetting(var0, BuiltInRegistries.ITEM, RegistryListSetting::uPTVJkhY, ItemStack::new, RegistryListSetting::ttiFKMhH, var5);
   }

   public boolean A(Object var1) {
      return ((Set)this.Q).contains(this.j.getKey(var1));
   }

   public void b(Object var1) {
      ((Set)this.Q).add(this.j.getKey(var1));
   }

   public void v(Object var1) {
      ((Set)this.Q).remove(this.j.getKey(var1));
   }

   public List y() {
      return this.j.stream().filter(this.r).toList();
   }

   public Component Q(Object var1) {
      return (Component)this.K.apply(var1);
   }

   public String T(Object var1) {
      return this.j.getKey(var1).toString();
   }

   public void O(Set var1) {
      this.Q = new HashSet(var1);
   }

   @Override
   public JsonElement r() {
      JsonArray var1 = new JsonArray();
      ((Set)this.Q).stream().map(Identifier::toString).sorted().forEach(var1::add);
      return var1;
   }

   @Override
   public void b(JsonElement var1) {
      HashSet var5 = new HashSet();
      Setting.y();

      for (JsonElement var7 : var1.getAsJsonArray()) {
         Identifier var8 = Identifier.tryParse(var7.getAsString());
         if (var8 != null) {
            var5.add(var8);
         }
      }

      this.O(var5);
   }

   @Override
   public void w(Object var1) {
      this.O((Set)var1);
   }

   private static boolean ttiFKMhH(Item var0) {
      return var0 != Items.AIR;
   }

   private static Component uPTVJkhY(Item var0) {
      return Component.translatable(var0.getDescriptionId());
   }

   private static boolean OQpKceNR(Block var0) {
      return var0.asItem() != Items.AIR;
   }

   private static boolean ljMZehIP(EntityType var0) {
      return true;
   }

   private static ItemStack BGdFKVqQ(EntityType var0) {
      return ItemStack.EMPTY;
   }
}
