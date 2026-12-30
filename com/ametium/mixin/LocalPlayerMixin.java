package com.ametium.mixin;

import com.ametium.AutoCrystalModule;
import com.ametium.KillAuraModule;
import com.ametium.ModuleManager;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({LocalPlayer.class})
public abstract class LocalPlayerMixin {
   @Unique
   private boolean fx0;
   @Unique
   private float fx1;
   @Unique
   private float fx2;

   @Inject(
      method = {"sendPosition"},
      at = {@At("HEAD")}
   )
   private void mx0(CallbackInfo var1) {
      this.fx0 = false;
      float[] var2 = null;
      AutoCrystalModule var3 = (AutoCrystalModule)ModuleManager.O(AutoCrystalModule.class);
      if (var3.u()) {
         var2 = var3.q();
      }

      if (var2 == null) {
         KillAuraModule var4 = (KillAuraModule)ModuleManager.O(KillAuraModule.class);
         if (var4.u()) {
            var2 = var4.t();
         }
      }

      if (var2 != null) {
         LocalPlayer var5 = (LocalPlayer)this;
         this.fx1 = var5.getYRot();
         this.fx2 = var5.getXRot();
         var5.setYRot(var2[0]);
         var5.setXRot(var2[1]);
         this.fx0 = true;
      }
   }

   @Inject(
      method = {"sendPosition"},
      at = {@At("RETURN")}
   )
   private void mx1(CallbackInfo var1) {
      LocalPlayer var2 = (LocalPlayer)this;
      AutoCrystalModule var3 = (AutoCrystalModule)ModuleManager.O(AutoCrystalModule.class);
      KillAuraModule var4 = (KillAuraModule)ModuleManager.O(KillAuraModule.class);
      if (var3.u()) {
         var3.n(var2.getYRot());
      }

      if (var4.u()) {
         var4.Y(var2.getYRot());
         var4.w();
      }

      if (this.fx0) {
         var2.setYRot(this.fx1);
         var2.setXRot(this.fx2);
         this.fx0 = false;
      }
   }
}
