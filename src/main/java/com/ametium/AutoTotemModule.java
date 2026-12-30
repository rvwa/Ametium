package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class AutoTotemModule extends Module {
   final EnumSetting S = (EnumSetting)this.e(new EnumSetting("Mode", AutoTotemMode.Offhand));
   final NumberSetting T = (NumberSetting)this.e(NumberSetting.X("Delay", 0, 0, 10));
   final BooleanSetting I = (BooleanSetting)this.e(new BooleanSetting("Auto Gapple", false));
   final NumberSetting d = (NumberSetting)this.e(NumberSetting.X("Hold Delay", 200, 0, 1000));
   int b;
   boolean D;
   int u = -1;
   long E;
   private static final long g = -1L;

   public AutoTotemModule() {
      super("AutoTotem", Category.COMBAT);
      this.E = g;
      this.d.m(this::eCaRMFEH);
   }

   @Override
   protected void u() {
      this.b = 0;
      this.D = false;
      this.u = -1;
      this.E = -1L;
   }

   @Override
   protected void o() {
      if (this.D && this.O().player != null && this.O().gui.screen() == null) {
         this.v();
      }

      this.D = false;
      this.u = -1;
      this.E = -1L;
   }

   @Override
   public void e() {
      if (this.O().gui.screen() == null && this.O().player.containerMenu.getCarried().isEmpty()) {
         if (!this.t()) {
            if (this.b > 0) {
               this.b--;
            } else {
               boolean var4 = !this.D && !this.S.n(AutoTotemMode.Mainhand) && !this.O().player.getOffhandItem().is(Items.TOTEM_OF_UNDYING);
               boolean var5 = !this.S.n(AutoTotemMode.Offhand) && !this.O().player.getMainHandItem().is(Items.TOTEM_OF_UNDYING);
               if (var4) {
                  int var6 = this.j(true);
                  if (var6 != -1) {
                     this.D(var6, 40);
                     return;
                  }
               }

               if (var5) {
                  int var9 = this.O().player.getInventory().getSelectedSlot();
                  int var7 = this.C(var9);
                  if (var7 != -1) {
                     this.O().player.getInventory().setSelectedSlot(var7);
                     this.b = this.T.c();
                     return;
                  }

                  int var8 = this.j(false);
                  if (var8 != -1) {
                     this.D(var8, var9);
                  }
               }
            }
         }
      }
   }

   boolean t() {
      if (!this.I.v()) {
         return this.D && this.v();
      } else if (this.O().options.keyUse.isDown()) {
         if (U(this.O().player.getOffhandItem())) {
            return false;
         } else {
            if (!this.D) {
               if (this.E == -1L) {
                  this.E = System.currentTimeMillis();
               }

               if (System.currentTimeMillis() - this.E < this.d.c()) {
                  return false;
               }
            }

            int var4 = this.J();
            if (var4 != -1) {
               if (!this.D) {
                  this.u = var4;
               }

               this.D(var4, (int)-3800511217567530968L);
               this.D = true;
               return true;
            } else {
               return this.D && this.v();
            }
         }
      } else {
         this.E = -1L;
         return this.D && this.v();
      }
   }

   boolean v() {
      SpeedMineModule.y();
      boolean var4 = false;
      if (this.u != -1 && U(this.O().player.getOffhandItem()) && this.O().player.containerMenu.getSlot(this.u).getItem().is(Items.TOTEM_OF_UNDYING)) {
         this.D(this.u, (int)4621649436316008488L);
         var4 = true;
      }

      this.D = false;
      this.u = -1;
      return var4;
   }

   static boolean U(ItemStack var0) {
      return var0.is(Items.ENCHANTED_GOLDEN_APPLE) || var0.is(Items.GOLDEN_APPLE);
   }

   int J() {
      SpeedMineModule.y();

      for (int var4 = 36; var4 < 45; var4++) {
         if (U(this.O().player.containerMenu.getSlot(var4).getItem())) {
            return var4;
         }
      }

      for (int var5 = 9; var5 < 36; var5++) {
         if (U(this.O().player.containerMenu.getSlot(var5).getItem())) {
            return var5;
         }
      }

      return -1;
   }

   void D(int var1, int var2) {
      this.O().gameMode.handleContainerInput(this.O().player.containerMenu.containerId, var1, var2, ContainerInput.SWAP, this.O().player);
      this.b = this.T.c();
   }

   int C(int var1) {
      SpeedMineModule.y();

      for (int var5 = 0; var5 < 9; var5++) {
         if (var5 != var1 && this.O().player.getInventory().getItem(var5).is(Items.TOTEM_OF_UNDYING)) {
            return var5;
         }
      }

      return -1;
   }

   int j(boolean var1) {
      SpeedMineModule.y();
      int var5 = 36 + this.O().player.getInventory().getSelectedSlot();

      for (int var6 = 36; var6 < 45; var6++) {
         if ((var1 || var6 != var5) && this.Q(var6)) {
            return var6;
         }
      }

      for (int var7 = 9; var7 < 36; var7++) {
         if (this.Q(var7)) {
            return var7;
         }
      }

      return -1;
   }

   boolean Q(int var1) {
      return this.O().player.containerMenu.getSlot(var1).getItem().is(Items.TOTEM_OF_UNDYING);
   }

   final Minecraft O() {
      return K;
   }

   private boolean eCaRMFEH() {
      return this.I.v();
   }
}
