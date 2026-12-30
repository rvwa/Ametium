package com.ametium;

public class FontModule extends Module {
   final EnumSetting f = (EnumSetting)this.e(new EnumSetting("Family", FontFamily.Inter));
   final NumberSetting b = (NumberSetting)this.e(NumberSetting.X("Size", 8, 4, 16));
   final NumberSetting W = (NumberSetting)this.e(NumberSetting.X("Offset X", 0, -10, 10));
   final NumberSetting Q = (NumberSetting)this.e(NumberSetting.X("Offset Y", 0, -10, 10));
   final BooleanSetting T = (BooleanSetting)this.e(new BooleanSetting("Glow", false));
   final NumberSetting R = (NumberSetting)this.e(NumberSetting.X("Glow Size", 2, 1, 4));
   final NumberSetting C = (NumberSetting)this.e(NumberSetting.X("Glow Alpha", 40, 5, 100));

   public FontModule() {
      super("Font", Category.CLIENT);
      this.R.m(this.T::v);
      this.C.m(this.T::v);
      this.E(true);
   }

   public String H() {
      return ((FontFamily)this.f.U()).googleName;
   }

   public float z() {
      return this.b.c();
   }

   public int V() {
      return this.u() ? this.W.c() : 0;
   }

   public int d() {
      return this.u() ? this.Q.c() : 0;
   }

   public boolean c() {
      return this.u() && this.T.v();
   }

   public int J() {
      return this.R.c();
   }

   public int m() {
      return this.C.c();
   }
}
