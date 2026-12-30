package com.ametium;

public class ColorModule extends Module {
   public final ColorSetting w = (ColorSetting)this.e(ColorSetting.L);

   public ColorModule() {
      super("Color", Category.CLIENT);
      this.E(true);
   }
}
