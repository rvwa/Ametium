package com.ametium;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BlockHighlightModule extends Module {
   final EnumSetting Z = (EnumSetting)this.e(new EnumSetting("Shape", EspShape.Both));
   final BooleanSetting b = (BooleanSetting)this.e(new BooleanSetting("Full Block", false));
   final ColorSetting y = (ColorSetting)this.e(new ColorSetting("Sides", 879515031));
   final ColorSetting h = (ColorSetting)this.e(new ColorSetting("Lines", -9677417));

   public BlockHighlightModule() {
      super("BlockHighlight", Category.RENDER);
   }

   @Override
   public void y(LevelRenderContext var1) {
      String var4 = SpeedMineModule.y();
      if (this.c().level != null && this.c().hitResult instanceof BlockHitResult var5 && var5.getType() == Type.BLOCK) {
         BlockPos var15 = var5.getBlockPos();
         BlockState var7 = this.c().level.getBlockState(var15);
         if (!var7.isAir()) {
            ColorProvider var8 = this.y.X();
            ColorProvider var9 = this.h.X();
            VoxelShape var10 = var7.getShape(this.c().level, var15);
            if (!this.b.v() && !var10.isEmpty()) {
               List var11 = var10.toAabbs();
               if (var11.size() == 1) {
                  EspRenderer.S(var1, new EspBox(((AABB)var11.get(0)).move(var15), var8, var9), (EspShape)this.Z.U());
               } else {
                  ArrayList var12 = new ArrayList(var11.size());

                  for (AABB var14 : var11) {
                     var12.add(new EspBox(var14.move(var15), var8, var9));
                  }

                  EspRenderer.N(var1, var12, (EspShape)this.Z.U());
               }
            } else {
               EspRenderer.S(var1, new EspBox(new AABB(var15), var8, var9), (EspShape)this.Z.U());
            }
         }
      }
   }

   final Minecraft c() {
      return K;
   }
}
