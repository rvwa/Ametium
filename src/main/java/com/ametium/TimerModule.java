package com.ametium;

public class TimerModule extends Module {
   final NumberSetting H = (NumberSetting)this.e(NumberSetting.l("Speed", 1.2, 0.1, 5.0));

   public TimerModule() {
      super("Timer", Category.PLAYER);
   }

   public static float M() {
      SpeedMineModule.y();
      TimerModule var3 = (TimerModule)ModuleManager.O(TimerModule.class);
      return var3.u() ? ((Double)var3.H.U()).floatValue() : 1.0F;
   }
}
