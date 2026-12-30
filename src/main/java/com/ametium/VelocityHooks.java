package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public class VelocityHooks {
   VelocityHooks() {
   }

   public static void W(Object var0, Minecraft var1) {
      if (PendingVelocity.t.get(var0) != null && var1.isSameThread() && ModuleManager.z(VelocityModule.class)) {
         VelocityModule var5 = (VelocityModule)ModuleManager.O(VelocityModule.class);
         var1.player.setDeltaMovement(var5.B((Vec3)PendingVelocity.t.get(var0), var1.player.getDeltaMovement()));
         PendingVelocity.t.put(var0, null);
      }
   }
}
