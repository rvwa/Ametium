package com.ametium;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public class WelcomerHud extends HudElement {
   private final StringSetting K = (StringSetting)this.N(new StringSetting("Greeting", "Wassup,", 24));
   private final ColorSetting e = (ColorSetting)this.N(X("Text Color"));
   private final ColorSetting Z = (ColorSetting)this.N(new ColorSetting("Name Color", -1));
   private final NumberSetting y = (NumberSetting)this.N(NumberSetting.l("Scale", 1.0, 1.0, 3.0));
   private final BooleanSetting F = (BooleanSetting)this.N(new BooleanSetting("Shadow", true));
   private String i = "";
   private String Y = "";

   public WelcomerHud() {
      super("Welcomer", 1, 0, 0, 0, false);
   }

   @Override
   protected void K(boolean var1) {
      HudElement.Y();
      float var5 = ((Double)this.y.U()).floatValue();
      this.i = ((String)this.K.U()).isEmpty() ? "" : (String)this.K.U() + " ";
      this.Y = GameInfo.i();
      this.q = HudText.b(this.i + this.Y + "!", var5) + 4;
      this.N = Math.round(8.0F * var5) + 4;
   }

   @Override
   protected void G(GuiGraphicsExtractor var1, boolean var2) {
      float var3 = ((Double)this.y.U()).floatValue();
      int var4 = this.A + 2;
      int var5 = this.R + 2;
      var4 += HudText.G(var1, this.i, var4, var5, this.e, this.F.v(), var3);
      var4 += HudText.G(var1, this.Y, var4, var5, this.Z, this.F.v(), var3);
      HudText.G(var1, "!", var4, var5, this.e, this.F.v(), var3);
   }
}
