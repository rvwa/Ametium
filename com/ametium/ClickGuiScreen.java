package com.ametium;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class ClickGuiScreen extends Screen {
   private final List D = new ArrayList();
   private final TextField z = new TextField(24, ClickGuiScreen::cIWTETvp);
   private int S;
   private GuiPanel U;
   private double j;
   private double E;

   public ClickGuiScreen() {
      super(Component.literal("Ametium"));
   }

   protected void init() {
      if (this.D.isEmpty()) {
         this.A();
      }
   }

   public void A() {
      this.D.clear();
      UiRenderer.Q();
      byte var4 = 6;

      for (Category var8 : Category.values()) {
         this.D.add(new GuiPanel(var8.title, new CategoryModuleProvider(this, var8), var4, 4));
         var4 += 99;
      }
   }

   private float K() {
      UiRenderer.Q();
      int var4 = Category.values().length;
      float var5 = 12 + var4 * 98 + (var4 - 1) * 1;
      float var6 = Math.min(2.0F, this.minecraft.getWindow().getWidth() / var5);
      if (this.S == 0 || this.T().noneMatch(SettingsList::o)) {
         this.S = ((ClickGuiModule)ModuleManager.O(ClickGuiModule.class)).H.c();
      }

      float var7 = this.S * 1.1F / 100.0F;
      int var8 = Math.max(7, Math.round(var6 * var7 * 14.0F));
      float var9 = var8 / 14.0F;
      AmetiumFonts.l(this.S >= 100 && var9 >= 1.0F ? (float)Math.floor(var9) / var9 : 1.0F);
      return var9 / this.minecraft.getWindow().getGuiScale();
   }

   private int w() {
      return (int)(this.width / this.K());
   }

   private int i() {
      return (int)(this.height / this.K());
   }

   private Stream T() {
      return this.D.stream().flatMap(ClickGuiScreen::fpRpVrun);
   }

   public void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      if (this.minecraft.level == null) {
         super.extractBackground(var1, var2, var3, var4);
      }
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      float var8 = this.K();
      int var9 = (int)(var2 / var8);
      int var10 = (int)(var3 / var8);
      UiRenderer.Q();
      var1.pose().pushMatrix();
      var1.pose().scale(var8, var8);

      for (GuiPanel var12 : this.D) {
         var12.a(var1, var9, var10);
      }

      if (this.z.q()) {
         this.D(var1);
      }

      var1.pose().popMatrix();
      this.y(var8);
   }

   private void y(float var1) {
      int[] var4 = UiRenderer.Q();
      if (!((ClickGuiModule)ModuleManager.O(ClickGuiModule.class)).n.v()) {
         BlurRenderer.z();
      } else {
         float var5 = var1 * this.minecraft.getWindow().getGuiScale();
         int var6 = Math.min(this.D.size(), 16);
         float[] var7 = new float[var6 * 4];

         for (int var8 = 0; var8 < var6; var8++) {
            GuiPanel var9 = (GuiPanel)this.D.get(var8);
            var7[var8 * 4] = var9.F * var5;
            var7[var8 * 4 + 1] = var9.L * var5;
            var7[var8 * 4 + 2] = 98.0F * var5;
            var7[var8 * 4 + 3] = var9.J() * var5;
         }

         BlurRenderer.s(var7, var5, ((ClickGuiModule)ModuleManager.O(ClickGuiModule.class)).T.c());
      }
   }

   private void D(GuiGraphicsExtractor var1) {
      int var4 = AmetiumFonts.H(this.z.C());
      int var5 = (this.i() - 14) / 2;
      this.z.z(var1, (this.w() - var4) / 2, var5, 14, -1);
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      double var6 = var1.x() / this.K();
      double var8 = var1.y() / this.K();
      int var10 = var1.button();
      UiRenderer.Q();
      this.T().forEach(ClickGuiScreen::BOFGEyfX);

      for (int var11 = this.D.size() - 1; var11 >= 0; var11--) {
         GuiPanel var12 = (GuiPanel)this.D.get(var11);
         if (var12.i(var6, var8)) {
            if (var10 == 0 && var12.v(var6, var8)) {
               this.U = var12;
               this.j = var6 - var12.F;
               this.E = var8 - var12.L;
               this.D.remove(var12);
               this.D.add(var12);
            } else {
               var12.C(var6, var8, var10, var1.hasShiftDown());
            }

            return true;
         }
      }

      return true;
   }

   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      UiRenderer.Q();
      double var9 = var1.x() / this.K();
      double var11 = var1.y() / this.K();
      if (this.U != null) {
         this.U.F = (int)(var9 - this.j);
         this.U.L = (int)(var11 - this.E);
      } else {
         this.T().forEach(ClickGuiScreen::RuwVFNkc);
      }

      return true;
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      this.U = null;
      this.T().forEach(SettingsList::V);
      return true;
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      UiRenderer.Q();
      double var12 = var1 / this.K();
      double var14 = var3 / this.K();

      for (int var16 = this.D.size() - 1; var16 >= 0; var16--) {
         if (((GuiPanel)this.D.get(var16)).w(var12, var14, var7)) {
            return true;
         }
      }

      int var17 = (int)Math.round(var7 * 12.0);
      this.D.forEach(ClickGuiScreen::hLqaDoCu);
      return true;
   }

   public boolean keyPressed(KeyEvent var1) {
      UiRenderer.Q();
      int var5 = var1.key();
      if (this.z.q()) {
         if (this.z.y(var5, var1.modifiers())) {
            if (var5 == 256) {
               this.z.s("");
            }

            this.z.q();
         }

         return true;
      } else {
         SettingsList var6 = this.T().filter(SettingsList::o).findFirst().orElse(null);
         if (var6 != null) {
            return var6.G(var5, var1.modifiers());
         } else if (var5 == 70 && var1.hasControlDown()) {
            this.z.s("");
            return true;
         } else if (var5 != 256 && var5 != (Integer)((ClickGuiModule)ModuleManager.O(ClickGuiModule.class)).I().U()) {
            return false;
         } else {
            this.onClose();
            return true;
         }
      }
   }

   public boolean charTyped(CharacterEvent var1) {
      char[] var5 = var1.codepointAsString().toCharArray();
      int var6 = var5.length;
      UiRenderer.Q();

      for (int var7 = 0; var7 < var6; var7++) {
         char var8 = var5[var7];
         if (this.z.q()) {
            this.z.Q(var8);
         } else {
            this.T().forEach(ClickGuiScreen::OkNlDdQs);
         }
      }

      return true;
   }

   public void removed() {
      AmetiumFonts.l(1.0F);
      BlurRenderer.z();
      super.removed();
   }

   public void onClose() {
      this.T().forEach(SettingsList::v);
      ConfigManager.V();
      super.onClose();
   }

   public boolean isPauseScreen() {
      return false;
   }

   private static void OkNlDdQs(char var0, SettingsList var1) {
      var1.f(var0);
   }

   private static void hLqaDoCu(int var0, GuiPanel var1) {
      var1.L += var0;
   }

   private static void RuwVFNkc(double var0, double var2, SettingsList var4) {
      var4.Q(var0, var2);
   }

   private static void BOFGEyfX(double var0, double var2, SettingsList var4) {
      var4.Z(var0, var2);
   }

   private static Stream fpRpVrun(GuiPanel var0) {
      return var0.K().stream();
   }

   private static boolean cIWTETvp(int var0) {
      return var0 >= 32 && var0 != 127;
   }
}
