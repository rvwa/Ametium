package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.item.ItemEntity;

public class ShadersModule extends Module {
   static ShadersModule R;
   final EnumSetting g = (EnumSetting)this.e(new EnumSetting("Page", ShadersPage.General).c());
   public final EnumSetting U = (EnumSetting)this.e(new EnumSetting("Mode", ShaderMode.Solid));
   public final BooleanSetting M = (BooleanSetting)this.e(new BooleanSetting("Light", true));
   public final BooleanSetting A = (BooleanSetting)this.e(new BooleanSetting("Lines", true));
   public final NumberSetting I = (NumberSetting)this.e(NumberSetting.X("LineWidth", 2, 1, 10));
   public final BooleanSetting q = (BooleanSetting)this.e(new BooleanSetting("Glow", false));
   public final NumberSetting H = (NumberSetting)this.e(NumberSetting.X("GlowSize", 6, 1, 20));
   public final ColorSetting s = (ColorSetting)this.e(new ColorSetting("FillColor", 1354603007));
   public final ColorSetting C = (ColorSetting)this.e(new ColorSetting("FillEndColor", 1347800572));
   public final ColorSetting u = (ColorSetting)this.e(new ColorSetting("LineColor", -4351489));
   public final ColorSetting v = (ColorSetting)this.e(new ColorSetting("LineEndColor", -11153924));
   public final NumberSetting x = (NumberSetting)this.e(NumberSetting.X("Saturation", 85, 0, 100));
   public final NumberSetting t = (NumberSetting)this.e(NumberSetting.X("Brightness", 100, 0, 100));
   public final NumberSetting E = (NumberSetting)this.e(NumberSetting.l("Speed", 4.0, 0.0, 20.0));
   public final NumberSetting B = (NumberSetting)this.e(NumberSetting.X("Size", 400, 50, 1500));
   final BooleanSetting a = (BooleanSetting)this.e(new BooleanSetting("Hands", true));
   final BooleanSetting h = (BooleanSetting)this.e(new BooleanSetting("Items", false));
   final BooleanSetting J = (BooleanSetting)this.e(new BooleanSetting("Self", false));
   final RegistryListSetting S = (RegistryListSetting)this.e(RegistryListSetting.D("Targets", new EntityType[]{EntityTypes.PLAYER, EntityTypes.END_CRYSTAL}));
   final NumberSetting G = (NumberSetting)this.e(NumberSetting.X("Range", 60, 1, 300));
   final NumberSetting i = (NumberSetting)this.e(NumberSetting.X("CrystalRange", 60, 1, 300));
   boolean D;

   public ShadersModule() {
      super("Shaders", Category.RENDER);
      R = this;
      this.U.m(c(this.g, ShadersPage.General));
      this.M.m(c(this.g, ShadersPage.General));
      this.A.m(c(this.g, ShadersPage.General));
      this.I.m(this::SimXwvQE);
      this.q.m(c(this.g, ShadersPage.General));
      this.H.m(this::vVZtKXHj);
      this.s.m(this::LvuwAoKr);
      this.C.m(this::CHjIdODM);
      this.u.m(this::UUcsPOZd);
      this.v.m(this::MRIIEmPt);
      this.x.m(this::vJMsolkH);
      this.t.m(this::DKgfZhjq);
      this.E.m(this::igVXhjpr);
      this.B.m(this::FfXGUUBu);
      this.a.m(c(this.g, ShadersPage.Targets));
      this.h.m(c(this.g, ShadersPage.Targets));
      this.J.m(c(this.g, ShadersPage.Targets));
      this.S.m(c(this.g, ShadersPage.Targets));
      this.G.m(c(this.g, ShadersPage.Targets));
      this.i.m(this::geziomTH);
   }

   public static ShadersModule a() {
      return R != null ? R : (ShadersModule)ModuleManager.O(ShadersModule.class);
   }

   public boolean A() {
      return this.U.n(ShaderMode.Gradient);
   }

   public boolean x() {
      return this.U.n(ShaderMode.Rainbow);
   }

   public boolean J() {
      return !this.U.n(ShaderMode.Solid);
   }

   public boolean y() {
      return this.A.v() || this.q.v();
   }

   public float s() {
      double var1 = (Double)this.E.U();
      if (var1 <= 0.0) {
         return 0.0F;
      } else {
         long var3 = Math.max(1L, (long)(10000.0 / var1));
         return (float)(System.currentTimeMillis() % var3) / (float)var3;
      }
   }

   public boolean j() {
      return this.u() && this.a.v() && (this.M.v() || this.y());
   }

   public void L() {
      this.D = true;
   }

   public boolean v() {
      boolean var1 = this.D;
      this.D = false;
      return var1;
   }

   public boolean I(Entity var1) {
      if (this.u() && this.F().player != null) {
         if (var1 instanceof LivingEntity var5 && var5.isDeadOrDying()) {
            return false;
         } else if (var1 == this.F().player) {
            return this.J.v();
         } else if (!(var1 instanceof ItemEntity)) {
            if (!this.S.A(var1.getType())) {
               return false;
            } else {
               double var7 = var1 instanceof EndCrystal ? (Double)this.i.U() : (Double)this.G.U();
               return this.F().player.distanceTo(var1) <= var7;
            }
         } else {
            return this.h.v() && this.F().player.distanceTo(var1) <= (Double)this.G.U();
         }
      } else {
         return false;
      }
   }

   final Minecraft F() {
      return K;
   }

   private boolean geziomTH() {
      return this.g.n(ShadersPage.Targets) && this.S.A(EntityTypes.END_CRYSTAL);
   }

   private boolean FfXGUUBu() {
      return this.g.n(ShadersPage.Colors) && this.J();
   }

   private boolean igVXhjpr() {
      return this.g.n(ShadersPage.Colors) && this.J();
   }

   private boolean DKgfZhjq() {
      return this.g.n(ShadersPage.Colors) && this.x();
   }

   private boolean vJMsolkH() {
      return this.g.n(ShadersPage.Colors) && this.x();
   }

   private boolean MRIIEmPt() {
      return this.g.n(ShadersPage.Colors) && this.y() && this.A();
   }

   private boolean UUcsPOZd() {
      return this.g.n(ShadersPage.Colors) && this.y();
   }

   private boolean CHjIdODM() {
      return this.g.n(ShadersPage.Colors) && this.M.v() && this.A();
   }

   private boolean LvuwAoKr() {
      return this.g.n(ShadersPage.Colors) && this.M.v();
   }

   private boolean vVZtKXHj() {
      return this.g.n(ShadersPage.General) && this.q.v();
   }

   private boolean SimXwvQE() {
      return this.g.n(ShadersPage.General) && this.A.v();
   }
}
