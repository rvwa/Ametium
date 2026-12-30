package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class AnchorMacroModule extends Module {
   final EnumSetting H = (EnumSetting)this.e(new EnumSetting("Mode", AnchorMacroMode.Hold));
   final NumberSetting D = (NumberSetting)this.e(NumberSetting.X("Explode Slot", 1, 1, 9));
   final BooleanSetting e = (BooleanSetting)this.e(new BooleanSetting("Custom Delay", false));
   final NumberSetting w = (NumberSetting)this.e(NumberSetting.X("Delay", 0, 0, 10));
   AnchorMacroState y = AnchorMacroState.IDLE;
   int M;

   public AnchorMacroModule() {
      super("AnchorMacro", Category.COMBAT);
      this.w.m(this.e::v);
   }

   @Override
   protected void u() {
      this.L();
   }

   @Override
   public void e() {
      String var3 = SpeedMineModule.y();
      if (this.H.n(AnchorMacroMode.Hold) && !this.y().options.keyUse.isDown()) {
         this.L();
      } else if (this.y().hitResult instanceof BlockHitResult var4) {
         BlockState var7 = this.y().level.getBlockState(var4.getBlockPos());
         if (!var7.is(Blocks.RESPAWN_ANCHOR)) {
            this.L();
         } else {
            switch (AnchorMacroSwitchMap.E[this.y.ordinal()]) {
               case 1:
                  if ((Integer)var7.getValue(RespawnAnchorBlock.CHARGE) > 0) {
                     this.x(var4);
                     return;
                  }

                  int var6 = this.O();
                  if (var6 == -1) {
                     this.L();
                     return;
                  }

                  this.K(var6, var4);
                  if (this.e.v() && this.w.c() > 0) {
                     this.M = this.w.c();
                     this.y = AnchorMacroState.WAITING;
                  } else {
                     this.y = AnchorMacroState.EXPLODE;
                  }
                  break;
               case 2:
                  if (--this.M <= 0) {
                     this.y = AnchorMacroState.EXPLODE;
                  }
                  break;
               case 3:
                  this.x(var4);
            }
         }
      } else {
         this.L();
      }
   }

   void x(BlockHitResult var1) {
      this.K(this.D.c() - 1, var1);
      this.L();
   }

   void K(int var1, BlockHitResult var2) {
      this.y().player.getInventory().setSelectedSlot(var1);
      this.y().gameMode.useItemOn(this.y().player, InteractionHand.MAIN_HAND, var2);
      this.y().player.swing(InteractionHand.MAIN_HAND);
   }

   int O() {
      SpeedMineModule.y();

      for (int var4 = 0; var4 < (int)-5075829952851476471L; var4++) {
         if (this.y().player.getInventory().getItem(var4).is(Items.GLOWSTONE)) {
            return var4;
         }
      }

      return -1;
   }

   void L() {
      this.y = AnchorMacroState.IDLE;
      this.M = 0;
   }

   final Minecraft y() {
      return K;
   }
}
