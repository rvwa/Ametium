package com.ametium;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;

public class ColorSetting extends Setting {
   private static ColorValue v;
   public final BooleanSetting d = new BooleanSetting("Sync", false);
   public final BooleanSetting x = new BooleanSetting("Rainbow", false);
   public final NumberSetting S = NumberSetting.l("Speed", 4.0, 0.1, 50.0);
   public final NumberSetting J = NumberSetting.X("Saturation", 85, 0, 100);
   public final NumberSetting c = NumberSetting.X("Brightness", 100, 0, 100);
   private final boolean h;
   public static final ColorSetting L = new ColorSetting("Color", -9677417, false);

   public ColorSetting(String var1, int var2) {
      this(var1, var2, true);
   }

   public ColorSetting(String var1, int var2, boolean var3) {
      super(var1, var2);
      this.h = var3;
      this.d.m(this::rBaoRWLw);
      this.x.m(this::jxHAAvUn);
      this.S.m(this::XwzJyXRy);
      this.J.m(this::HUOSojTK);
      this.c.m(this::hNDJgnXS);
   }

   public boolean J() {
      return this.h && this.d.v();
   }

   public boolean c() {
      return this.J() ? L.x.v() : this.x.v();
   }

   public void I() {
      v = new ColorValue((Integer)this.Q, this.J(), this.x.v(), (Double)this.S.U(), (Double)this.J.U(), (Double)this.c.U());
   }

   public boolean C() {
      return v != null;
   }

   public void K() {
      if (v != null) {
         this.w(v.a0());
         this.d.w(v.KZ() && this.h);
         this.x.w(v.K8());
         this.S.G(v._D());
         this.J.G(v._c());
         this.c.G(v._u());
      }
   }

   public int z() {
      return this.R(0.0F);
   }

   public int R(float var1) {
      if (this.J()) {
         return this.D(L.R(var1));
      } else {
         return !this.x.v() ? (Integer)this.Q : this.c(this.B() + var1);
      }
   }

   public int c(float var1) {
      return this.J() ? this.D(L.c(var1)) : w(var1, this.Z() << 24, this.J.c() / 100.0F, this.c.c() / 100.0F);
   }

   private static int w(double var0, int var2, float var3, float var4) {
      return var2 | Color.HSBtoRGB((float)(var0 - Math.floor(var0)), var3, var4) & 16777215;
   }

   public ColorProvider X() {
      if (this.J()) {
         ColorProvider var9 = L.X();
         return this::HwXVfpsw;
      } else if (!this.x.v()) {
         return ColorProvider.w((Integer)this.Q);
      } else {
         double var4 = this.B();
         int var6 = this.Z() << 24;
         float var7 = this.J.c() / 100.0F;
         float var8 = this.c.c() / 100.0F;
         return ColorSetting::KDrlAEyf;
      }
   }

   public int r(int var1, int var2) {
      if (this.J()) {
         return this.D(L.r(var1, var2));
      } else if (!this.x.v()) {
         return (Integer)this.Q;
      } else {
         double var6 = this.B() - var1 * 0.0025 - var2 * 0.0015;
         return this.c((float)(var6 - Math.floor(var6)));
      }
   }

   private int D(int var1) {
      return this.Z() << 24 | var1 & 16777215;
   }

   public int Z() {
      return (Integer)this.Q >>> 24;
   }

   public void H(int var1) {
      this.w(this.Z() << 24 | var1 & 16777215);
   }

   public void G(int var1) {
      this.w(var1 << 24 | (Integer)this.Q & 16777215);
   }

   public float B() {
      if (this.J()) {
         return L.B();
      } else {
         long var4 = (long)(10000.0 / (Double)this.S.U());
         return (float)(System.currentTimeMillis() % var4) / (float)var4;
      }
   }

   @Override
   public JsonElement r() {
      JsonObject var4 = new JsonObject();
      var4.addProperty("color", (Number)this.Q);
      Setting.y();
      var4.addProperty("sync", this.d.v());
      var4.addProperty("rainbow", this.x.v());
      var4.addProperty("speed", (Number)this.S.U());
      var4.addProperty("saturation", (Number)this.J.U());
      var4.addProperty("brightness", (Number)this.c.U());
      return var4;
   }

   @Override
   public void b(JsonElement var1) {
      Setting.y();
      JsonObject var5 = var1.getAsJsonObject();
      if (var5.has("color")) {
         this.w(var5.get("color").getAsInt());
      }

      if (var5.has("sync")) {
         this.d.b(var5.get("sync"));
      }

      if (var5.has("rainbow")) {
         this.x.b(var5.get("rainbow"));
      }

      if (var5.has("speed")) {
         this.S.b(var5.get("speed"));
      }

      if (var5.has("saturation")) {
         this.J.b(var5.get("saturation"));
      }

      if (var5.has("brightness")) {
         this.c.b(var5.get("brightness"));
      }
   }

   private static int KDrlAEyf(double var0, int var2, float var3, float var4, double var5, double var7, double var9) {
      return w(var0 + var5 * 0.14 + var7 * 0.1 + var9 * 0.18, var2, var3, var4);
   }

   private int HwXVfpsw(ColorProvider var1, double var2, double var4, double var6) {
      return this.D(var1.B(var2, var4, var6));
   }

   private boolean hNDJgnXS() {
      return this.x.v() && !this.J();
   }

   private boolean HUOSojTK() {
      return this.x.v() && !this.J();
   }

   private boolean XwzJyXRy() {
      return this.x.v() && !this.J();
   }

   private boolean jxHAAvUn() {
      return !this.J();
   }

   private boolean rBaoRWLw() {
      return this.h;
   }
}
