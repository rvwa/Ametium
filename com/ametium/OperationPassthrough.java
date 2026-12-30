package com.ametium;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.joml.Matrix4fc;

public class OperationPassthrough {
   OperationPassthrough() {
   }

   static void oukEptRa(Operation var0, GameRenderer var1, CameraRenderState var2, float var3, Matrix4fc var4) {
      var0.call(new Object[]{var1, var2, var3, var4});
   }
}
