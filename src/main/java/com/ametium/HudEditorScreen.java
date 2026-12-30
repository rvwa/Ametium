package com.ametium;

import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class HudEditorScreen extends Screen {
   private final Screen v;
   private GuiPanel c;
   private boolean N;
   private HudElement p;
   private double d;
   private double j;

   public HudEditorScreen(Screen var1) {
      UiRenderer.Q();
      super(Component.literal("Ametium HUD"));
      this.v = var1;
   }

   private static List w() {
      return HudManager.x();
   }

   protected void init() {
      if (this.c == null) {
         int var3 = Math.max(0, (this.height - 14 * (w().size() + 1)) / 2);
         this.c = new GuiPanel("HUD", new HudElementProvider(), (this.width - 98) / 2, var3);
      }
   }

   public void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      if (this.minecraft.level == null) {
         super.extractBackground(var1, var2, var3, var4);
      }
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      UiRenderer.Q();

      for (HudElement var9 : w()) {
         if (var9.r()) {
            var9.n(var1, true);
         }
      }

      this.c.a(var1, var2, var3);
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      UiRenderer.Q();
      double var6 = var1.x();
      double var8 = var1.y();
      int var10 = var1.button();
      this.c.K().forEach(HudEditorScreen::OiPIpDpY);
      if (!this.c.i(var6, var8)) {
         for (HudElement var12 : w().reversed()) {
            if (var12.r() && var12.N(var6, var8)) {
               if (var10 == 0) {
                  this.p = var12;
                  this.d = var6 - var12.v();
                  this.j = var8 - var12.d();
               } else if (var10 == 1) {
                  var12.z(false);
                  ClickGuiTheme.N();
               }

               return true;
            }
         }

         return false;
      } else {
         if (var10 == 0 && this.c.v(var6, var8)) {
            this.N = true;
            this.d = var6 - this.c.F;
            this.j = var8 - this.c.L;
         } else {
            this.c.C(var6, var8, var10, var1.hasShiftDown());
         }

         return true;
      }
   }

   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      int[] var8 = UiRenderer.Q();
      if (this.N) {
         this.c.F = (int)(var1.x() - this.d);
         this.c.L = (int)(var1.y() - this.j);
      } else if (this.p != null) {
         this.p.p((int)(var1.x() - this.d), (int)(var1.y() - this.j));
      } else {
         this.c.K().forEach(HudEditorScreen::WVJKUyNj);
      }

      return true;
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      this.N = false;
      this.p = null;
      this.c.K().forEach(SettingsList::V);
      return true;
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      return this.c.w(var1, var3, var7);
   }

   public boolean keyPressed(KeyEvent var1) {
      UiRenderer.Q();

      for (SettingsList var6 : this.c.K()) {
         if (var6.o()) {
            return var6.G(var1.key(), var1.modifiers());
         }
      }

      if (var1.key() == 256) {
         this.onClose();
         return true;
      } else {
         return false;
      }
   }

   public boolean charTyped(CharacterEvent var1) {
      UiRenderer.Q();

      for (char var8 : var1.codepointAsString().toCharArray()) {
         this.c.K().forEach(HudEditorScreen::QDhuAQTX);
      }

      return true;
   }

   public void onClose() {
      this.c.K().forEach(SettingsList::v);
      ConfigManager.V();
      this.minecraft.gui.setScreen(this.v);
   }

   public boolean isPauseScreen() {
      return false;
   }

   private static void QDhuAQTX(char var0, SettingsList var1) {
      var1.f(var0);
   }

   private static void WVJKUyNj(MouseButtonEvent var0, SettingsList var1) {
      var1.Q(var0.x(), var0.y());
   }

   private static void OiPIpDpY(double var0, double var2, SettingsList var4) {
      var4.Z(var0, var2);
   }
}
