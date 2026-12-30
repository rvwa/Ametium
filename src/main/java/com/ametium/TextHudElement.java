package com.ametium;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public abstract class TextHudElement extends HudElement {
   private int X;
   private final ColorSetting I = (ColorSetting)this.N(X("Label Color"));
   private final ColorSetting p = (ColorSetting)this.N(new ColorSetting("Value Color", -1));
   private final HudBackground z = new HudBackground(this, false, -1877995500);
   private final BooleanSetting m = (BooleanSetting)this.N(new BooleanSetting("Shadow", true));
   private String i = "";
   private String k = "";
   private String c = "";

   protected TextHudElement(String var1, int var2, int var3, int var4, int var5, boolean var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   protected Setting k(Setting var1) {
      return this.j(this.X++, var1);
   }

   protected abstract String O();

   protected abstract String Z(boolean var1);

   protected String Q(boolean var1) {
      return "";
   }

   protected ColorSetting h() {
      return this.p;
   }

   @Override
   protected void K(boolean var1) {
      boolean var4 = GameInfo.D();
      this.i = this.O() + " ";
      this.k = this.Z(var4);
      this.c = this.Q(var4);
      this.q = HudText.l(this.i + this.k + this.c) + 4;
      this.N = 11;
   }

   @Override
   protected void G(GuiGraphicsExtractor var1, boolean var2) {
      this.z.q(var1, this.A, this.R, this.A + this.q, this.R + this.N);
      int var3 = this.A + 2;
      int var4 = this.R + 2;
      var3 += HudText.c(var1, this.i, var3, var4, this.I, this.m.v());
      var3 += HudText.c(var1, this.k, var3, var4, this.p, this.m.v());
      HudText.c(var1, this.c, var3, var4, this.h(), this.m.v());
   }
}
