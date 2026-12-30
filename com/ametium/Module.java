package com.ametium;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public abstract class Module {
   protected static final Minecraft K = Minecraft.getInstance();
   final String Q;
   final Category h;
   final List v = new ArrayList();
   final KeybindSetting W;
   boolean D;
   boolean o = true;
   private static final Object[] jb;
   private static final String[] kb;

   protected Module(String var1, Category var2) {
      this(var1, var2, -1);
   }

   protected Module(String var1, Category var2, int var3) {
      this.Q = var1;
      this.h = var2;
      this.W = new KeybindSetting(var3);
   }

   protected Setting e(Setting var1) {
      this.v.add(var1);
      return var1;
   }

   protected final void x() {
      this.o = false;
   }

   public boolean w() {
      return this.o;
   }

   protected static BooleanSupplier c(EnumSetting var0, Enum var1) {
      return Module::PxAUyAep;
   }

   protected void u() {
   }

   protected void o() {
   }

   public void e() {
   }

   public void h() {
   }

   public void y(LevelRenderContext var1) {
   }

   public void C(GuiGraphicsExtractor var1, float var2) {
   }

   public void V() {
      this.E(!this.D);
   }

   public void E(boolean var1) {
      if (this.D != var1) {
         this.D = var1;
         if (var1) {
            this.u();
         } else {
            this.o();
         }
      }
   }

   public boolean u() {
      return this.D;
   }

   public String u() {
      return this.Q;
   }

   public Category P() {
      return this.h;
   }

   public List d() {
      ArrayList var1 = new ArrayList(this.v);
      var1.add(this.W);
      return var1;
   }

   public KeybindSetting I() {
      return this.W;
   }

   private static boolean PxAUyAep(EnumSetting var0, Enum var1) {
      return var0.U() == var1;
   }

   static {
      E();
      W(null);
   }

   public static void W(String[] var0) {
      R = var0;
   }

   private static void E() {
      jb[0] = "UX[Gs\u0017SC_\u001c\u007fT[\u0006";
      jb[1] = "+4\\\u0013&B ;M\\[Z3<D\u0015";
      jb[2] = "2?pz\u0012\f4$t!\u001eO<'";
      jb[3] = "*x)Zwy!w8\u0015\u0014t4z7~!v%i+R6{";
      jb[4] = "M^\u001dI\u001a\u00118~\u0016F\u000b^Ef\u0005A\u0002\u0017-";
      jb[5] = void.class;
      kb[5] = "java/lang/Void";
      jb[6] = "\u001c\u000by_\u0016\u0017\u0017\u0004h\u0010w\u0019\u001c\u000flJ";
      jb[7] = "fa\t%;Z3#\u0015O*&s0\u0011\u007f2]i#\tO";
      jb[8] = "L\u0006,n'\u0018GGe4B,v\u0005bi|K\u0018B&0$sMAr*;\u000fGAbjB";
      jb[9] = "]gsIQRV&:\u00134Sgd$\u001f\u000fC\u0015o~\u001fP9]9-JNKVc-\u00154";
   }
}
