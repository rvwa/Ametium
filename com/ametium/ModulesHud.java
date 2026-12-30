package com.ametium;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class ModulesHud extends HudElement {
   private static final List m = List.of("BlockESP", "Velocity", "Freecam", "NoFall");
   private final ColorSetting V = (ColorSetting)this.N(X("Color"));
   private final HudBackground r = new HudBackground(this, true, -1877995500);
   private final BooleanSetting h = (BooleanSetting)this.N(new BooleanSetting("Bar", true));
   private final ColorSetting Y = (ColorSetting)this.N(X("Bar Color"));
   private final BooleanSetting O = (BooleanSetting)this.N(new BooleanSetting("Animation", true));
   private final BooleanSetting x = (BooleanSetting)this.N(new BooleanSetting("Lowercase", false));
   private final BooleanSetting a = (BooleanSetting)this.N(new BooleanSetting("Shadow", true));
   private final Map e = new HashMap();
   private final List k = new ArrayList();
   private long P;

   public ModulesHud() {
      super("Modules", 2, 0, 0, 0, true);
      this.Y.m(this.h::v);
   }

   @Override
   protected void K(boolean var1) {
      HudElement.Y();
      long var5 = System.nanoTime();
      float var7 = this.P == 0L ? 1.0F : Math.min((float)(var5 - this.P) / 1.0E9F, 0.1F);
      this.P = var5;
      float var8 = this.O.v() ? Math.min(1.0F, var7 * 10.0F) : 1.0F;
      this.k.clear();

      for (Module var10 : ModuleManager.P()) {
         if (var10.P() != Category.CLIENT) {
            float var11 = var10.u() ? 1.0F : 0.0F;
            float var12 = this.e.getOrDefault(var10, 0.0F);
            var12 += (var11 - var12) * var8;
            if (Math.abs(var11 - var12) < 0.01F) {
               var12 = var11;
            }

            this.e.put(var10, var12);
            if (var12 > 0.0F) {
               this.k.add(this.E(var10.u(), var12));
            }
         }
      }

      if (var1 && this.k.isEmpty()) {
         for (String var15 : m) {
            this.k.add(this.E(var15, 1.0F));
         }
      }

      this.k.sort(Comparator.comparingInt(ModuleListEntry::_z).reversed());
      if (this.z()) {
         Collections.reverse(this.k);
      }

      int var14 = 0;

      for (ModuleListEntry var17 : this.k) {
         var14 = Math.max(var14, var17._z());
      }

      this.q = Math.max(var14, 20);
      this.N = Math.max(Math.round(this.e()), 11);
   }

   private ModuleListEntry E(String var1, float var2) {
      String var5 = this.x.v() ? var1.toLowerCase(Locale.ROOT) : var1;
      return new ModuleListEntry(var5, HudText.l(var5) + 6 + (this.h.v() ? 1 : 0), var2);
   }

   @Override
   protected void G(GuiGraphicsExtractor var1, boolean var2) {
      HudElement.Y();
      boolean var6 = this.d();
      float var7 = this.z() ? this.R + this.N - this.e() : this.R;

      for (ModuleListEntry var9 : this.k) {
         int var10 = Math.round(var7);
         int var11 = Math.round((1.0F - var9.xW()) * (var9._z() + 2));
         int var12 = this.k(var9._z()) + (var6 ? var11 : -var11);
         int var13 = var12 + var9._z();
         this.r.q(var1, var12, var10, var13, var10 + 11);
         int var14 = var12 + 3;
         if (this.h.v()) {
            if (var6) {
               HudText.z(var1, var13 - 1, var10, var13, var10 + 11, this.Y);
            } else {
               HudText.z(var1, var12, var10, var12 + 1, var10 + 11, this.Y);
               var14++;
            }
         }

         HudText.c(var1, var9._L(), var14, var10 + 2, this.V, this.a.v());
         var7 += 11.0F * var9.xW();
      }
   }

   private float e() {
      HudElement.Y();
      float var4 = 0.0F;

      for (ModuleListEntry var6 : this.k) {
         var4 += 11.0F * var6.xW();
      }

      return var4;
   }
}
