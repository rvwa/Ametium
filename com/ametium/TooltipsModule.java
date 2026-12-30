package com.ametium;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.rendering.v1.ClientTooltipComponentCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import org.joml.Matrix3x2fStack;

public class TooltipsModule extends Module {
   final BooleanSetting R = (BooleanSetting)this.e(new BooleanSetting("Shulker Preview", true));
   final BooleanSetting r = (BooleanSetting)this.e(new BooleanSetting("Colored", true));
   final BooleanSetting o = (BooleanSetting)this.e(new BooleanSetting("Keep Text", true));
   final BooleanSetting X = (BooleanSetting)this.e(new BooleanSetting("Majority Item", true));
   final EnumSetting h = (EnumSetting)this.e(new EnumSetting("Corner", TooltipCorner.BottomRight));
   final BooleanSetting N = (BooleanSetting)this.e(new BooleanSetting("Size", false));
   ItemStack P;
   int a = -1;

   public TooltipsModule() {
      super("Tooltips", Category.RENDER);
      this.r.m(this.R::v);
      this.o.m(this.R::v);
      this.h.m(this.X::v);
      ClientTooltipComponentCallback.EVENT.register(TooltipsModule::vPtVBsXf);
      ItemTooltipCallback.EVENT.register(this::SIOPHYPQ);
   }

   public static ContainerTooltip v(ItemStack var0) {
      SpeedMineModule.y();
      TooltipsModule var4 = (TooltipsModule)ModuleManager.O(TooltipsModule.class);
      if (var4.u() && var4.R.v()) {
         List var5 = Q(var0);
         return var5 == null ? null : new ContainerTooltip(var5, var4.k(var0));
      } else {
         return null;
      }
   }

   int k(ItemStack var1) {
      SpeedMineModule.y();
      int var5 = -7785800;
      if (this.r.v() && var1.getItem() instanceof BlockItem var6 && var6.getBlock() instanceof ShulkerBoxBlock var7) {
         DyeColor var10 = var7.getColor();
         if (var10 != null) {
            var5 = var10.getTextureDiffuseColor();
         }
      } else if (!this.r.v()) {
         var5 = 1052692;
      }

      return 176 << 24 | var5 & 16777215;
   }

   void H(ItemStack var1, List var2) {
      if (this.R.v() && !this.o.v() && Q(var1) != null && var2.size() > 1) {
         var2.subList(1, var2.size()).clear();
      }

      if (this.N.v()) {
         int var6 = this.U(var1);
         if (var6 >= 0) {
            var2.add(Component.literal("Size: " + x(var6)).withStyle(ChatFormatting.DARK_GRAY));
         }
      }
   }

   static List Q(ItemStack var0) {
      if (!g(var0)) {
         return null;
      } else {
         ItemContainerContents var4 = (ItemContainerContents)var0.get(DataComponents.CONTAINER);
         if (var4 != null && !var4.nonEmptyItemCopyStream().findAny().isEmpty()) {
            NonNullList var5 = NonNullList.withSize(27, ItemStack.EMPTY);
            var4.copyInto(var5);
            return var5;
         } else {
            return null;
         }
      }
   }

   static boolean g(ItemStack var0) {
      SpeedMineModule.y();
      return var0.getItem() instanceof BlockItem var4 && var4.getBlock() instanceof ShulkerBoxBlock;
   }

   public static void O(GuiGraphicsExtractor var0, ItemStack var1, int var2, int var3) {
      SpeedMineModule.y();
      TooltipsModule var7 = (TooltipsModule)ModuleManager.O(TooltipsModule.class);
      if (var7.u() && var7.X.v()) {
         ItemStack var8 = E(var1);
         if (var8 != null) {
            Matrix3x2fStack var9 = var0.pose();
            var9.pushMatrix();
            TooltipCorner var10 = (TooltipCorner)var7.h.U();
            var9.translate(var2 + var10.X, var3 + var10.Q);
            var9.scale(0.5F, 0.5F);
            var0.item(var8, 0, 0);
            var9.popMatrix();
         }
      }
   }

   static ItemStack E(ItemStack var0) {
      SpeedMineModule.y();
      List var4 = Q(var0);
      if (var4 == null) {
         return null;
      } else {
         HashMap var5 = new HashMap();
         ItemStack var6 = null;
         int var7 = 0;

         for (ItemStack var9 : var4) {
            if (!var9.isEmpty()) {
               int var10 = var5.merge(var9.getItem(), var9.getCount(), Integer::sum);
               if (var10 > var7) {
                  var7 = var10;
                  var6 = var9;
               }
            }
         }

         return var6;
      }
   }

   int U(ItemStack var1) {
      if (var1 == this.P) {
         return this.a;
      } else {
         this.P = var1;
         this.a = -1;
         if (this.A().level != null && !var1.isEmpty()) {
            this.a = ItemStack.OPTIONAL_CODEC
               .encodeStart(this.A().level.registryAccess().createSerializationContext(NbtOps.INSTANCE), var1)
               .result()
               .<Integer>map(Tag::sizeInBytes)
               .orElse(-1);
            return this.a;
         } else {
            return -1;
         }
      }
   }

   static String x(int var0) {
      if (var0 >= 1048576) {
         return String.format(Locale.ROOT, "%.2f MB", var0 / 1048576.0);
      } else {
         return var0 >= 1024 ? String.format(Locale.ROOT, "%.1f KB", var0 / 1024.0) : var0 + " B";
      }
   }

   final Minecraft A() {
      return K;
   }

   private void SIOPHYPQ(ItemStack var1, TooltipContext var2, TooltipFlag var3, List var4) {
      if (this.u()) {
         this.H(var1, var4);
      }
   }

   private static ClientTooltipComponent vPtVBsXf(TooltipComponent var0) {
      return var0 instanceof ContainerTooltip var4 ? var4 : null;
   }
}
