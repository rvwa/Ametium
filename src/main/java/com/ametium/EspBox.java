package com.ametium;

import net.minecraft.world.phys.AABB;

public record EspBox(AABB u7, ColorProvider xa, ColorProvider xK, int g9) {
   public EspBox(AABB var1, ColorProvider var2, ColorProvider var3) {
      this(var1, var2, var3, 0);
   }
}
