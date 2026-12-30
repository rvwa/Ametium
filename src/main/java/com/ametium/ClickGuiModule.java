package com.ametium;

import net.minecraft.client.Minecraft;

public class ClickGuiModule extends Module {
   public final ColorSetting z = (ColorSetting)this.e(new ColorSetting("Accent", -9677417));
   public final ColorSetting h = (ColorSetting)this.e(new ColorSetting("Background", -1207170546));
   public final NumberSetting H = (NumberSetting)this.e(NumberSetting.X("Scale", 100, 1, 100));
   public final BooleanSetting d = (BooleanSetting)this.e(new BooleanSetting("Outline", true));
   public final BooleanSetting n = (BooleanSetting)this.e(new BooleanSetting("Blur", true));
   public final NumberSetting T = (NumberSetting)this.e(NumberSetting.X("Strength", 15, 1, 30));
   public final BooleanSetting y = (BooleanSetting)this.e(new BooleanSetting("Module Fill", true));
   public final BooleanSetting m = (BooleanSetting)this.e(new BooleanSetting("Gradient", true));
   public final BooleanSetting R = (BooleanSetting)this.e(new BooleanSetting("Category Count", true));
   public final BooleanSetting G = (BooleanSetting)this.e(new BooleanSetting("Show Keybinds", false));
   public final BooleanSetting o = (BooleanSetting)this.e(new BooleanSetting("Expand Icon", true));
   public final BooleanSetting i = (BooleanSetting)this.e(new BooleanSetting("Sounds", true));
   ClickGuiScreen W;

   public ClickGuiModule() {
      super("ClickGui", Category.CLIENT, 89);
      this.m.m(this.y::v);
      this.T.m(this.n::v);
      this.e(new ButtonSetting("Reset Frames", ClickGuiModule::XMFlojIB));
   }

   @Override
   protected void u() {
      if (this.W == null) {
         this.W = new ClickGuiScreen();
      }

      this.a().gui.setScreen(this.W);
      this.E(false);
   }

   final Minecraft a() {
      return K;
   }

   private static void XMFlojIB() {
      SpeedMineModule.y();
      if (K.gui.screen() instanceof ClickGuiScreen var3) {
         var3.A();
      }
   }
}
