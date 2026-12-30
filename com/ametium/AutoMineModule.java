package com.ametium;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.Direction.Plane;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class AutoMineModule extends Module {
   final EnumSetting q = (EnumSetting)this.e(new EnumSetting("Page", AutoMinePage.General).c());
   final BooleanSetting Z = (BooleanSetting)this.e(new BooleanSetting("Strict Face", false));
   final BooleanSetting f = (BooleanSetting)this.e(new BooleanSetting("Visible Only", false));
   final BooleanSetting T = (BooleanSetting)this.e(new BooleanSetting("Auto Rotate", false));
   final BooleanSetting B = (BooleanSetting)this.e(new BooleanSetting("Ignore Naked", false));
   final BooleanSetting J = (BooleanSetting)this.e(new BooleanSetting("Ignore Friends", true));
   final BooleanSetting a = (BooleanSetting)this.e(new BooleanSetting("Burrow", true));
   final BooleanSetting Q = (BooleanSetting)this.e(new BooleanSetting("Floor", false));
   final BooleanSetting R = (BooleanSetting)this.e(new BooleanSetting("Terrain", false));
   final BooleanSetting P = (BooleanSetting)this.e(new BooleanSetting("Head", false));
   final BooleanSetting E = (BooleanSetting)this.e(new BooleanSetting("Crawl Head", false));
   final BooleanSetting g = (BooleanSetting)this.e(new BooleanSetting("Surround", true));
   final BooleanSetting X = (BooleanSetting)this.e(new BooleanSetting("Corners", true));
   final BooleanSetting L = (BooleanSetting)this.e(new BooleanSetting("Protect Self", true));
   final BooleanSetting c = (BooleanSetting)this.e(new BooleanSetting("Self", true));
   final BooleanSetting k = (BooleanSetting)this.e(new BooleanSetting("Self Face", false));
   final BooleanSetting H = (BooleanSetting)this.e(new BooleanSetting("Only Crawl", false));
   final BooleanSetting i = (BooleanSetting)this.e(new BooleanSetting("Try Crawl", false));
   final BooleanSetting l = (BooleanSetting)this.e(new BooleanSetting("Hold Self", false));
   final BooleanSetting A = (BooleanSetting)this.e(new BooleanSetting("Down", true));
   final BooleanSetting W = (BooleanSetting)this.e(new BooleanSetting("Down First", false));
   final List v = new ArrayList();
   final Set t = new HashSet();
   final Runnable p = this::Z;
   final MineTimer o = new MineTimer();
   Player I;
   BlockPos n;
   int M;
   SpeedMineModule y;
   static final List N = List.of(new Vec3i(1, 0, 0), new Vec3i(0, 0, 1), new Vec3i(0, 1, 0), new Vec3i(0, 0, -1), new Vec3i(-1, 0, 0));

   public AutoMineModule() {
      super("AutoMine", Category.COMBAT);
      this.Z.m(c(this.q, AutoMinePage.General));
      this.f.m(c(this.q, AutoMinePage.General));
      this.T.m(c(this.q, AutoMinePage.General));
      this.B.m(c(this.q, AutoMinePage.General));
      this.J.m(c(this.q, AutoMinePage.General));
      this.a.m(c(this.q, AutoMinePage.Targets));
      this.Q.m(c(this.q, AutoMinePage.Targets));
      this.R.m(c(this.q, AutoMinePage.Targets));
      this.P.m(c(this.q, AutoMinePage.Targets));
      this.E.m(this::pJQCiztb);
      this.g.m(c(this.q, AutoMinePage.Targets));
      this.X.m(this::wOGQCrXz);
      this.L.m(this::adaGlcwQ);
      this.c.m(c(this.q, AutoMinePage.Targets));
      this.k.m(this::OWRLZmoc);
      this.H.m(this::yVvqcgOK);
      this.i.m(this::qczxOBNi);
      this.l.m(this::djRXcKHp);
      this.A.m(this::ehSkFPaY);
      this.W.m(this::NzTqObTY);
   }

   SpeedMineModule K() {
      if (this.y == null) {
         this.y = (SpeedMineModule)ModuleManager.O(SpeedMineModule.class);
      }

      return this.y;
   }

   BlockPos f() {
      return this.K().e();
   }

   BlockPos F() {
      return this.K().o();
   }

   @Override
   protected void u() {
      this.v.clear();
      this.I = null;
      this.n = null;
      this.K().v(this.p);
   }

   @Override
   protected void o() {
      this.K().o(this.p);
      this.v.clear();
      this.I = null;
   }

   void Z() {
      if (!this.v.isEmpty()) {
         this.v.removeIf(this::RRnwYKNo);
      } else {
         this.I = this.R();
         BlockRegion var4 = new BlockRegion();
         if (this.a.v()) {
            this.C(var4);
         }

         if (this.Q.v()) {
            this.v(var4);
         }

         if (this.g.v()) {
            this.p(var4);
         }

         if (this.c.v()) {
            this.U(var4);
         }

         if (this.P.v()) {
            this.a(var4);
         }

         if (this.R.v()) {
            this.F(var4);
         }

         if (!this.K().d() || var4.Y >= 1500) {
            if (var4.T == null) {
               if (var4.x == null) {
                  return;
               }

               if (var4.x.equals(this.F())) {
                  return;
               }

               var4.Z();
            }

            boolean var5 = this.K().k.v();
            if (!var5 || !this.G() || var4.Y >= 1500) {
               BlockPos var6 = var4.T;
               BlockPos var7 = var4.x;
               if (!var6.equals(this.f())) {
                  Direction var8 = this.v(var6);
                  if (var8 != null) {
                     float var9 = 0.0F;
                     if (var5 && var7 != null && !var7.equals(var6) && !this.G()) {
                        this.K(var7, var8, false, 0.0F);
                        var9++;
                     }

                     this.K(var6, var8, true, var9);
                  }
               }
            }
         }
      }
   }

   Direction v(BlockPos var1) {
      if (!this.Z.v()) {
         return Direction.UP;
      } else {
         List var5 = SpeedMineModule.F(var1);
         return var5.isEmpty() ? null : (Direction)var5.getFirst();
      }
   }

   void K(BlockPos var1, Direction var2, boolean var3, float var4) {
      if (var4 == 0.0F) {
         this.s(var1, var2, var3);
      } else {
         this.v.add(new MineTask(var1, var2, var3, System.currentTimeMillis() + (long)(50.0F * var4)));
      }
   }

   void s(BlockPos var1, Direction var2, boolean var3) {
      if (this.T.v()) {
         Vec3 var7 = this.f.v() ? SpeedMineModule.z(var1) : null;
         SpeedMineModule.e(var7 != null ? var7 : Vec3.atCenterOf(var1));
      }

      this.K().w(var1, var2, var3);
   }

   Player R() {
      double var4 = (Double)this.K().e.U() + 2.0;
      Player var6 = null;
      SpeedMineModule.y();
      float var7 = Float.MAX_VALUE;

      for (Player var9 : this.Q().level.players()) {
         if (var9.isAlive()
            && var9 != this.Q().player
            && !(this.Q().player.distanceTo(var9) > var4)
            && (!this.B.v() || j(var9))
            && (!this.J.v() || !FriendManager.B(var9))) {
            float var10 = SpeedMineModule.I(var9.getEyePosition())[0];
            float var11 = Mth.degreesDifferenceAbs(this.Q().player.getYRot(), var10);
            if (var11 < var7) {
               var7 = var11;
               var6 = var9;
            }
         }
      }

      return var6;
   }

   BlockPos n() {
      return this.K().c();
   }

   boolean G() {
      SpeedMineModule.y();
      BlockPos var4 = this.n();
      return var4 != null && !this.Q().level.isEmptyBlock(var4) ? true : this.F() != null;
   }

   boolean g(BlockPos var1) {
      if (var1.equals(this.n())) {
         return false;
      } else if (!this.K().U(var1) || !this.K().l(var1)) {
         return false;
      } else if (this.Z.v() && SpeedMineModule.F(var1).isEmpty()) {
         return false;
      } else {
         return this.f.v() && SpeedMineModule.z(var1) == null ? false : SpeedMineModule.g(var1);
      }
   }

   boolean t(BlockPos var1) {
      return var1 != null && (var1.equals(this.f()) || var1.equals(this.K().Z()));
   }

   boolean e(Entity var1) {
      return this.Q().level.noBlockCollision(var1, var1.getBoundingBox().expandTowards(0.0, -0.1, 0.0));
   }

   Block n(BlockPos var1) {
      return this.Q().level.getBlockState(var1).getBlock();
   }

   boolean j(Block var1) {
      return var1.getExplosionResistance() >= 600.0F;
   }

   void C(BlockRegion var1) {
      if (this.I != null) {
         boolean var5 = this.K().k.v();
         Player var6 = this.I;
         float var7 = (float)Math.round(var6.getY()) + 0.5F;
         AABB var8 = var6.getBoundingBox().inflate(-0.0625, 0.0, -0.0625).setMinY(var7).setMaxY(var7);
         List var9 = BlockPos.betweenClosedStream(var8)
            .<BlockPos>map(BlockPos::immutable)
            .filter(this::g)
            .filter(AutoMineModule::erHGzvOA)
            .sorted(Comparator.comparingDouble(AutoMineModule::CboBVMNu))
            .toList();
         if (!var9.isEmpty()) {
            int var10 = var5 && var9.size() == 1 ? 500 : 700;
            var1.u(var10, AutoMineModule::UWuGvkIz);
         }
      }
   }

   void v(BlockRegion var1) {
      if (this.I != null) {
         AABB var5 = this.I.getBoundingBox().inflate(-0.0625, 0.0, -0.0625).setMaxY(this.I.getY());
         if (BlockPos.betweenClosedStream(var5).count() == 1L) {
            BlockPos var6 = N(this.I);
            if (!SpeedMineModule.p(var6) && !SpeedMineModule.g(var6) && SpeedMineModule.g(var6.below())) {
               var1.u((int)6714367947734778256L, AutoMineModule::hzQcHKgB);
            }
         }
      }
   }

   void p(BlockRegion var1) {
      SpeedMineModule.y();
      this.t();
      boolean var5 = this.Q.v() && var1.Y == 400 && var1.x != null;
      if (this.I != null && !this.e(this.I)) {
         if (!this.n(this.I) || var5) {
            BlockPos var6 = BlockPos.containing(this.I.position());
            ArrayList var7 = new ArrayList(R(this.I));
            Block var8 = this.n(var6);
            boolean var9 = this.j(var8) && var8 != Blocks.AIR;
            if (this.K().Q(500L)) {
               if (var6.equals(this.F())) {
                  var9 = false;
               }
            } else {
               var9 = false;
            }

            BlockPos[] var10 = this.p(this.I, var7, var9, var5);
            if (var10[0] != null) {
               var1.u(600, AutoMineModule::LgojdkrF);
            }
         }
      }
   }

   BlockPos[] p(Player var1, List var2, boolean var3, boolean var4) {
      String var7 = SpeedMineModule.y();
      boolean var8 = var4 && var2.stream().allMatch(AutoMineModule::RfFivzBY);
      BlockPos var9 = N(this.Q().player);
      int var10 = J(this.Q().player).size();
      Set var11 = R(this.Q().player);
      double var12 = this.K().e.l();
      var2.sort(Comparator.comparingDouble(AutoMineModule::zmNDknht));
      BlockPos var14 = null;
      BlockPos var15 = null;
      boolean var16 = false;
      boolean var17 = this.K().l4.v();

      for (BlockPos var19 : var2) {
         BlockPos var20 = var19;
         if (this.t(var19) || !var9.below().equals(var19) || var10 != 1) {
            if (var8) {
               var20 = var19.below();
            }

            boolean var21 = SpeedMineModule.p(var20) && var20.equals(this.f());
            if (var3) {
               var21 = false;
            }

            if (this.K().z(1000L) && var17 && !this.K().G()) {
               var21 = false;
            }

            if ((this.i(var20) || var4 || var17) && (this.z(var20) || var21)) {
               if (this.t(var20)) {
                  var14 = var20;
                  var16 = true;
               } else if (var16) {
                  var15 = var20;
               } else {
                  var15 = var14;
                  var14 = var20;
               }
            }
         }
      }

      if (var14 != null && this.X.v() && this.K().k.v()) {
         BlockPos var22 = this.w(var1, var14);
         if (var22 != null) {
            var15 = var22;
         }
      }

      return new BlockPos[]{var14, var15};
   }

   boolean z(BlockPos var1) {
      return this.p(var1) ? false : this.n(var1) != Blocks.COBWEB && this.g(var1);
   }

   boolean p(BlockPos var1) {
      if (this.L.v() && this.t.contains(var1)) {
         return true;
      } else {
         AABB var5 = this.Q().player.getBoundingBox().setMaxY(this.Q().player.getY()).deflate(0.0, -1.0, 0.0);
         List var6 = BlockPos.betweenClosedStream(var5).<BlockPos>map(BlockPos::immutable).filter(AutoMineModule::NsPpEMbn).toList();
         return var6.size() <= 2 && var6.contains(var1);
      }
   }

   void t() {
      this.t.clear();
      String var3 = SpeedMineModule.y();
      boolean var4 = q(this.Q().player);

      for (BlockPos var6 : R(this.Q().player)) {
         if (!var4) {
            this.t.add(var6.above());
         }

         this.t.add(var6);
      }

      int var8 = (int)Math.ceil(this.Q().player.getBoundingBox().getYsize());

      for (BlockPos var7 : J(this.Q().player)) {
         this.t.add(var7.above(var8));
      }
   }

   boolean n(Player var1) {
      AABB var2 = var1.getBoundingBox().setMaxY(var1.getY());
      return BlockPos.betweenClosedStream(var2).allMatch(AutoMineModule::YZwptZEy);
   }

   boolean i(BlockPos var1) {
      SpeedMineModule.y();

      for (Vec3i var6 : N) {
         if (this.S(var1.offset(var6).below())) {
            return true;
         }
      }

      return false;
   }

   boolean S(BlockPos var1) {
      if (!DamageCalculator.i(var1)) {
         return false;
      } else {
         BlockPos var5 = var1.above();
         if (!this.Q().level.getBlockState(var5).isAir()) {
            return false;
         } else {
            AABB var6 = new AABB(var5).expandTowards(0.0, 1.0, 0.0);

            for (Entity var8 : this.Q().level.getEntities((Entity)null, var6)) {
               if (var8.isAlive() && !(var8 instanceof EndCrystal)) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   BlockPos w(Player var1, BlockPos var2) {
      BlockPos var6 = BlockPos.containing(var1.position());
      Direction var7 = null;
      SpeedMineModule.y();

      for (Direction var9 : Plane.HORIZONTAL) {
         if (var6.relative(var9).equals(var2)) {
            var7 = var9;
            break;
         }
      }

      if (var7 == null) {
         return null;
      } else {
         Direction[] var14 = switch (AutoMineSwitchMap.M[var7.ordinal()]) {
            case 1, 2 -> new Direction[]{Direction.EAST, Direction.WEST};
            case 3, 4 -> new Direction[]{Direction.NORTH, Direction.SOUTH};
            default -> new Direction[0];
         };

         for (Direction var12 : var14) {
            BlockPos var13 = var2.relative(var12);
            if (SpeedMineModule.p(var13) && DamageCalculator.i(var13.below())) {
               return null;
            }

            if (this.z(var13) && DamageCalculator.i(var13.below())) {
               return var13;
            }
         }

         return null;
      }
   }

   void U(BlockRegion var1) {
      SpeedMineModule.y();
      BlockPos var5 = this.D();
      if (this.I != null || var5 != null) {
         if (!this.Q().player.isFallFlying()) {
            if (this.l.v() && !this.o.W(150L) && this.n != null) {
               BlockPos var6 = this.n;
               var1.u(this.M, AutoMineModule::mgyblRkc);
            }

            boolean var10 = q(this.Q().player);
            if (!this.H.v() || var10 || var5 != null) {
               BlockPos var7 = this.H(this.Q().player.getBoundingBox());
               int var8 = !var10 && var5 == null ? 100 : 1500;
               if (this.i.v() && !var10 && var7 != null && var7.getY() == Math.round(this.Q().player.getY())) {
                  var8 = 1000;
               }

               if (var7 != null) {
                  var1.u(var8, AutoMineModule::InrRvCGb);
                  this.n = var7;
                  this.M = var8;
                  this.o.K();
               }
            }
         }
      }
   }

   BlockPos D() {
      if (this.k.v() && !q(this.Q().player)) {
         BlockPos var4 = BlockPos.containing(this.Q().player.getEyePosition());
         BlockState var5 = this.Q().level.getBlockState(var4);
         if (!var5.isAir() && this.j(var5.getBlock()) && this.g(var4)) {
            BlockPos var6 = this.Q().player.blockPosition();
            return !this.Q().level.getBlockState(var6).isAir() && !this.g(var6) ? null : var4;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   BlockPos H(AABB var1) {
      boolean var5 = q(this.Q().player);
      BlockPos var6 = N(this.Q().player);
      SpeedMineModule.y();
      BlockPos var7 = var6.below();
      BlockPos var8 = BlockPos.containing(this.Q().player.position().add(0.0, var1.getYsize() - 0.0625, 0.0)).above();
      BlockPos var9 = this.D();
      if (!this.i.v() || !this.g(var6) || var5 || !this.t(var6) && (!this.j(this.n(var8.below())) || !this.Q().player.onGround())) {
         if (this.g(var7) && (this.t(var7) || var5) && this.k()) {
            return var7;
         } else {
            if (this.r(var8.below()) && var5) {
               var8 = var8.below();
            }

            if (this.i.v() && var5) {
               return null;
            } else {
               if (var9 != null) {
                  var8 = var9;
               }

               return this.g(var8) ? var8 : null;
            }
         }
      } else {
         return var6;
      }
   }

   boolean r(BlockPos var1) {
      SpeedMineModule.y();
      BlockState var5 = this.Q().level.getBlockState(var1);
      return !(var5.getBlock() instanceof TrapDoorBlock)
         ? false
         : !(Boolean)var5.getValue(TrapDoorBlock.OPEN) && var5.getValue(TrapDoorBlock.HALF) != Half.BOTTOM;
   }

   boolean k() {
      if (!this.A.v()) {
         return false;
      } else if (this.W.v()) {
         return true;
      } else {
         BlockPos var4 = N(this.Q().player);
         if (this.Q().level.isEmptyBlock(var4.below(2))) {
            return false;
         } else {
            for (BlockPos var6 : R(this.Q().player)) {
               BlockState var7 = this.Q().level.getBlockState(var6.below());
               if (var7.isAir() || !this.j(var7.getBlock())) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   void a(BlockRegion var1) {
      if (this.I != null && !this.e(this.I)) {
         if (this.E.v() || !this.I.isVisuallyCrawling()) {
            Set var5 = J(this.I);
            AABB var6 = this.I.getBoundingBox();
            boolean var7 = BlockPos.betweenClosedStream(var6.deflate(0.05, 0.05, 0.05)).anyMatch(AutoMineModule::OJWLYcUW);
            if (!var7) {
               Optional var8 = BlockPos.betweenClosedStream(var6.setMaxY(var6.maxY + 0.5))
                  .<BlockPos>map(BlockPos::immutable)
                  .filter(this::M)
                  .max(Comparator.comparing(this::t));
               BlockPos var9 = (BlockPos)var8.orElse(null);
               BlockPos var10 = R(this.I)
                  .stream()
                  .<BlockPos>map(BlockPos::above)
                  .filter(this::M)
                  .max(Comparator.comparingInt(AutoMineModule::aPCIIvef))
                  .orElse(null);
               if (var9 == null && var10 != null) {
                  var9 = var10;
               }

               if (var9 != null) {
                  int var12 = this.t(var9) ? 650 : 599;
                  if (this.I.isVisuallyCrawling() && var5.size() == 1 && this.Q().level.getBlockState(this.Q().player.blockPosition()).isAir()) {
                     var1.u(650, AutoMineModule::pXliDiJu);
                  } else {
                     var1.u(var12, AutoMineModule::avrcBIFP);
                  }
               }
            }
         }
      }
   }

   boolean M(BlockPos var1) {
      SpeedMineModule.y();
      AABB var5 = new AABB(var1);

      for (Player var7 : this.Q().level.players()) {
         if (y(var7.getBoundingBox(), var5)) {
            return false;
         }
      }

      boolean var8 = this.n(var1) == Blocks.OBSIDIAN;
      boolean var9 = this.Q().level.isEmptyBlock(var1.above());
      return (!SpeedMineModule.g(var1) || !var8) && !this.t(var1) ? false : var9;
   }

   int L(BlockPos var1, BlockRegion var2) {
      if (this.t(var1)) {
         return 2;
      } else {
         return !var1.equals(var2.x) && !var1.equals(var2.T) ? 0 : 1;
      }
   }

   void F(BlockRegion var1) {
      if (this.I != null && !this.e(this.I)) {
         BlockPos var5 = BlockPos.containing(this.I.position());
         Block var6 = this.n(var5);
         boolean var7 = this.j(var6) && var6 != Blocks.AIR;
         boolean var8 = R(this.I).stream().anyMatch(AutoMineModule::imjZcnMQ);
         if (!var7 || var8) {
            if (var1.T != null && var1.T.getY() == var5.getY()) {
               BlockPos var9 = var8 ? var1.x : var1.T;
               BlockPos var10 = this.r(this.I, var5, var9);
               if (var10 != null) {
                  var1.u(var8 ? 700 : 600, AutoMineModule::XnBapYRG);
               }
            }
         }
      }
   }

   BlockPos r(Player var1, BlockPos var2, BlockPos var3) {
      SpeedMineModule.y();
      Set var7 = R(var1);
      List var8 = var3 == null ? List.of() : List.of(var3);
      List var9 = BlockPos.betweenClosedStream(var2.offset(-2, -1, -2), var2.offset(2, -1, 2))
         .<BlockPos>map(BlockPos::immutable)
         .filter(AutoMineModule::oRdjtpyl)
         .filter(this::ixHIpSQg)
         .filter(this::eQrWFjdJ)
         .map(this::ypgrlFwT)
         .toList();
      if (var9.stream().anyMatch(this::wHlWpiuY)) {
         return null;
      } else {
         MineCandidate var10 = var9.stream().max(Comparator.comparingDouble(MineCandidate::Q)).orElse(null);
         if (var10 != null && !SpeedMineModule.p(var10.I())) {
            if (!var10.q() && var10.w() <= 4.0) {
               return null;
            } else {
               return !DamageCalculator.i(var10.I()) && !this.s(var10.I()) ? var10.I() : null;
            }
         } else {
            return null;
         }
      }
   }

   boolean s(BlockPos var1) {
      return this.Q().level.getBlockState(var1).canBeReplaced();
   }

   boolean n(BlockPos var1) {
      if (!SpeedMineModule.p(var1.above())) {
         return false;
      } else {
         AABB var5 = new AABB(var1).expandTowards(0.0, 1.0, 0.0);

         for (Entity var7 : this.Q().level.getEntities((Entity)null, var5)) {
            if (!var7.isRemoved() && var7.isAlive() && !(var7 instanceof EndCrystal)) {
               return false;
            }
         }

         return true;
      }
   }

   static boolean j(Player var0) {
      SpeedMineModule.y();

      for (EquipmentSlot var7 : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
         if (!var0.getItemBySlot(var7).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   static Set J(Player var0) {
      HashSet var1 = new HashSet();
      AABB var2 = var0.getBoundingBox().inflate(-0.0625);
      double var3 = Math.round(var0.getY());
      var1.add(BlockPos.containing(var2.minX, var3, var2.minZ));
      var1.add(BlockPos.containing(var2.minX, var3, var2.maxZ));
      var1.add(BlockPos.containing(var2.maxX, var3, var2.minZ));
      var1.add(BlockPos.containing(var2.maxX, var3, var2.maxZ));
      return var1;
   }

   static Set R(Player var0) {
      Set var4 = J(var0);
      SpeedMineModule.y();
      HashSet var5 = new HashSet();

      for (BlockPos var7 : var4) {
         for (Direction var9 : Plane.HORIZONTAL) {
            BlockPos var10 = var7.relative(var9);
            if (!var4.contains(var10)) {
               var5.add(var10);
            }
         }
      }

      return var5;
   }

   static BlockPos N(Player var0) {
      return BlockPos.containing(var0.getX(), Math.round(var0.getY()), var0.getZ());
   }

   static boolean q(Player var0) {
      return var0.getBoundingBox().getYsize() <= 1.0;
   }

   static boolean y(AABB var0, AABB var1) {
      if (!var0.intersects(var1)) {
         return false;
      } else {
         AABB var5 = var0.intersect(var1);
         return Math.min(var5.getXsize(), Math.min(var5.getYsize(), var5.getZsize())) > 1.0E-7;
      }
   }

   final Minecraft Q() {
      return K;
   }

   private boolean wHlWpiuY(MineCandidate var1) {
      return this.s(var1.I()) && var1.w() >= 6.0;
   }

   private MineCandidate ypgrlFwT(Player var1, List var2, BlockPos var3) {
      Vec3 var4 = Vec3.atCenterOf(var3).add(0.0, 0.5, 0.0);
      double var5 = DamageCalculator.g(var4, var1, var1.getBoundingBox(), 6.0, true, var2, var3.below(), false);
      return new MineCandidate(var3, var5, var3.equals(this.F()));
   }

   private boolean eQrWFjdJ(BlockPos var1) {
      return this.n(var1.above()) || SpeedMineModule.p(var1);
   }

   private boolean ixHIpSQg(BlockPos var1) {
      return this.s(var1) || this.g(var1);
   }

   private static boolean oRdjtpyl(Set var0, BlockPos var1) {
      return !var0.contains(var1.above());
   }

   private boolean RRnwYKNo(MineTask var1) {
      if (System.currentTimeMillis() < var1.B()) {
         return false;
      } else {
         this.s(var1.J(), var1.X(), var1.g());
         return true;
      }
   }

   private boolean NzTqObTY() {
      return this.q.n(AutoMinePage.Targets) && this.c.v() && this.A.v();
   }

   private boolean ehSkFPaY() {
      return this.q.n(AutoMinePage.Targets) && this.c.v();
   }

   private boolean djRXcKHp() {
      return this.q.n(AutoMinePage.Targets) && this.c.v();
   }

   private boolean qczxOBNi() {
      return this.q.n(AutoMinePage.Targets) && this.c.v();
   }

   private boolean yVvqcgOK() {
      return this.q.n(AutoMinePage.Targets) && this.c.v();
   }

   private boolean OWRLZmoc() {
      return this.q.n(AutoMinePage.Targets) && this.c.v();
   }

   private boolean adaGlcwQ() {
      return this.q.n(AutoMinePage.Targets) && this.g.v();
   }

   private boolean wOGQCrXz() {
      return this.q.n(AutoMinePage.Targets) && this.g.v();
   }

   private boolean pJQCiztb() {
      return this.q.n(AutoMinePage.Targets) && this.P.v();
   }

   static boolean YZwptZEy(AutoMineModule var0, BlockPos var1) {
      return var0.Q().level.getBlockState(var1).is(Blocks.BEDROCK);
   }

   static void XnBapYRG(boolean var0, BlockPos var1, BlockRegion var2) {
      if (var0) {
         var2.T = var1;
      } else {
         var2.x = var1;
      }
   }

   static boolean imjZcnMQ(BlockPos var0) {
      return !DamageCalculator.i(var0);
   }

   static void InrRvCGb(BlockPos var0, BlockRegion var1) {
      var1.T = var0;
   }

   static void mgyblRkc(BlockPos var0, BlockRegion var1) {
      var1.T = var0;
   }

   static void hzQcHKgB(AutoMineModule var0, BlockPos var1, BlockRegion var2) {
      if (var0.K().k.v()) {
         var2.x = var1.below();
      } else {
         var2.T = var1.below();
      }
   }

   static void avrcBIFP(BlockPos var0, BlockRegion var1) {
      var1.T = var0;
   }

   static void pXliDiJu(BlockPos var0, BlockRegion var1) {
      var1.x = var0;
   }

   static int aPCIIvef(AutoMineModule var0, BlockRegion var1, BlockPos var2) {
      return var0.L(var2, var1);
   }

   static boolean OJWLYcUW(AutoMineModule var0, BlockPos var1) {
      Block var2 = var0.n(var1);
      return var0.j(var2) && var2 != Blocks.AIR;
   }

   static double zmNDknht(AutoMineModule var0, Set var1, double var2, BlockPos var4) {
      if (var0.Q().player.getBoundingBox().intersects(new AABB(var4))) {
         return 9999.0;
      } else if (var1.contains(var4)) {
         return 999.0;
      } else {
         boolean var8 = false;

         for (Vec3i var10 : N) {
            if (var10.getY() == 0 && var0.S(var4.offset(var10).below())) {
               var8 = true;
               break;
            }
         }

         double var11 = var4.distToCenterSqr(var0.Q().player.position());
         if (!var8) {
            var11 += var2 * var2;
         }

         return -var11;
      }
   }

   static boolean RfFivzBY(AutoMineModule var0, BlockPos var1) {
      return var0.n(var1) == Blocks.BEDROCK;
   }

   static void UWuGvkIz(boolean var0, List var1, BlockRegion var2) {
      if (!var0) {
         var2.T = (BlockPos)var1.getFirst();
      } else if (var1.size() == 1) {
         var2.x = (BlockPos)var1.getFirst();
      } else {
         var2.T = (BlockPos)var1.getFirst();
         var2.x = (BlockPos)var1.get(1);
      }
   }

   static double CboBVMNu(AutoMineModule var0, Player var1, BlockPos var2) {
      return var0.t(var2) ? -1.0 : var1.distanceToSqr(Vec3.atCenterOf(var2));
   }

   static boolean erHGzvOA(AutoMineModule var0, BlockPos var1) {
      SpeedMineModule.y();
      Block var5 = var0.n(var1);
      return var0.j(var5) && var5 != Blocks.COBWEB && var5 != Blocks.ANVIL;
   }

   static boolean NsPpEMbn(AutoMineModule var0, BlockPos var1) {
      return var0.j(var0.n(var1));
   }

   static void LgojdkrF(BlockPos[] var0, BlockRegion var1) {
      if (var1.x == null) {
         var1.x = var0[1];
      }

      var1.T = var0[0];
   }
}
