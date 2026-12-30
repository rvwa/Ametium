package com.ametium;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public class KeybindComponent extends SettingComponent {
   private final KeybindSetting R;
   private boolean Q;

   KeybindComponent(KeybindSetting var1) {
      this.R = var1;
   }

   public KeybindSetting Y() {
      return this.R;
   }

   @Override
   protected void X(GuiGraphicsExtractor var1, int var2, int var3) {
      UiRenderer.Z(var1, this.R.f(), this.Q ? "..." : KeyNames.O((Integer)this.R.U()), this.N, this.I, -6645094, this.Q ? -1 : -7500403);
   }

   @Override
   public boolean S(double var1, double var3, int var5, boolean var6) {
      if (!this.Q) {
         this.Q = true;
         return true;
      } else {
         this.R.w(var5 == 1 ? -1 : KeyNames.O(var5));
         this.Q = false;
         return true;
      }
   }

   @Override
   public boolean S(int var1, int var2) {
      boolean var6 = var1 == 256 || var1 == 261 || var1 == 259;
      this.R.w(var6 ? -1 : var1);
      this.Q = false;
      return true;
   }

   @Override
   public boolean B() {
      return this.Q;
   }

   @Override
   public void P() {
      this.Q = false;
   }

   @Override
   public Setting U() {
      return this.Y();
   }
}
