package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class ReachModule extends Module {
   final NumberSetting s = (NumberSetting)this.e(NumberSetting.l("Blocks", 5.0, 4.5, 6.0));
   final NumberSetting m = (NumberSetting)this.e(NumberSetting.l("Entities", 3.5, 3.0, 6.0));

   public ReachModule() {
      super("Reach", Category.PLAYER);
   }

   @Override
   public void e() {
      M(Attributes.BLOCK_INTERACTION_RANGE, (Double)this.s.U());
      M(Attributes.ENTITY_INTERACTION_RANGE, (Double)this.m.U());
   }

   @Override
   protected void o() {
      if (this.b().player != null) {
         M(Attributes.BLOCK_INTERACTION_RANGE, ((Attribute)Attributes.BLOCK_INTERACTION_RANGE.value()).getDefaultValue());
         M(Attributes.ENTITY_INTERACTION_RANGE, ((Attribute)Attributes.ENTITY_INTERACTION_RANGE.value()).getDefaultValue());
      }
   }

   static void M(Holder var0, double var1) {
      SpeedMineModule.y();
      AttributeInstance var6 = L().player.getAttribute(var0);
      if (var6 != null && var6.getBaseValue() != var1) {
         var6.setBaseValue(var1);
      }
   }

   final Minecraft b() {
      return K;
   }

   static final Minecraft L() {
      return K;
   }
}
