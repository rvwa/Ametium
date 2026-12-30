package com.ametium;

import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResult.Success;
import net.minecraft.world.InteractionResult.SwingSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class AirPlaceModule extends Module {
   final EnumSetting n = (EnumSetting)this.e(new EnumSetting("Page", AirPlacePage.General).c());
   final NumberSetting o = (NumberSetting)this.e(NumberSetting.l("Range", 4.5, 1.0, 6.0));
   final BooleanSetting A = (BooleanSetting)this.e(new BooleanSetting("Render", true));
   final EnumSetting h = (EnumSetting)this.e(new EnumSetting("Shape", EspShape.Both));
   final ColorSetting d = (ColorSetting)this.e(new ColorSetting("Side Color", 879515031));
   final ColorSetting W = (ColorSetting)this.e(new ColorSetting("Line Color", -9677417));

   public AirPlaceModule() {
      super("AirPlace", Category.PLAYER);
      this.o.m(c(this.n, AirPlacePage.General));
      this.A.m(c(this.n, AirPlacePage.Render));
      this.h.m(c(this.n, AirPlacePage.Render));
      this.d.m(c(this.n, AirPlacePage.Render));
      this.W.m(c(this.n, AirPlacePage.Render));
   }

   public boolean N() {
      SpeedMineModule.y();
      InteractionHand var4 = this.x();
      BlockPos var5 = this.X(1.0F);
      if (var4 != null && var5 != null) {
         BlockHitResult var6 = new BlockHitResult(Vec3.atCenterOf(var5), Direction.UP, var5, false);
         InteractionResult var7 = this.l().gameMode.useItemOn(this.l().player, var4, var6);
         if (var7 instanceof Success var8 && var8.swingSource() == SwingSource.CLIENT) {
            this.l().player.swing(var4);
         }

         return var7.consumesAction();
      } else {
         return false;
      }
   }

   @Override
   public void y(LevelRenderContext var1) {
      if (this.A.v() && this.x() != null) {
         BlockPos var5 = this.X(this.l().getDeltaTracker().getGameTimeDeltaPartialTick(false));
         if (var5 != null) {
            EspRenderer.S(var1, new EspBox(new AABB(var5), this.d.X(), this.W.X()), (EspShape)this.h.U());
         }
      }
   }

   InteractionHand x() {
      if (this.l().player == null) {
         return null;
      } else if (this.l().player.getMainHandItem().getItem() instanceof BlockItem) {
         return InteractionHand.MAIN_HAND;
      } else {
         return this.l().player.getOffhandItem().getItem() instanceof BlockItem ? InteractionHand.OFF_HAND : null;
      }
   }

   BlockPos X(float var1) {
      if (this.l().level != null && this.l().gui.screen() == null) {
         if (this.l().hitResult != null && this.l().hitResult.getType() != Type.MISS) {
            return null;
         } else {
            Entity var5 = this.l().getCameraEntity();
            if (var5 == null) {
               return null;
            } else {
               HitResult var6 = var5.pick((Double)this.o.U(), var1, false);
               if (var6.getType() != Type.MISS) {
                  return null;
               } else {
                  BlockPos var7 = BlockPos.containing(var6.getLocation());
                  if (!this.l().level.getBlockState(var7).canBeReplaced()) {
                     return null;
                  } else {
                     return !this.l().level.getWorldBorder().isWithinBounds(var7) ? null : var7;
                  }
               }
            }
         }
      } else {
         return null;
      }
   }

   final Minecraft l() {
      return K;
   }
}
