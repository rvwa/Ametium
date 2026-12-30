package com.ametium;

public class HUDModule extends Module {
   final EnumSetting P = (EnumSetting)this.e(new EnumSetting("Font", HudFont.Sync));

   public HUDModule() {
      super("HUD", Category.CLIENT);
      this.e(new ButtonSetting("Edit HUD", HUDModule::rtWvZxcu));
      this.E(true);
   }

   public String v() {
      return switch (HUDSwitchMap.W[((HudFont)this.P.U()).ordinal()]) {
         case 1 -> null;
         case 2 -> "";
         case 3 -> FontFamily.Inter.googleName;
         case 4 -> FontFamily.Roboto.googleName;
         case 5 -> FontFamily.Arial.googleName;
         default -> throw new MatchException(null, null);
      };
   }

   private static void rtWvZxcu() {
      K.gui.setScreen(new HudEditorScreen(K.gui.screen()));
   }
}
