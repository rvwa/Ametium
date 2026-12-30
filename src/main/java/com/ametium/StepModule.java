package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class StepModule extends Module {
   final NumberSetting V = (NumberSetting)this.e(NumberSetting.l("Height", 1.0, 0.6, 2.5));
   final BooleanSetting f = (BooleanSetting)this.e(new BooleanSetting("Pause Sneaking", true));

   public StepModule() {
      super("Step", Category.MOVEMENT);
   }

   @Override
   public void e() {
      boolean var4 = this.f.v() && this.h().player.isShiftKeyDown();
      I(var4 ? f() : (Double)this.V.U());
   }

   @Override
   protected void o() {
      if (this.h().player != null) {
         I(f());
      }
   }

   static void I(double var0) {
      SpeedMineModule.y();
      AttributeInstance var5 = M().player.getAttribute(Attributes.STEP_HEIGHT);
      if (var5 != null && var5.getBaseValue() != var0) {
         var5.setBaseValue(var0);
      }
   }

   static double f() {
      return ((Attribute)Attributes.STEP_HEIGHT.value()).getDefaultValue();
   }

   final Minecraft h() {
      return K;
   }

   static final Minecraft M() {
      return K;
   }
}
