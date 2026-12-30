package com.ametium;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public class EffectsHud extends HudElement {
   private static EffectsHud c;
   private final BooleanSetting a = (BooleanSetting)this.N(new BooleanSetting("Hide Vanilla", true));
   private final BooleanSetting g = (BooleanSetting)this.N(new BooleanSetting("Effect Colors", true));
   private final ColorSetting j = (ColorSetting)this.N(X("Name Color"));
   private final ColorSetting Y = (ColorSetting)this.N(new ColorSetting("Duration Color", -1));
   private final HudBackground k = new HudBackground(this, false, -1877995500);
   private final BooleanSetting F = (BooleanSetting)this.N(new BooleanSetting("Shadow", true));
   private final List u = new ArrayList();
   private static final String e = ": ";

   public EffectsHud() {
      super("Effects", 2, 2, 0, 0, true);
      c = this;
      this.j.m(this::uaMXCXnx);
      HudElementRegistry.replaceElement(VanillaHudElements.MOB_EFFECTS, EffectsHud::fcCznHeT);
   }

   private static boolean U() {
      HudElement.Y();
      EffectsHud var3 = c;
      return var3 != null && var3.r() && var3.a.v() && ModuleManager.z(HUDModule.class);
   }

   @Override
   protected void K(boolean var1) {
      HudElement.Y();
      this.u.clear();
      if (v.player != null) {
         v.player.getActiveEffects().stream().sorted(Comparator.comparingInt(EffectsHud::XUnWrOKQ).reversed()).forEach(this::WkjxUgAQ);
      }

      if (var1 && this.u.isEmpty()) {
         this.u.add(D(MobEffects.FIRE_RESISTANCE, 0, "4:42"));
         this.u.add(D(MobEffects.REGENERATION, 1, "0:02"));
      }

      int var5 = 0;

      for (EffectEntry var7 : this.u) {
         var5 = Math.max(var5, var7.a7());
      }

      this.q = 4 + var5;
      this.N = Math.max(this.u.size(), 1) * 11;
   }

   private static EffectEntry D(Holder var0, int var1, String var2) {
      String var6 = ((MobEffect)var0.value()).getDisplayName().getString() + (var1 > 0 ? " " + (var1 + 1) : "") + e;
      return new EffectEntry(var6, var2, 0xFF000000 | ((MobEffect)var0.value()).getColor(), HudText.l(var6) + HudText.l(var2));
   }

   private static String S(MobEffectInstance var0) {
      if (var0.isInfiniteDuration()) {
         return "**:**";
      } else {
         int var4 = var0.getDuration() / 20;
         return var4 >= 3600 ? String.format("%d:%02d:%02d", var4 / 3600, var4 / 60 % 60, var4 % 60) : String.format("%d:%02d", var4 / 60, var4 % 60);
      }
   }

   @Override
   protected void G(GuiGraphicsExtractor var1, boolean var2) {
      String[] var5 = HudElement.Y();
      this.k.q(var1, this.A, this.R, this.A + this.q, this.R + this.N);
      int var6 = this.z() ? this.R + this.N - this.u.size() * 11 : this.R;

      for (EffectEntry var8 : this.u) {
         int var9 = this.k(4 + var8.a7()) + 2;
         if (this.g.v()) {
            var9 += HudText.a(var1, var8.q_(), var9, var6 + 2, var8.aH(), this.F.v());
         } else {
            var9 += HudText.c(var1, var8.q_(), var9, var6 + 2, this.j, this.F.v());
         }

         HudText.c(var1, var8.qn(), var9, var6 + 2, this.Y, this.F.v());
         var6 += 11;
      }
   }

   private void WkjxUgAQ(MobEffectInstance var1) {
      this.u.add(D(var1.getEffect(), var1.getAmplifier(), S(var1)));
   }

   private static int XUnWrOKQ(MobEffectInstance var0) {
      return var0.isInfiniteDuration() ? Integer.MAX_VALUE : var0.getDuration();
   }

   private static net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement fcCznHeT(net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement var0) {
      return EffectsHud::IQvfWHlv;
   }

   private static void IQvfWHlv(net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement var0, GuiGraphicsExtractor var1, DeltaTracker var2) {
      if (!U()) {
         var0.extractRenderState(var1, var2);
      }
   }

   private boolean uaMXCXnx() {
      return !this.g.v();
   }
}
