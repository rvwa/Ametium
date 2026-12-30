package com.ametium;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

public class NoRenderModule extends Module {
   final EnumSetting v = (EnumSetting)this.e(new EnumSetting("Page", NoRenderPage.World).c());
   public final BooleanSetting x = (BooleanSetting)this.e(new BooleanSetting("Walls", true));
   public final BooleanSetting D = (BooleanSetting)this.e(new BooleanSetting("Water", true));
   public final BooleanSetting X = (BooleanSetting)this.e(new BooleanSetting("Fire", true));
   public final BooleanSetting i = (BooleanSetting)this.e(new BooleanSetting("Fog", true));
   public final BooleanSetting j = (BooleanSetting)this.e(new BooleanSetting("Weather", true));
   public final BooleanSetting Q = (BooleanSetting)this.e(new BooleanSetting("Explosions", false));
   public final BooleanSetting V = (BooleanSetting)this.e(new BooleanSetting("Falling Blocks", false));
   public final BooleanSetting E = (BooleanSetting)this.e(new BooleanSetting("Armor Stands", false));
   public final BooleanSetting l = (BooleanSetting)this.e(new BooleanSetting("XP Orbs", false));
   public final BooleanSetting o = (BooleanSetting)this.e(new BooleanSetting("Hurt Cam", true));
   public final BooleanSetting u = (BooleanSetting)this.e(new BooleanSetting("Totem", true));
   public final BooleanSetting B = (BooleanSetting)this.e(new BooleanSetting("Overlays", true));
   public final BooleanSetting p = (BooleanSetting)this.e(new BooleanSetting("Boss Bar", false));
   public final BooleanSetting A = (BooleanSetting)this.e(new BooleanSetting("Scoreboard", false));
   public final BooleanSetting N = (BooleanSetting)this.e(new BooleanSetting("Titles", false));
   public final BooleanSetting f = (BooleanSetting)this.e(new BooleanSetting("Potion Icons", false));
   Double c;

   public NoRenderModule() {
      super("NoRender", Category.RENDER);
      this.x.m(c(this.v, NoRenderPage.World));
      this.D.m(c(this.v, NoRenderPage.World));
      this.X.m(c(this.v, NoRenderPage.World));
      this.i.m(c(this.v, NoRenderPage.World));
      this.j.m(c(this.v, NoRenderPage.World));
      this.Q.m(c(this.v, NoRenderPage.World));
      this.V.m(c(this.v, NoRenderPage.World));
      this.E.m(c(this.v, NoRenderPage.World));
      this.l.m(c(this.v, NoRenderPage.World));
      this.o.m(c(this.v, NoRenderPage.HUD));
      this.u.m(c(this.v, NoRenderPage.HUD));
      this.B.m(c(this.v, NoRenderPage.HUD));
      this.p.m(c(this.v, NoRenderPage.HUD));
      this.A.m(c(this.v, NoRenderPage.HUD));
      this.N.m(c(this.v, NoRenderPage.HUD));
      this.f.m(c(this.v, NoRenderPage.HUD));
      this.k(VanillaHudElements.MISC_OVERLAYS, this.B);
      this.k(VanillaHudElements.BOSS_BAR, this.p);
      this.k(VanillaHudElements.SCOREBOARD, this.A);
      this.k(VanillaHudElements.TITLE_AND_SUBTITLE, this.N);
      this.k(VanillaHudElements.MOB_EFFECTS, this.f);
   }

   public static boolean n(BooleanSetting var0) {
      return ModuleManager.z(NoRenderModule.class) && var0.v();
   }

   public static NoRenderModule y() {
      return (NoRenderModule)ModuleManager.O(NoRenderModule.class);
   }

   @Override
   public void e() {
      if (this.o.v()) {
         if (this.c == null) {
            this.c = (Double)this.a().options.damageTiltStrength().get();
         }

         this.a().options.damageTiltStrength().set(0.0);
      } else {
         this.t();
      }

      if (this.j.v()) {
         this.a().level.setRainLevel(0.0F);
         this.a().level.setThunderLevel(0.0F);
      }
   }

   @Override
   protected void o() {
      this.t();
   }

   void t() {
      if (this.c != null) {
         this.a().options.damageTiltStrength().set(this.c);
         this.c = null;
      }
   }

   void k(Identifier var1, BooleanSetting var2) {
      HudElementRegistry.replaceElement(var1, NoRenderModule::ULcdbGgz);
   }

   final Minecraft a() {
      return K;
   }

   static net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement ULcdbGgz(
      NoRenderModule var0, BooleanSetting var1, net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement var2
   ) {
      return NoRenderModule::luBLGlFG;
   }

   static void luBLGlFG(
      NoRenderModule var0, BooleanSetting var1, net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement var2, GuiGraphicsExtractor var3, DeltaTracker var4
   ) {
      if (!n(var1)) {
         var2.extractRenderState(var3, var4);
      }
   }
}
