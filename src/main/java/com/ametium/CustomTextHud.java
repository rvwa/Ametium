package com.ametium;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public class CustomTextHud extends HudElement {
   private final StringSetting k = (StringSetting)this.N(new StringSetting("Text", "Hello, World!", 48));
   private final ColorSetting r = (ColorSetting)this.N(X("Color"));
   private final HudBackground y = new HudBackground(this, false, -1877995500);
   private final BooleanSetting a = (BooleanSetting)this.N(new BooleanSetting("Shadow", true));
   private String i = "";

   public CustomTextHud() {
      super("Custom Text", 1, 0, 0, D(0), false);
   }

   @Override
   protected void K(boolean var1) {
      this.i = PlaceholderFormatter.J((String)this.k.U());
      if (this.i.isEmpty()) {
         this.i = this.M();
      }

      this.q = HudText.l(this.i) + 4;
      this.N = 11;
   }

   @Override
   protected void G(GuiGraphicsExtractor var1, boolean var2) {
      this.y.q(var1, this.A, this.R, this.A + this.q, this.R + this.N);
      HudText.c(var1, this.i, this.A + 2, this.R + 2, this.r, this.a.v());
   }
}
