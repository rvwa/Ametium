package com.ametium;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class GuiPanel {
   private final String Y;
   private final PanelContentProvider d;
   private final Map t = new LinkedHashMap();
   public int F;
   public int L;
   private boolean l;

   public GuiPanel(String var1, PanelContentProvider var2, int var3, int var4) {
      this.Y = var1;
      this.d = var2;
      this.F = var3;
      this.L = var4;
   }

   public Collection K() {
      return this.t.values();
   }

   public int J() {
      UiRenderer.Q();
      int var4 = 14;
      if (this.l) {
         return var4;
      } else {
         for (Object var6 : this.d.r()) {
            var4 += 14;
            SettingsList var7 = (SettingsList)this.t.get(var6);
            if (var7 != null) {
               var4 += var7.I();
            }
         }

         return var4;
      }
   }

   public boolean i(double var1, double var3) {
      return var1 >= this.F && var1 < this.F + 98 && var3 >= this.L && var3 < this.L + this.J();
   }

   public boolean v(double var1, double var3) {
      return var1 >= this.F && var1 < this.F + 98 && var3 >= this.L && var3 < this.L + 14;
   }

   public void a(GuiGraphicsExtractor var1, int var2, int var3) {
      int var7 = this.J();
      UiRenderer.F(var1, this.F, this.L, this.F + 98, this.L + var7, ClickGuiTheme::q, ClickGuiTheme.O());
      UiRenderer.Q();
      UiRenderer.D(var1, this.F, this.L, this.F + 98, this.L + 14, ClickGuiTheme::U);
      UiRenderer.s(var1, this.Y, this.F, this.L, -1);
      if (ClickGuiTheme.G()) {
         UiRenderer.x(var1, "[" + this.d.r().size() + "]", this.F, this.L, 98, -1);
      }

      if (!this.l) {
         int var8 = this.L + 14;

         for (Object var10 : this.d.r()) {
            this.G(var1, var10, var8, var2, var3);
            var8 += 14;
            SettingsList var11 = (SettingsList)this.t.get(var10);
            if (var11 != null) {
               int var12 = var11.I();
               var1.fill(this.F, var8, this.F + 98, var8 + var12, 1929379840);
               UiRenderer.D(var1, this.F, var8, this.F + 2, var8 + var12, ClickGuiTheme::c);
               var11.c(var1, this.F + 2, var8, 96, var2, var3);
               var8 += var12;
            }
         }
      }

      if (ClickGuiTheme.J()) {
         UiRenderer.y(var1, this.F - 1, this.L - 1, 100, var7 + 2, ClickGuiTheme::c);
      }
   }

   private void G(GuiGraphicsExtractor var1, Object var2, int var3, int var4, int var5) {
      UiRenderer.Q();
      boolean var9 = this.d.V(var2);
      boolean var10 = var9 && ClickGuiTheme.h();
      if (var10) {
         if (ClickGuiTheme.l()) {
            UiRenderer.Z(var1, this.F, var3, this.F + 98, var3 + 14, ClickGuiTheme::b);
         } else {
            UiRenderer.D(var1, this.F, var3, this.F + 98, var3 + 14, ClickGuiTheme::b);
         }
      } else if (var4 >= this.F && var4 < this.F + 98 && var5 >= var3 && var5 < var3 + 14) {
         var1.fill(this.F, var3, this.F + 98, var3 + 14, 184549375);
      }

      if (var9 && !var10) {
         UiRenderer.E(var1, this.d.M(var2), this.F + 2, var3, ClickGuiTheme::c);
      } else {
         UiRenderer.s(var1, this.d.M(var2), this.F + 2, var3, var10 ? -1 : -7500403);
      }

      byte var11 = 98;
      if (ClickGuiTheme.p()) {
         UiRenderer.Y(var1, this.F + 98, var3, this.t.containsKey(var2), var10 ? -1 : -4473925);
         var11 -= 8;
      }

      String var12 = this.d.D(var2);
      if (var12 != null && ClickGuiTheme.o()) {
         UiRenderer.y(var1, var12, this.F, var3, var11, var10 ? -2960686 : -5855578);
      }
   }

   public void C(double var1, double var3, int var5, boolean var6) {
      if (var3 < this.L + 14) {
         if (var5 == 1) {
            this.l = !this.l;
            ClickGuiTheme.N();
         }
      } else {
         int var10 = this.L + 14;

         for (Object var12 : this.d.r()) {
            if (var3 >= var10 && var3 < var10 + 14) {
               this.w(var12, var5);
               return;
            }

            var10 += 14;
            SettingsList var13 = (SettingsList)this.t.get(var12);
            if (var13 != null) {
               if (var3 < var10 + var13.I()) {
                  if (var13.S(var1, var3, var5, var6)) {
                     ClickGuiTheme.N();
                  }

                  return;
               }

               var10 += var13.I();
            }
         }
      }
   }

   private void w(Object var1, int var2) {
      if (var2 == 0) {
         this.d.Y(var1);
      } else {
         if (var2 != 1) {
            return;
         }

         SettingsList var6 = (SettingsList)this.t.remove(var1);
         if (var6 != null) {
            var6.v();
         } else {
            this.t.put(var1, new SettingsList(this.d.i(var1)));
         }
      }

      ClickGuiTheme.N();
   }

   public boolean w(double var1, double var3, double var5) {
      if (!this.l && this.i(var1, var3)) {
         for (SettingsList var11 : this.t.values()) {
            if (var11.F(var1, var3, var5)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }
}
