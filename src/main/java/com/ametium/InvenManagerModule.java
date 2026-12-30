package com.ametium;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;

public class InvenManagerModule extends Module {
   public static final String e = "default";
   static final Gson Y = new GsonBuilder().setPrettyPrinting().create();
   static final Path u = FabricLoader.getInstance().getGameDir().resolve("ametium/kits");
   final NumberSetting G = (NumberSetting)this.e(NumberSetting.X("Delay", 1, 0, 10));
   final BooleanSetting M = (BooleanSetting)this.e(new BooleanSetting("Drop Extra Items", false));
   final BooleanSetting U = (BooleanSetting)this.e(new BooleanSetting("Stop On Close", true));
   final BooleanSetting q = (BooleanSetting)this.e(new BooleanSetting("Auto Rekit", false));
   final RegistryListSetting x = (RegistryListSetting)this.e(RegistryListSetting.f("Containers", W()));
   final Map n = new HashMap();
   ContainerAction w = ContainerAction.NONE;
   String Q;
   int C;
   int l = -1;
   Screen L;
   final Set O = new HashSet();
   final Set N = new HashSet();
   final Map s = new HashMap();
   final Map i = new HashMap();
   int D = -1;
   ItemStack J = ItemStack.EMPTY;

   public InvenManagerModule() {
      super("InvenManager", Category.PLAYER);
      this.x.m(this.q::v);
      this.M();
   }

   @Override
   protected void o() {
      this.S();
   }

   static Block[] W() {
      ArrayList var0 = new ArrayList<>(List.of(Blocks.CHEST, Blocks.TRAPPED_CHEST, Blocks.BARREL, Blocks.ENDER_CHEST));
      BuiltInRegistries.BLOCK.stream().filter(InvenManagerModule::bcHPlwJH).forEach(var0::add);
      return var0.toArray(new Block[0]);
   }

   public void K(String var1) {
      if (this.T().player != null) {
         Inventory var5 = this.T().player.getInventory();
         TreeMap var6 = new TreeMap();

         for (int var7 = 0; var7 <= (int)2899985733852856360L; var7++) {
            ItemStack var8 = var5.getItem(var7);
            if (!var8.isEmpty()) {
               var6.put(var7, new ItemFilter(var8.getItem(), h(var8), var8.getCount()));
            }
         }

         this.n.put(var1.toLowerCase(), var6);
         this.d();
      }
   }

   public void k(String var1) {
      String var4 = SpeedMineModule.y();
      String var5 = var1.toLowerCase();
      if (this.n.containsKey(var5)) {
         this.Q = var5;
         this.s(ContainerAction.LOAD, 0);
      }
   }

   public void c() {
      this.s(ContainerAction.STEAL, 0);
   }

   public void F() {
      this.s(ContainerAction.DUMP, 0);
   }

   public void J() {
      this.s(ContainerAction.DROP_CONTAINER, 0);
   }

   public void P() {
      this.s(ContainerAction.DROP_INVENTORY, 0);
   }

   public void R() {
      this.s(ContainerAction.DROP_ALL, 0);
   }

   void s(ContainerAction var1, int var2) {
      if (this.T().player != null && this.T().gameMode != null) {
         this.w = var1;
         this.l = this.T().player.containerMenu.containerId;
         this.C = var2;
         this.O.clear();
         this.N.clear();
         this.s.clear();
         this.i.clear();
         this.D = -1;
      }
   }

   void S() {
      this.w = ContainerAction.NONE;
      this.Q = null;
      this.D = -1;
   }

   @Override
   public void e() {
      if (this.T().player != null && this.T().gameMode != null) {
         Screen var4 = this.T().gui.screen();
         if (var4 != this.L) {
            this.v(var4);
            this.L = var4;
         }

         if (this.w != ContainerAction.NONE) {
            if (this.T().player.containerMenu.containerId != this.l) {
               this.S();
            } else if (this.C > 0) {
               this.C--;
            } else {
               if (this.Y()) {
                  this.C = this.G.c();
               } else {
                  this.S();
               }
            }
         }
      }
   }

   void v(Screen var1) {
      if (!(var1 instanceof AbstractContainerScreen)) {
         if (this.U.v()) {
            this.S();
         }
      } else if (!(var1 instanceof InventoryScreen) && this.q.v() && this.w == ContainerAction.NONE) {
         if (this.n.containsKey("default") && this.V()) {
            this.Q = "default";
            this.s(ContainerAction.LOAD, 2);
         }
      }
   }

   boolean V() {
      SpeedMineModule.y();
      return this.T().hitResult instanceof BlockHitResult var4 && var4.getType() == Type.BLOCK
         ? this.x.A(this.T().level.getBlockState(var4.getBlockPos()).getBlock())
         : false;
   }

   boolean Y() {
      SpeedMineModule.y();
      AbstractContainerMenu var4 = this.T().player.containerMenu;
      this.Q(var4);
      if (!var4.getCarried().isEmpty()) {
         return this.w(var4);
      } else {
         return switch (InvenManagerSwitchMap.c[this.w.ordinal()]) {
            case 1 -> this.C(var4);
            case 2 -> this.x(var4, this::A, ContainerInput.QUICK_MOVE, 0);
            case 3 -> this.x(var4, this::z, ContainerInput.QUICK_MOVE, 0);
            case 4 -> this.x(var4, this::A, ContainerInput.THROW, 1);
            case 5 -> this.x(var4, this::z, ContainerInput.THROW, 1);
            case 6 -> this.x(var4, InvenManagerModule::QuABgpWk, ContainerInput.THROW, 1);
            case 7 -> false;
            default -> throw new MatchException(null, null);
         };
      }
   }

   boolean x(AbstractContainerMenu var1, Predicate var2, ContainerInput var3, int var4) {
      SpeedMineModule.y();

      for (Slot var9 : var1.slots) {
         if (var9.hasItem() && !this.O.contains(var9.index) && var2.test(var9) && var9.mayPickup(this.T().player)) {
            this.X(var9);
            this.z(var1, var9.index, var4, var3);
            return true;
         }
      }

      return false;
   }

   boolean A(Slot var1) {
      return var1.container != this.T().player.getInventory() && !(var1 instanceof ResultSlot);
   }

   boolean z(Slot var1) {
      return var1.container == this.T().player.getInventory() && var1.getContainerSlot() < (int)3355222936897191972L;
   }

   boolean C(AbstractContainerMenu var1) {
      SpeedMineModule.y();
      Map var5 = (Map)this.n.get(this.Q);
      if (var5 == null) {
         return false;
      } else {
         for (int var7 : this.j(var5)) {
            if (!this.N.contains(var7)) {
               ItemFilter var8 = (ItemFilter)var5.get(var7);
               if (!this.r(var7, var8) && this.w(var1, var5, var7, var8)) {
                  return true;
               }
            }
         }

         return this.M.v() && this.k(var1, var5);
      }
   }

   List j(Map var1) {
      SpeedMineModule.y();
      ArrayList var5 = new ArrayList();

      for (int var6 = 0; var6 < 9; var6++) {
         if (var1.containsKey(var6)) {
            var5.add(var6);
         }
      }

      if (var1.containsKey(40)) {
         var5.add(40);
      }

      for (int var7 = 36; var7 < 40; var7++) {
         if (var1.containsKey(var7)) {
            var5.add(var7);
         }
      }

      for (int var8 = 9; var8 < 36; var8++) {
         if (var1.containsKey(var8)) {
            var5.add(var8);
         }
      }

      return var5;
   }

   boolean r(int var1, ItemFilter var2) {
      SpeedMineModule.y();
      ItemStack var6 = this.T().player.getInventory().getItem(var1);
      return var2.a(var6) && var6.getCount() >= var2.H();
   }

   boolean w(AbstractContainerMenu var1, Map var2, int var3, ItemFilter var4) {
      SpeedMineModule.y();
      ItemStack var8 = this.T().player.getInventory().getItem(var3);
      boolean var9 = var4.a(var8);
      int var10 = var9 ? var8.getCount() : -1;
      Integer var11 = this.s.put(var3, var10);
      if (var11 != null && var10 <= var11) {
         int var12 = this.i.merge(var3, 1, Integer::sum);
         if (var12 >= 2) {
            this.N.add(var3);
            return false;
         }
      }

      int var16 = this.x(var1, var3);
      int var13 = this.A(var1, var2, var3, var4, var8, var9, var16);
      if (var13 == -1) {
         this.N.add(var3);
         return false;
      } else {
         ItemStack var14 = var1.getSlot(var13).getItem();
         boolean var15 = var9 && ItemStack.isSameItemSameComponents(var8, var14);
         if (var3 < 9 && !var15) {
            this.z(var1, var13, var3, ContainerInput.SWAP);
         } else if (var3 != 40 || var16 != -1 && var15) {
            if (var16 == -1) {
               this.N.add(var3);
               return false;
            }

            if (var3 >= 36 && var3 < 40 && !var1.getSlot(var16).mayPlace(var14)) {
               this.N.add(var3);
               return false;
            }

            this.j(var1, var13, var16);
         } else {
            this.z(var1, var13, 40, ContainerInput.SWAP);
         }

         return true;
      }
   }

   void j(AbstractContainerMenu var1, int var2, int var3) {
      this.z(var1, var2, 0, ContainerInput.PICKUP);
      this.z(var1, var3, 0, ContainerInput.PICKUP);
      if (!var1.getCarried().isEmpty()) {
         this.z(var1, var2, 0, ContainerInput.PICKUP);
      }
   }

   int A(AbstractContainerMenu var1, Map var2, int var3, ItemFilter var4, ItemStack var5, boolean var6, int var7) {
      SpeedMineModule.y();
      Inventory var11 = this.T().player.getInventory();
      int var12 = var4.H() - (var6 ? var5.getCount() : 0);
      int var13 = -1;
      double var14 = Double.NEGATIVE_INFINITY;

      for (Slot var17 : var1.slots) {
         if (var17.index != var7 && var17.hasItem() && !(var17 instanceof ResultSlot) && !this.O.contains(var17.index)) {
            ItemStack var18 = var17.getItem();
            if (var4.a(var18) && var17.mayPickup(this.T().player)) {
               boolean var19 = var17.container == var11;
               if (var19) {
                  int var20 = var17.getContainerSlot();
                  if (var20 == var3 || var20 >= 36) {
                     continue;
                  }

                  ItemFilter var21 = (ItemFilter)var2.get(var20);
                  if (var21 != null && var21.a(var18)) {
                     continue;
                  }
               }

               boolean var23 = var6 && ItemStack.isSameItemSameComponents(var5, var18);
               if (!var6 || var23 || var18.getCount() > var5.getCount()) {
                  double var24 = 0.0;
                  if (var18.getCount() >= var12) {
                     var24 += 4000.0;
                  }

                  if (var19) {
                     var24 += 2000.0;
                  }

                  if (var23) {
                     var24 += 1000.0;
                  }

                  var24 += Math.min(var18.getCount(), 64);
                  if (var18.isDamageableItem() && var18.getMaxDamage() > 0) {
                     var24 -= 100.0 * var18.getDamageValue() / var18.getMaxDamage();
                  }

                  if (var24 > var14) {
                     var14 = var24;
                     var13 = var17.index;
                  }
               }
            }
         }
      }

      return var13;
   }

   boolean k(AbstractContainerMenu var1, Map var2) {
      Inventory var6 = this.T().player.getInventory();
      SpeedMineModule.y();
      HashMap var7 = new HashMap();
      HashMap var8 = new HashMap();

      for (Entry var10 : var2.entrySet()) {
         ItemFilter var11 = (ItemFilter)var10.getValue();
         var7.merge(var11.X(), var11.H(), Integer::sum);
         ItemStack var12 = var6.getItem((Integer)var10.getKey());
         if (var11.a(var12)) {
            var8.merge(var11.X(), var12.getCount(), Integer::sum);
         }
      }

      for (int var16 = 0; var16 < (int)8775610825684549668L; var16++) {
         ItemFilter var17 = (ItemFilter)var2.get(var16);
         ItemStack var18 = var6.getItem(var16);
         if (!var18.isEmpty() && (var17 == null || !var17.a(var18))) {
            String var19 = this.K(var18, var2);
            int var13 = var7.getOrDefault(var19, 0);
            int var14 = var8.getOrDefault(var19, 0);
            if (var13 > 0 && var14 < var13) {
               var8.merge(var19, var18.getCount(), Integer::sum);
            } else {
               int var15 = this.x(var1, var16);
               if (var15 != -1 && !this.O.contains(var15)) {
                  this.X(var1.getSlot(var15));
                  this.z(var1, var15, 1, ContainerInput.THROW);
                  return true;
               }
            }
         }
      }

      return false;
   }

   String K(ItemStack var1, Map var2) {
      SpeedMineModule.y();

      for (ItemFilter var7 : var2.values()) {
         if (var7.a(var1)) {
            return var7.X();
         }
      }

      return BuiltInRegistries.ITEM.getKey(var1.getItem()) + "|" + h(var1);
   }

   boolean w(AbstractContainerMenu var1) {
      ItemStack var5 = var1.getCarried();
      SpeedMineModule.y();
      int var6 = -1;

      for (Slot var8 : var1.slots) {
         if (!(var8 instanceof ResultSlot) && var8.mayPlace(var5)) {
            boolean var9 = var8.container == this.T().player.getInventory();
            if (!var9 || var8.getContainerSlot() < (int)4143105112203591716L) {
               ItemStack var10 = var8.getItem();
               boolean var11 = var10.isEmpty() || ItemStack.isSameItemSameComponents(var10, var5) && var10.getCount() < var10.getMaxStackSize();
               if (var11) {
                  if (var9) {
                     this.z(var1, var8.index, 0, ContainerInput.PICKUP);
                     return true;
                  }

                  if (var6 == -1) {
                     var6 = var8.index;
                  }
               }
            }
         }
      }

      if (var6 != -1) {
         this.z(var1, var6, 0, ContainerInput.PICKUP);
         return true;
      } else {
         return false;
      }
   }

   void X(Slot var1) {
      this.D = var1.index;
      this.J = var1.getItem().copy();
   }

   void Q(AbstractContainerMenu var1) {
      if (this.D != -1) {
         if (this.D < var1.slots.size() && ItemStack.matches(var1.getSlot(this.D).getItem(), this.J)) {
            this.O.add(this.D);
         }

         this.D = -1;
      }
   }

   int x(AbstractContainerMenu var1, int var2) {
      Inventory var6 = this.T().player.getInventory();
      SpeedMineModule.y();

      for (Slot var8 : var1.slots) {
         if (var8.container == var6 && var8.getContainerSlot() == var2) {
            return var8.index;
         }
      }

      return -1;
   }

   void z(AbstractContainerMenu var1, int var2, int var3, ContainerInput var4) {
      this.T().gameMode.handleContainerInput(var1.containerId, var2, var3, var4, this.T().player);
   }

   static String h(ItemStack var0) {
      SpeedMineModule.y();
      PotionContents var4 = (PotionContents)var0.get(DataComponents.POTION_CONTENTS);
      return var4 != null && var4.potion().isPresent() ? ((Holder)var4.potion().get()).getRegisteredName() : "";
   }

   void d() {
      String var3 = SpeedMineModule.y();

      try {
         Files.createDirectories(u);

         for (Entry var5 : this.n.entrySet()) {
            JsonObject var6 = new JsonObject();

            for (Entry var8 : ((Map)var5.getValue()).entrySet()) {
               ItemFilter var9 = (ItemFilter)var8.getValue();
               JsonObject var10 = new JsonObject();
               var10.addProperty("id", BuiltInRegistries.ITEM.getKey(var9.vv()).toString());
               var10.addProperty("count", var9.Hf());
               if (var9.Xe() != null && !var9.Xe().isEmpty()) {
                  var10.addProperty("variant", var9.Xe());
               }

               var6.add(String.valueOf(var8.getKey()), var10);
            }

            Files.writeString(u.resolve((String)var5.getKey() + ".json"), Y.toJson(var6));
         }
      } catch (Exception var11) {
      }
   }

   void M() {
      String var3 = SpeedMineModule.y();
      this.n.clear();
      if (Files.isDirectory(u)) {
         try (Stream var4 = Files.list(u)) {
            for (Path var6 : var4.toList()) {
               String var7 = var6.getFileName().toString();
               if (Files.isRegularFile(var6) && var7.endsWith(".json")) {
                  try {
                     JsonObject var8 = JsonParser.parseString(Files.readString(var6)).getAsJsonObject();
                     String var9 = var7.substring(0, var7.length() - ".json".length());
                     this.n.put(var9.toLowerCase(), j(var8));
                  } catch (Exception var11) {
                  }
               }
            }
         } catch (Exception var13) {
         }
      }
   }

   static Map j(JsonObject var0) {
      TreeMap var4 = new TreeMap();
      SpeedMineModule.y();

      for (Entry var6 : var0.entrySet()) {
         try {
            int var7 = Integer.parseInt((String)var6.getKey());
            if (var7 >= 0 && var7 <= 40) {
               JsonObject var8 = ((JsonElement)var6.getValue()).getAsJsonObject();
               Item var9 = (Item)BuiltInRegistries.ITEM.getValue(Identifier.parse(var8.get("id").getAsString()));
               if (var9 != null && var9 != Items.AIR) {
                  int var10 = var8.has("count") ? var8.get("count").getAsInt() : 1;
                  String var11 = var8.has("variant") ? var8.get("variant").getAsString() : "";
                  var4.put(var7, new ItemFilter(var9, var11, var10));
               }
            }
         } catch (Exception var12) {
         }
      }

      return var4;
   }

   final Minecraft T() {
      return K;
   }

   static boolean QuABgpWk(InvenManagerModule var0, Slot var1) {
      return var0.A(var1) || var0.z(var1);
   }

   static boolean bcHPlwJH(Block var0) {
      return var0 instanceof ShulkerBoxBlock;
   }
}
