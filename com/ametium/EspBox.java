package com.ametium;

import net.minecraft.world.phys.AABB;

public record EspBox() {
   private final AABB u7;
   private final ColorProvider xa;
   private final ColorProvider xK;
   private final int g9;

   public EspBox(AABB var1, ColorProvider var2, ColorProvider var3) {
      this(var1, var2, var3, 0);
   }

   public EspBox(AABB var1, ColorProvider var2, ColorProvider var3, int var4) {
      this.u7 = var1;
      this.xa = var2;
      this.xK = var3;
      this.g9 = var4;
   }
}
