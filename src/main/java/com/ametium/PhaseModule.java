package com.ametium;

import com.ametium.mixin.ClientLevelAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Items;

public class PhaseModule extends Module {
   final NumberSetting v = (NumberSetting)this.e(NumberSetting.l("Pitch", 85.0, 0.0, 90.0));

   public PhaseModule() {
      super("Phase", Category.MOVEMENT);
   }

   @Override
   public void e() {
      this.P();
      this.E(false);
   }

   void P() {
      String var3 = SpeedMineModule.y();
      if (this.C().player.getOffhandItem().is(Items.ENDER_PEARL)) {
         this.q(InteractionHand.OFF_HAND);
      } else if (this.E(0, 9) != -1) {
         int var4 = this.E(0, 9);
         int var5 = this.C().player.getInventory().getSelectedSlot();
         if (var4 != var5) {
            this.C().getConnection().send(new ServerboundSetCarriedItemPacket(var4));
         }

         this.q(InteractionHand.MAIN_HAND);
         if (var4 != var5) {
            this.C().getConnection().send(new ServerboundSetCarriedItemPacket(var5));
         }
      } else {
         if (this.E(9, 36) == -1 || this.C().player.containerMenu != this.C().player.inventoryMenu) {
            return;
         }

         int var6 = this.E(9, 36);
         int var7 = this.C().player.inventoryMenu.containerId;
         this.C().gameMode.handleContainerInput(var7, var6, 40, ContainerInput.SWAP, this.C().player);
         this.q(InteractionHand.OFF_HAND);
         this.C().gameMode.handleContainerInput(var7, var6, 40, ContainerInput.SWAP, this.C().player);
      }

      this.C()
         .getConnection()
         .send(new Rot(this.C().player.getYRot(), this.C().player.getXRot(), this.C().player.onGround(), this.C().player.horizontalCollision));
   }

   void q(InteractionHand var1) {
      SpeedMineModule.y();
      BlockStatePredictionHandler var5 = ((ClientLevelAccessor)K.level).invokeGetBlockStatePredictionHandler();
      BlockStatePredictionHandler var6 = var5.startPredicting();

      try {
         K.getConnection().send(new ServerboundUseItemPacket(var1, var6.currentSequence(), K.player.getYRot(), this.v.q()));
      } catch (Throwable var10) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var9) {
               var10.addSuppressed(var9);
            }
         }

         throw var10;
      }

      if (var6 != null) {
         var6.close();
      }
   }

   int E(int var1, int var2) {
      SpeedMineModule.y();

      for (int var6 = var1; var6 < var2; var6++) {
         if (this.C().player.getInventory().getItem(var6).is(Items.ENDER_PEARL)) {
            return var6;
         }
      }

      return -1;
   }

   final Minecraft C() {
      return K;
   }
}
