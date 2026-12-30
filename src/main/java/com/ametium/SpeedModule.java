package com.ametium;

import net.minecraft.client.Minecraft;

public class SpeedModule extends Module {
   final EnumSetting S = (EnumSetting)this.e(new EnumSetting("Mode", SpeedMode.Strafe));
   final NumberSetting u = (NumberSetting)this.e(NumberSetting.l("Factor", 1.5, 1.0, 5.0));
   final BooleanSetting p = (BooleanSetting)this.e(new BooleanSetting("Auto Jump", true));
   final BooleanSetting G = (BooleanSetting)this.e(new BooleanSetting("Pause In Liquid", true));
   final BooleanSetting N = (BooleanSetting)this.e(new BooleanSetting("Pause Sneaking", true));

   public SpeedModule() {
      super("Speed", Category.MOVEMENT);
      this.u.m(this::fuZRdfHc);
      this.p.m(this::axjEmwWe);
   }

   @Override
   public void e() {
      if (MovementUtil.p() && !this.U()) {
         switch (SpeedSwitchMap.B[((SpeedMode)this.S.U()).ordinal()]) {
            case 1:
               this.A();
               break;
            case 2:
               MovementUtil.f(MovementUtil.w() * (Double)this.u.U());
         }
      }
   }

   void A() {
      if (this.C().player.onGround()) {
         if (this.p.v()) {
            this.C().player.jumpFromGround();
         }
      } else {
         MovementUtil.f(Math.max(MovementUtil.V(), MovementUtil.w()));
      }
   }

   boolean U() {
      return this.G.v() && MovementUtil.K()
         || this.N.v() && this.C().player.isShiftKeyDown()
         || this.C().player.getAbilities().flying
         || this.C().player.isFallFlying()
         || this.C().player.isPassenger();
   }

   final Minecraft C() {
      return K;
   }

   private boolean axjEmwWe() {
      return this.S.n(SpeedMode.Strafe);
   }

   private boolean fuZRdfHc() {
      return this.S.n(SpeedMode.Vanilla);
   }
}
