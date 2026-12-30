package com.ametium;

public enum ConfigSection {
   ALL("All", true, true, true),
   MODULES("Modules", true, false, false),
   BINDS("Binds", false, false, false),
   COLORS("Colors", false, true, false),
   HUD("Hud", false, true, true);

   private final String x;
   final boolean j;
   final boolean Y;
   final boolean c;

   private ConfigSection(String var3, boolean var4, boolean var5, boolean var6) {
      this.x = var3;
      this.j = var4;
      this.Y = var5;
      this.c = var6;
   }

   boolean n(Setting var1) {
      return switch (this) {
         case ALL -> true;
         case MODULES -> !(var1 instanceof KeybindSetting) && !(var1 instanceof ColorSetting);
         case BINDS -> var1 instanceof KeybindSetting;
         case COLORS -> var1 instanceof ColorSetting;
         case HUD -> false;
      };
   }

   boolean i(Setting var1) {
      return switch (this) {
         case ALL, HUD -> true;
         default -> false;
         case COLORS -> var1 instanceof ColorSetting;
      };
   }
}
