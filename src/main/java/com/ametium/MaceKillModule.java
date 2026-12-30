package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Items;

public class MaceKillModule extends Module {
   final EnumSetting r;
   final NumberSetting U;
   final NumberSetting Z;
   final EnumSetting F;
   final NumberSetting[] X;
   private static final String b = "Hit ";

   public MaceKillModule() {
      SpeedMineModule.y();
      super("MaceKill", Category.COMBAT);
      this.r = (EnumSetting)this.e(new EnumSetting("Page", MaceKillPage.General).c());
      this.U = (NumberSetting)this.e(NumberSetting.X("Hit Amount", 3, 1, 90));
      this.Z = (NumberSetting)this.e(NumberSetting.X("Spoof Packets", 4, 1, 10));
      this.F = (EnumSetting)this.e(new EnumSetting("Auto Switch", MaceKillAutoSwitch.Silent));
      this.X = new NumberSetting[90];
      this.U.m(c(this.r, MaceKillPage.General));
      this.Z.m(c(this.r, MaceKillPage.General));
      this.F.m(c(this.r, MaceKillPage.General));

      for (int var4 = 0; var4 < 90; var4++) {
         this.X[var4] = (NumberSetting)this.e(NumberSetting.X(b + (var4 + 1), Math.min(100 + var4 * 20, 1000), 1, 1000));
         this.X[var4].m(this::zJSGwMPa);
      }
   }

   public void z(Entity var1) {
      if (this.s().player != null && this.s().level != null && this.s().getConnection() != null) {
         int var5 = this.w();
         if (var5 != -1) {
            Inventory var6 = this.s().player.getInventory();
            int var7 = var6.getSelectedSlot();
            boolean var8 = var5 != var7 && this.F.U() != MaceKillAutoSwitch.None;
            if (var5 == var7 || var8) {
               if (var8) {
                  if (this.F.U() == MaceKillAutoSwitch.Normal) {
                     var6.setSelectedSlot(var5);
                  }

                  this.s().getConnection().send(new ServerboundSetCarriedItemPacket(var5));
               }

               this.Q(var1);
               if (var8 && this.F.U() == MaceKillAutoSwitch.Silent) {
                  this.s().getConnection().send(new ServerboundSetCarriedItemPacket(var7));
               }
            }
         }
      }
   }

   public void Q(Entity var1) {
      SpeedMineModule.y();
      int var5 = Math.min(this.U.c(), 90);

      for (int var6 = 0; var6 < var5; var6++) {
         this.D(this.X[var6].c(), var1);
         this.s().getConnection().send(new ServerboundAttackPacket(var1.getId()));
         this.s().player.swing(InteractionHand.MAIN_HAND);
      }
   }

   void D(int var1, Entity var2) {
      SpeedMineModule.y();
      double var6 = var2.getX();
      double var8 = this.s().player.getY();
      double var10 = var2.getZ();

      for (int var12 = 0; var12 < this.Z.c(); var12++) {
         this.s().getConnection().send(new StatusOnly(false, false));
      }

      this.s().getConnection().send(new Pos(var6, var8 + var1, var10, false, false));
      this.s().getConnection().send(new Pos(var6, var8, var10, false, false));
   }

   int w() {
      SpeedMineModule.y();

      for (int var4 = 0; var4 < Inventory.getSelectionSize(); var4++) {
         if (this.s().player.getInventory().getItem(var4).is(Items.MACE)) {
            return var4;
         }
      }

      return -1;
   }

   final Minecraft s() {
      return K;
   }

   private boolean zJSGwMPa(int var1) {
      return this.r.n(MaceKillPage.Hits) && this.U.c() > var1;
   }
}
