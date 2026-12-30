package com.ametium;

import com.ametium.mixin.AbstractContainerScreenAccessor;
import com.ametium.mixin.KeyMappingAccessor;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;

public class InvenTweaksModule extends Module {
   final BooleanSetting g = (BooleanSetting)this.e(new BooleanSetting("Shift Drag Move", true));
   final BooleanSetting m = (BooleanSetting)this.e(new BooleanSetting("Drop Drag Throw", true));
   final Set O = new HashSet();
   boolean D;

   public InvenTweaksModule() {
      super("InvenTweaks", Category.PLAYER);
   }

   @Override
   protected void o() {
      this.U();
   }

   public boolean l(AbstractContainerScreen var1, MouseButtonEvent var2) {
      SpeedMineModule.y();
      this.O.clear();
      this.D = var2.button() == 0 && var1.getMenu().getCarried().isEmpty();
      if (!this.D) {
         return false;
      } else {
         Slot var6 = R(var1, var2);
         if (var6 == null) {
            return false;
         } else {
            this.O.add(var6.index);
            if (this.m.v() && g() && var6.hasItem()) {
               A(var1, var6, 1, ContainerInput.THROW);
               return true;
            } else {
               return false;
            }
         }
      }
   }

   public void V(AbstractContainerScreen var1, MouseButtonEvent var2) {
      String var5 = SpeedMineModule.y();
      if (this.D && var2.button() == 0 && var1.getMenu().getCarried().isEmpty()) {
         Slot var6 = R(var1, var2);
         if (var6 != null && var6.hasItem() && this.O.add(var6.index)) {
            if (this.g.v() && var2.hasShiftDown()) {
               A(var1, var6, 0, ContainerInput.QUICK_MOVE);
            } else if (this.m.v() && g()) {
               A(var1, var6, 1, ContainerInput.THROW);
            }
         }
      }
   }

   public void U() {
      this.D = false;
      this.O.clear();
   }

   static Slot R(AbstractContainerScreen var0, MouseButtonEvent var1) {
      return ((AbstractContainerScreenAccessor)var0).invokeGetHoveredSlot(var1.x(), var1.y());
   }

   static void A(AbstractContainerScreen var0, Slot var1, int var2, ContainerInput var3) {
      ((AbstractContainerScreenAccessor)var0).invokeSlotClicked(var1, var1.index, var2, var3);
   }

   static boolean g() {
      SpeedMineModule.y();
      Key var3 = ((KeyMappingAccessor)K.options.keyDrop).getBoundKey();
      return var3.getType() == Type.KEYSYM && InputConstants.isKeyDown(K.getWindow(), var3.getValue());
   }

   static final Minecraft o() {
      return K;
   }
}
