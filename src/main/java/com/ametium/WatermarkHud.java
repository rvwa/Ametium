package com.ametium;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public class WatermarkHud extends HudElement {
   private final StringSetting h = (StringSetting)this.N(new StringSetting("Text", "Ametium Client v1", 24));
   private final ColorSetting V = (ColorSetting)this.N(X("Color"));
   private final NumberSetting F = (NumberSetting)this.N(NumberSetting.l("Scale", 1.0, 1.0, 3.0));
   private final BooleanSetting X = (BooleanSetting)this.N(new BooleanSetting("Shadow", true));

   public WatermarkHud() {
      super("Watermark", 0, 0, 0, 0, true);
   }

   @Override
   protected void K(boolean var1) {
      float var2 = ((Double)this.F.U()).floatValue();
      this.q = HudText.b((String)this.h.U(), var2) + 4;
      this.N = Math.round(8.0F * var2) + 4;
   }

   @Override
   protected void G(GuiGraphicsExtractor var1, boolean var2) {
      HudText.G(var1, (String)this.h.U(), this.A + 2, this.R + 2, this.V, this.X.v(), ((Double)this.F.U()).floatValue());
   }
}
