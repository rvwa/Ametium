package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public class CrystalMacroModule extends Module {
   final BooleanSetting M = (BooleanSetting)this.e(new BooleanSetting("Place", true));
   final NumberSetting O = (NumberSetting)this.e(NumberSetting.X("Place Delay", 0, 0, 10));
   final BooleanSetting F = (BooleanSetting)this.e(new BooleanSetting("Break", true));
   final NumberSetting Z = (NumberSetting)this.e(NumberSetting.X("Break Delay", 0, 0, 10));
   int P;
   int V;
   int E;

   public CrystalMacroModule() {
      super("CrystalMacro", Category.COMBAT);
      this.O.m(this.M::v);
      this.Z.m(this.F::v);
   }

   @Override
   protected void u() {
      this.P = 0;
      this.V = 0;
      this.E = 0;
   }

   @Override
   public void e() {
      if (this.P > 0) {
         this.P--;
      }

      if (this.V > 0) {
         this.V--;
      }

      if (this.E > 0) {
         this.E--;
      }

      if (this.f().options.keyUse.isDown()) {
         if (this.f().hitResult instanceof EntityHitResult var4 && var4.getEntity() instanceof EndCrystal var5) {
            if (this.F.v() && this.E <= 0 && this.V <= 0) {
               this.f().gameMode.attack(this.f().player, var5);
               this.f().player.swing(InteractionHand.MAIN_HAND);
               this.V = this.Z.c();
            }
         } else if (this.f().hitResult instanceof BlockHitResult var6) {
            BlockState var11 = this.f().level.getBlockState(var6.getBlockPos());
            boolean var8 = var11.is(Blocks.OBSIDIAN) || var11.is(Blocks.BEDROCK);
            if (var8 && this.M.v() && this.P <= 0 && this.f().player.getMainHandItem().is(Items.END_CRYSTAL)) {
               this.f().gameMode.useItemOn(this.f().player, InteractionHand.MAIN_HAND, var6);
               this.f().player.swing(InteractionHand.MAIN_HAND);
               this.P = this.O.c();
               this.E = 1;
            }
         }
      }
   }

   final Minecraft f() {
      return K;
   }
}
