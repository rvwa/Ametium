package com.ametium;

import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;

public class CoordsHud extends TextHudElement {
   private final BooleanSetting m = (BooleanSetting)this.k(new BooleanSetting("Nether Coords", true));
   private final ColorSetting p = (ColorSetting)this.k(new ColorSetting("Nether Color", -7500403));

   public CoordsHud() {
      super("Coords", 0, 2, 0, w(0), true);
      this.p.m(this.m::v);
   }

   @Override
   protected String O() {
      return "XYZ";
   }

   @Override
   protected String Z(boolean var1) {
      return !var1 ? "0, 64, 0" : Mth.floor(v.player.getX()) + ", " + Mth.floor(v.player.getY()) + ", " + Mth.floor(v.player.getZ());
   }

   @Override
   protected String Q(boolean var1) {
      if (!this.m.v()) {
         return "";
      } else if (!var1) {
         return " [0, 0]";
      } else {
         double var5 = v.level.dimension() == Level.NETHER ? 8.0 : 0.125;
         return " [" + Mth.floor(v.player.getX() * var5) + ", " + Mth.floor(v.player.getZ() * var5) + "]";
      }
   }

   @Override
   protected ColorSetting h() {
      return this.p;
   }
}
