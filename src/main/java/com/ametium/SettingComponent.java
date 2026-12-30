package com.ametium;

import java.util.Objects;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public abstract class SettingComponent {
   protected int N;
   protected int I;
   protected int D;
   private static Module[] p;
   private static final String f = "No widget for ";

   public static SettingComponent Y(Setting var0) {
      Objects.requireNonNull(var0);
      p();

      return (SettingComponent)(switch (var0) {
         case ExpandableBooleanSetting var6 -> new ExpandableBooleanComponent(var6);
         case BooleanSetting var7 -> new BooleanComponent(var7);
         case NumberSetting var8 -> new NumberComponent(var8);
         case EnumSetting var9 -> new EnumComponent(var9);
         case StringSetting var10 -> new StringComponent(var10);
         case ColorSetting var11 -> new ColorComponent(var11);
         case RegistryListSetting var12 -> new RegistryListComponent(var12);
         case ButtonSetting var13 -> new ButtonComponent(var13);
         case KeybindSetting var14 -> new KeybindComponent(var14);
         default -> throw new IllegalArgumentException(f + var0.getClass().getSimpleName());
      });
   }

   public abstract Setting U();

   public int P() {
      return 14;
   }

   public final void q(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6) {
      Module[] var9 = p();
      this.N = var2;
      this.I = var3;
      this.D = var4;
      if (var5 >= var2 && var5 < var2 + var4 && var6 >= var3 && var6 < var3 + 14) {
         var1.fill(var2, var3, var2 + var4, var3 + 14, 184549375);
      }

      this.X(var1, var5, var6);
   }

   protected abstract void X(GuiGraphicsExtractor var1, int var2, int var3);

   public boolean p(double var1, double var3) {
      return var1 >= this.N && var1 < this.N + this.D && var3 >= this.I && var3 < this.I + this.P();
   }

   public boolean S(double var1, double var3, int var5, boolean var6) {
      return false;
   }

   public void J(double var1, double var3) {
   }

   public void R() {
   }

   public boolean g(double var1, double var3, double var5) {
      return false;
   }

   public boolean S(int var1, int var2) {
      return false;
   }

   public void V(char var1) {
   }

   public boolean B() {
      return false;
   }

   public void P() {
   }

   public static Module[] p() {
      return p;
   }
}
