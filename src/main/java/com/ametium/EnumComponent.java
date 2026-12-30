package com.ametium;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public class EnumComponent extends SettingComponent {
   private final EnumSetting w;
   private boolean i;

   EnumComponent(EnumSetting var1) {
      this.w = var1;
   }

   public EnumSetting l() {
      return this.w;
   }

   @Override
   public int P() {
      return this.i ? 14 * (1 + this.w.J().length) : 14;
   }

   @Override
   protected void X(GuiGraphicsExtractor var1, int var2, int var3) {
      Module[] var6 = SettingComponent.p();
      if (this.w.G()) {
         UiRenderer.D(var1, this.N, this.I, this.N + this.D, this.I + 14, ClickGuiTheme::d);
      }

      UiRenderer.Z(var1, this.w.f(), ((Enum)this.w.U()).toString(), this.N, this.I, this.w.G() ? -1 : -3355444, -4671304);
      if (this.i) {
         Enum[] var7 = this.w.J();

         for (int var8 = 0; var8 < var7.length; var8++) {
            int var9 = this.I + 14 * (var8 + 1);
            boolean var10 = var7[var8] == this.w.U();
            if (var10) {
               UiRenderer.D(var1, this.N, var9, this.N + this.D, var9 + 14, ClickGuiTheme::d);
            }

            String var11 = var7[var8].toString();
            int var12 = this.N + (this.D - AmetiumFonts.H(var11)) / 2;
            UiRenderer.Z(var1, var11, var12, var9 + 2, var10 ? -1 : -7500403);
         }
      }
   }

   @Override
   public boolean S(double var1, double var3, int var5, boolean var6) {
      SettingComponent.p();
      int var10 = (int)((var3 - this.I) / 14.0);
      if (var5 == 1) {
         this.i = !this.i;
      } else if (this.i && var10 > 0) {
         if (var5 != 0) {
            return false;
         }

         this.w.w(this.w.J()[var10 - 1]);
      } else {
         if (var5 != 0) {
            return false;
         }

         this.w.U();
      }

      return true;
   }

   @Override
   public Setting U() {
      return this.l();
   }
}
