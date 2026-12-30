package com.ametium;

import net.minecraft.world.phys.Vec3;

public class VelocityModule extends Module {
   final NumberSetting Y = (NumberSetting)this.e(NumberSetting.X("Horizontal", 0, 0, 100));
   final NumberSetting i = (NumberSetting)this.e(NumberSetting.X("Vertical", 0, 0, 100));

   public VelocityModule() {
      super("Velocity", Category.MOVEMENT);
   }

   public Vec3 B(Vec3 var1, Vec3 var2) {
      double var3 = (Double)this.Y.U() / 100.0;
      double var5 = (Double)this.i.U() / 100.0;
      Vec3 var7 = var2.subtract(var1);
      return var1.add(var7.x * var3, var7.y * var5, var7.z * var3);
   }
}
