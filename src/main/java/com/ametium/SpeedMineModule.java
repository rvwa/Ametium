package com.ametium;

import com.ametium.mixin.MultiPlayerGameModeAccessor;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.Shapes;

public class SpeedMineModule extends Module {
   final EnumSetting lm = (EnumSetting)this.e(new EnumSetting("Page", SpeedMinePage.General).c());
   public final NumberSetting v = (NumberSetting)this.e(NumberSetting.l("Break At", 1.0, 0.6, 1.0));
   public final NumberSetting e = (NumberSetting)this.e(NumberSetting.l("Range", 5.2, 1.0, 6.0));
   final BooleanSetting L = (BooleanSetting)this.e(new BooleanSetting("TPS Sync", true));
   public final BooleanSetting O = (BooleanSetting)this.e(new BooleanSetting("No Delay", true));
   public final BooleanSetting k = (BooleanSetting)this.e(new BooleanSetting("Double Mine", false));
   final BooleanSetting J = (BooleanSetting)this.e(new BooleanSetting("Extend", false));
   final BooleanSetting w = (BooleanSetting)this.e(new BooleanSetting("Rotate", false));
   final NumberSetting x = (NumberSetting)this.e(NumberSetting.l("Rotate At", 0.9, 0.0, 1.0));
   public final BooleanSetting l4 = (BooleanSetting)this.e(new BooleanSetting("Rebreak", true));
   final NumberSetting la = (NumberSetting)this.e(NumberSetting.l("Rebreak Delay", 0.0, 0.0, 2.0));
   final BooleanSetting p = (BooleanSetting)this.e(new BooleanSetting("Tool Only", false));
   final EnumSetting T = (EnumSetting)this.e(new EnumSetting("Swap", SpeedMineSwap.Silent));
   final BooleanSetting l3 = (BooleanSetting)this.e(new BooleanSetting("Swap Back", false));
   final BooleanSetting E = (BooleanSetting)this.e(new BooleanSetting("Render", true));
   final EnumSetting t = (EnumSetting)this.e(new EnumSetting("Animation", SpeedMineAnimation.Grow));
   final EnumSetting P = (EnumSetting)this.e(new EnumSetting("Color", SpeedMineColor.Progress));
   final ColorSetting V = (ColorSetting)this.e(new ColorSetting("Light", 280861183));
   final ColorSetting B = (ColorSetting)this.e(new ColorSetting("Line", -1044538881));
   final Map i = new HashMap();
   final List j = new ArrayList();
   final List l5 = new CopyOnWriteArrayList();
   final Map u = new HashMap();
   final SpeedMineTimer H = new SpeedMineTimer();
   final SpeedMineTimer Y = new SpeedMineTimer();
   final SpeedMineTimer g = new SpeedMineTimer();
   final SpeedMineTimer A = new SpeedMineTimer();
   final SpeedMineTimer f = new SpeedMineTimer();
   final SpeedMineTimer I = new SpeedMineTimer();
   final SpeedMineTimer l = new SpeedMineTimer();
   final SpeedMineTimer h = new SpeedMineTimer();
   static volatile boolean Z;
   boolean C;
   boolean W;
   boolean D;
   float lI;
   float G;
   int r = -1;
   int s = -1;
   BlockPos F;
   BlockPos lO;
   BlockPos lx;
   float U;
   Block b;
   boolean o;
   BlockPos S;
   BlockPos R;
   ClientLevel z;
   final SpeedMineTimer Q = new SpeedMineTimer();
   BlockPos d;
   boolean c;
   int lw = -1;
   int lH = -1;
   final SpeedMineTimer X = new SpeedMineTimer();
   static final ArrayDeque y = new ArrayDeque(20);
   static long lB;
   static float M = 20.0F;
   static final Direction[] m = new Direction[]{Direction.DOWN, Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST, Direction.UP};
   static final double[][] a = new double[][]{
      {0.05, 0.05, 0.05},
      {0.05, 0.05, 0.95},
      {0.05, 0.95, 0.05},
      {0.05, 0.95, 0.95},
      {0.95, 0.05, 0.05},
      {0.95, 0.05, 0.95},
      {0.95, 0.95, 0.05},
      {0.95, 0.95, 0.95}
   };
   private static String N;

   public SpeedMineModule() {
      super("SpeedMine", Category.PLAYER);
      this.v.m(c(this.lm, SpeedMinePage.General));
      this.e.m(c(this.lm, SpeedMinePage.General));
      this.L.m(c(this.lm, SpeedMinePage.General));
      this.O.m(c(this.lm, SpeedMinePage.General));
      this.k.m(c(this.lm, SpeedMinePage.General));
      this.J.m(this::TyDWejef);
      this.w.m(c(this.lm, SpeedMinePage.General));
      this.x.m(this::IuwXuMhh);
      this.l4.m(c(this.lm, SpeedMinePage.General));
      this.la.m(this::NnICrjFX);
      this.p.m(this::HVkBZAYS);
      this.T.m(c(this.lm, SpeedMinePage.Swap));
      this.l3.m(this::VItLZzZb);
      this.E.m(c(this.lm, SpeedMinePage.Render));
      this.t.m(c(this.lm, SpeedMinePage.Render));
      this.P.m(c(this.lm, SpeedMinePage.Render));
      this.V.m(this::IZmoRKKW);
      this.B.m(this::ybpstuPR);
   }

   public BlockPos e() {
      return this.F;
   }

   public BlockPos o() {
      return this.lx;
   }

   public BlockPos Q() {
      return this.u() ? this.F : null;
   }

   public float Q() {
      return Mth.clamp(this.lI, 0.0F, 1.0F);
   }

   public double U() {
      if (this.F != null && this.n().player != null) {
         BlockState var4 = this.n().level.getBlockState(this.F);
         ItemStack var5 = this.n().player.getInventory().getItem(this.g());
         return y(var5, var4, this.n().player.onGround()) * b();
      } else {
         return 0.0;
      }
   }

   public boolean z(long var1) {
      return this.A.q(var1);
   }

   public static boolean b() {
      return Z;
   }

   public BlockPos r() {
      if (this.R != null && this.h.q(150L)) {
         this.R = null;
      }

      return this.R;
   }

   public boolean W() {
      return this.l4.v();
   }

   public boolean G() {
      return false;
   }

   public float Y() {
      return this.v.q();
   }

   public static void M() {
      String var2 = y();
      long var3 = System.currentTimeMillis();
      if (lB != 0L) {
         if (y.size() > (int)5242350031100444692L) {
            y.poll();
         }

         float var5 = 20.0F * (1000.0F / (float)(var3 - lB));
         y.add(Math.max(0.0F, Math.min(20.0F, var5)));
         float var6 = 0.0F;

         for (float var8 : y) {
            var6 += Math.max(0.0F, Math.min(20.0F, var8));
         }

         if (!y.isEmpty()) {
            var6 /= y.size();
         }

         M = var6 > 19.95F ? 20.0F : var6;
      }

      lB = var3;
   }

   public static float D() {
      return M;
   }

   static float b() {
      return M / 20.0F;
   }

   public void v(Runnable var1) {
      if (!this.l5.contains(var1)) {
         this.l5.add(var1);
      }
   }

   public void o(Runnable var1) {
      this.l5.remove(var1);
   }

   public BlockPos Z() {
      return this.l4.v() ? this.F : null;
   }

   public boolean d() {
      if (this.c) {
         this.c = this.F != null && !p(this.F);
      }

      return this.c;
   }

   public BlockPos c() {
      return this.Q.q(200L) ? null : this.d;
   }

   public boolean Q(long var1) {
      return this.Q.q(var1);
   }

   public void w(BlockPos var1, Direction var2, boolean var3) {
      this.W = var3;
      this.n().gameMode.startDestroyBlock(var1, var2);
      this.W = false;
   }

   @Override
   protected void u() {
      this.i();
      this.lO = null;
      this.lx = null;
      Z = false;
      this.C = false;
      this.lw = -1;
      this.lH = -1;
      this.j.clear();
      this.i.clear();
      this.c = false;
   }

   @Override
   protected void o() {
      y();
      this.i();
      this.j.clear();
      if ((Z || this.lw != -1) && this.n().player != null) {
         t(this.n().player.getInventory().getSelectedSlot());
      }

      Z = false;
      this.lw = -1;
      this.lH = -1;
   }

   @Override
   public void e() {
      String var3 = y();
      if (this.n().player != null && this.n().level != null && this.n().gameMode != null) {
         if (this.n().level != this.z) {
            this.z = this.n().level;
            this.F = null;
            this.lO = null;
            this.lx = null;
            this.j.clear();
            Z = false;
            this.C = false;
            this.i.clear();
            y.clear();
            lB = 0L;
            M = 20.0F;
         }

         if (this.lw != -1 && this.X.q(100L)) {
            t(this.lH);
            this.lw = -1;
            this.lH = -1;
         }

         this.f();
         this.T();
         float var4 = this.L.v() ? b() : 1.0F;
         long var5 = System.currentTimeMillis();
         this.u.values().removeIf(SpeedMineModule::VjLiFezR);

         for (MineProgressRenderer var8 : this.i.values()) {
            var8.G();
         }

         this.V(var4);
         this.c(var4);

         for (Runnable var10 : this.l5) {
            var10.run();
         }

         if (this.F != null && !this.U(this.F)) {
            this.W();
         }

         this.p();
      }
   }

   public boolean W(BlockPos var1, Direction var2) {
      if (!this.l(var1)) {
         this.lO = null;
         this.i();
         return !g(var1);
      } else if (K.player.isSpectator() || K.player.isCreative()) {
         return false;
      } else if (!this.H.q(100L) && !this.W) {
         if (var1.equals(this.F)) {
            this.H.d();
         }

         return true;
      } else {
         if (this.k.v() && this.J.v() && K.options.keyShift.isDown()) {
            if (!this.c(var1)) {
               return true;
            }

            if (this.lx == null) {
               float[] var6 = I(Vec3.atCenterOf(var1));
               Vec3 var7 = Vec3.directionFromRotation(var6[1], var6[0]);
               BlockPos var8 = BlockPos.containing(Vec3.atCenterOf(var1).add(var7));
               if (this.l(var8)) {
                  var1 = var8;
               }
            }
         }

         if (!g(var1) && !this.W) {
            return true;
         } else if (this.k.v() && var1.equals(this.lx)) {
            return true;
         } else if (this.r()) {
            if (!g(this.F)) {
               this.i();
            }

            return true;
         } else if (!this.U(var1)) {
            return true;
         } else {
            this.H.d();
            boolean var12 = false;
            if (this.F != null && !this.F.equals(var1)) {
               this.i.remove(this.F);
               this.i();
               var12 = true;
            }

            if (!var12 && var1.equals(this.F)) {
               if (this.Y.q(100L)) {
                  this.i.remove(this.F);
                  this.lO = null;
                  this.i();
               }

               return true;
            } else {
               if (!this.W) {
                  this.c = true;
               }

               this.F = this.lO = var1;
               Direction var13 = H(this.F);
               K.player.swing(InteractionHand.MAIN_HAND);
               BestTool var14 = this.d(this.F);
               int var9 = var14.R8();
               int var10 = K.player.getInventory().getSelectedSlot();
               float var11 = J(this.F);
               if (this.T.n(SpeedMineSwap.Normal)) {
                  var9 = n(this.F);
                  if (var9 != var10 && this.l3.v()) {
                     this.s = var10;
                  }
               }

               if (var14.uU() && var10 != var14.R8()) {
                  O(var9);
               }

               if (this.k.v() && !var14.uq()) {
                  G(Action.START_DESTROY_BLOCK, this.F, var13);
                  G(Action.STOP_DESTROY_BLOCK, this.F, var13);
                  this.g.d();
                  if (this.lx == null) {
                     this.lx = this.F;
                     this.U = 0.0F;
                  }
               } else {
                  G(Action.START_DESTROY_BLOCK, this.F, var13);
                  if (var14.uU() && !var14.uq()) {
                     G(Action.STOP_DESTROY_BLOCK, this.F, var13);
                     this.g.d();
                  }
               }

               if (var14.uU() && var9 != -1) {
                  if (this.T.n(SpeedMineSwap.Silent) && var10 != var9) {
                     O(var10);
                  }

                  w(this.F);
                  this.l(this.F);
                  this.H.q();
                  this.lx = null;
                  if (this.l4.v() && var11 == 0.0F) {
                     this.D = true;
                  }

                  if (!this.l4.v()) {
                     this.F = null;
                  }
               }

               this.Y.d();
               return true;
            }
         }
      }
   }

   BestTool d(BlockPos var1) {
      int var5 = n(var1);
      int var6 = this.n().player.getInventory().getSelectedSlot();
      if (var5 < 0) {
         return new BestTool(false, -1, false);
      } else {
         ItemStack var7 = this.n().player.getInventory().getItem(var5);
         double var8 = y(var7, this.n().level.getBlockState(var1), this.n().player.onGround());
         boolean var10 = var5 == var6;
         if (this.T.n(SpeedMineSwap.Off) && !var10) {
            return new BestTool(false, -1, false);
         } else {
            return var8 < this.v.q() ? new BestTool(false, -1, false) : new BestTool(true, var5, var8 >= 1.0);
         }
      }
   }

   boolean c(BlockPos var1) {
      if (!this.f.q(200L)) {
         return false;
      } else {
         return this.lx == null ? true : !this.lx.equals(var1) && this.l(this.lx) && !Z;
      }
   }

   boolean r() {
      return !this.O.v() && !this.g.q(250L);
   }

   public boolean U(BlockPos var1) {
      return this.n().player.getEyePosition().distanceTo(Vec3.atCenterOf(var1)) <= (Double)this.e.U();
   }

   public boolean l(BlockPos var1) {
      return g(var1);
   }

   void W() {
      this.lO = null;
      this.i();
   }

   void V(float var1) {
      if (this.lx != null) {
         BlockState var5 = this.n().level.getBlockState(this.lx);
         int var6 = n(this.lx);
         ItemStack var7 = var6 < 0 ? ItemStack.EMPTY : this.n().player.getInventory().getItem(var6);
         this.U = this.U + (float)(y(var7, var5, this.n().player.onGround()) * var1);
         if (!this.lx.equals(this.F)) {
            this.w(this.lx, Mth.clamp(this.U, 0.0F, 1.0F), false);
         }

         if (this.n().level.isEmptyBlock(this.lx)) {
            this.lx = null;
            this.f.d();
         }
      }
   }

   void c(float var1) {
      if (!this.C) {
         if (this.F != null) {
            float var5 = this.v.q();
            if (!g(this.F)) {
               if (this.l4.v() && p(this.F)) {
                  ;
               }
            } else {
               BlockState var6 = this.n().level.getBlockState(this.F);
               int var7 = this.g();
               ItemStack var8 = this.n().player.getInventory().getItem(var7);
               ItemStack var9 = new ItemStack(var8.getItem());
               boolean var10 = this.n().player.onGround();
               this.G = this.G + (float)(y(var9, var6, var10) * var1);
               this.lI = this.lI + (float)(y(var8, var6, var10) * var1);
               this.w(this.F, this.lI / var5, false);
            }
         }
      }
   }

   int g() {
      return this.r < 0 ? this.n().player.getInventory().getSelectedSlot() : this.r;
   }

   void p() {
      String var3 = y();
      if (this.D && g(this.F) && J(this.F) > 0.0F) {
         this.D = false;
         this.lI = 0.0F;
      }

      if (g(this.F)) {
         this.r = n(this.F);
      } else if (!this.l4.v()) {
         this.i();
      }

      int var4 = this.r;
      if (!Z) {
         boolean var5 = !(this.n().player.getHealth() + this.n().player.getAbsorptionAmount() <= 4.0F)
            || !this.n().player.getMainHandItem().is(Items.TOTEM_OF_UNDYING);
         if (this.lx != null && !this.lx.equals(this.F) && this.U >= 1.0F && var5) {
            this.Q();
         } else {
            boolean var6 = this.b instanceof ShulkerBoxBlock;
            boolean var7 = g(this.F);
            if (this.F == null) {
               var7 = false;
            }

            if (!g(this.F) && this.j(this.F)) {
               var7 = false;
            }

            if (this.s != -1 && !var7 && this.T.n(SpeedMineSwap.Normal) && this.l3.v()) {
               O(this.s);
               this.s = -1;
            } else if (!this.z()) {
               if (!this.n().player.isSpectator() && !this.n().player.isCreative() && var7) {
                  boolean var8 = true;
                  if (this.x.q() != 1.0F) {
                     if (this.Q() / this.v.q() < this.x.q()) {
                        var8 = false;
                     } else if (this.T.n(SpeedMineSwap.Off) && this.p.v() && var4 != this.n().player.getInventory().getSelectedSlot()) {
                        var8 = false;
                     }
                  }

                  if (var8) {
                     this.p(this.F);
                  }

                  if (!(this.Q() < this.v.q())) {
                     if (!this.l4.v() || this.g.q((long)((Double)this.la.U() * 1000.0))) {
                        if (this.p()) {
                           int var9 = this.n().player.getInventory().getSelectedSlot();
                           BlockState var10 = this.n().level.getBlockState(this.F);
                           Direction var11 = H(this.F);
                           boolean var12 = false;
                           if (!this.T.n(SpeedMineSwap.Off) && var4 != -1 && var9 != var4) {
                              if (this.T.n(SpeedMineSwap.Normal)) {
                                 this.s = var9;
                                 O(var4);
                              } else {
                                 t(var4);
                              }

                              var12 = true;
                           }

                           if (var12 || var9 == var4 || !this.l4.v() || !this.p.v()) {
                              this.g.d();
                              g();
                              if (g(this.F)) {
                                 this.l(this.F);
                              }

                              if (g(this.F) && this.J.v() && this.n().player.isShiftKeyDown()) {
                                 w(this.F);
                              }

                              if (!this.l4.v()) {
                                 J();
                              }

                              BlockPos var13 = this.F;
                              this.O(this.F);
                              if (this.D) {
                                 G(Action.START_DESTROY_BLOCK, this.F, var11);
                              }

                              if (!var10.isAir() && this.I.l(200L)) {
                                 s(this.F);
                              }

                              G(Action.STOP_DESTROY_BLOCK, this.F, var11);
                              this.R = this.F;
                              this.h.d();
                              if (this.T.n(SpeedMineSwap.Silent) && var4 != -1 && var9 != var4) {
                                 this.lw = var4;
                                 this.lH = var9;
                                 this.X.d();
                              }

                              if (!this.l4.v()) {
                                 this.i();
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   void Q() {
      Z = true;
      y();
      BlockPos var4 = this.lx;
      int var5 = this.n().player.getInventory().getSelectedSlot();
      int var6 = n(var4);
      if (var6 >= 0) {
         t(var6);
      }

      g();
      this.p(var4);
      this.l(var4);
      s(var4);
      this.f.d();
      this.d = var4;
      this.Q.d();
      this.lx = null;
      this.q(2, SpeedMineModule::DWunAQFD);
   }

   boolean z() {
      if (this.l4.v() && !this.T.n(SpeedMineSwap.Off)) {
         this.m();
         if (!this.j()) {
            return false;
         } else {
            BlockPos var4 = this.F;
            this.i.remove(var4);
            this.i();
            this.C = true;
            this.q(1, SpeedMineModule::TZhItcEH);
            return true;
         }
      } else {
         return false;
      }
   }

   boolean p() {
      if (this.n().level.getBlockState(this.F).getBlock() != Blocks.OBSIDIAN && !p(this.F)) {
         return true;
      } else {
         AABB var4 = new AABB(this.F);

         for (Entity var6 : this.n().level.entitiesForRendering()) {
            if (var6 instanceof EndCrystal && var6.getBoundingBox().inflate(0.0, 0.25, 0.0).intersects(var4)) {
               return true;
            }
         }

         if (this.j(this.F)) {
            long var7 = (long)(1000.0F / Math.max(0.01F, b()));
            return this.A.q(var7);
         } else {
            return true;
         }
      }
   }

   boolean j(BlockPos var1) {
      if (var1 == null) {
         return true;
      } else {
         AABB var5 = new AABB(var1);

         for (Player var7 : this.n().level.players()) {
            if (var7 != this.n().player) {
               AABB var8 = var7.getBoundingBox().expandTowards(0.0, 1.0, 0.0).inflate(1.0, 0.0, 1.0);
               if (var8.intersects(var5) && this.F != null && this.F.getY() - var7.getBlockY() > 0) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   void p(BlockPos var1) {
      if (this.w.v() && g(var1)) {
         Vec3 var5 = z(var1);
         e(var5 != null ? var5 : Vec3.atCenterOf(var1));
      }
   }

   void l(BlockPos var1) {
      if (g(var1)) {
         this.A.d();
      }

      this.u.put(var1, System.currentTimeMillis());
      BlockState var5 = this.n().level.getBlockState(var1);
      if (!var5.isAir()) {
         this.b = var5.getBlock();
      }
   }

   void i() {
      if (this.F != null && this.n().player != null && this.n().level != null && this.n().getConnection() != null) {
         G(Action.ABORT_DESTROY_BLOCK, this.F, H(this.F));
         g();
      }

      this.F = null;
      this.G = this.lI = 0.0F;
      this.r = -1;
      this.Y.d();
      this.o = false;
      this.S = null;
   }

   void O(BlockPos var1) {
      if (!this.o) {
         this.o = true;
         this.S = var1;
         this.l.d();
      }
   }

   void m() {
      if (this.o && this.S != null) {
         if (!g(this.S) || p(this.S) || !this.S.equals(this.F)) {
            this.o = false;
            this.S = null;
         }
      }
   }

   boolean j() {
      if (this.o && this.S != null) {
         long var4 = (long)(Math.ceil(this.U() * 15.0 / 50.0) * 50.0);
         long var6 = Math.max(var4, 750L);
         var6 = (long)((float)var6 / Math.max(0.01F, b()));
         return this.l.q(var6 + (long)((Double)this.la.U() * 1000.0));
      } else {
         return false;
      }
   }

   void T() {
      if (this.F != null && this.l4.v() && this.M(this.F)) {
      }

      if (this.o && this.S != null) {
         if (p(this.S) || this.M(this.S)) {
            this.o = false;
            this.S = null;
         }
      }
   }

   boolean M(BlockPos var1) {
      return !this.n().level.getEntitiesOfClass(ItemEntity.class, new AABB(var1), SpeedMineModule::wKlWIBFu).isEmpty();
   }

   int U() {
      y();
      PlayerInfo var4 = this.n().getConnection().getPlayerInfo(this.n().player.getUUID());
      return var4 == null ? 0 : var4.getLatency();
   }

   void w(BlockPos var1, float var2, boolean var3) {
      y();
      MineProgressRenderer var7 = this.i.computeIfAbsent(var1, SpeedMineModule::TPpxfGEW);
      var7.R(var2);
      if (var3) {
         var7.R(var2);
      }
   }

   @Override
   public void y(LevelRenderContext var1) {
      if (this.E.v() && this.n().gameMode != null && this.n().gameMode.getPlayerMode() == GameType.SURVIVAL) {
         float var5 = this.n().getDeltaTracker().getGameTimeDeltaPartialTick(true);
         BlockPos var6 = null;

         for (MineProgressRenderer var8 : this.i.values()) {
            var8.l(var1, var5);
            if (var8.P <= 0.0F) {
               var6 = var8.i;
            }
         }

         if (var6 != null) {
            this.i.remove(var6);
         }
      }
   }

   int[] H(float var1) {
      y();
      int var5 = this.V.z();
      int var6 = this.B.z();
      if (this.P.n(SpeedMineColor.Custom)) {
         return new int[]{var5, var6};
      } else {
         float var7 = 0.8F;
         float var8 = 0.0F;
         if (var1 > 0.8F) {
            float var9 = (0.2F - (1.0F - var1)) / 0.2F;
            var7 = Math.max(0.8F - var9, 0.0F);
            var8 = var9 * 0.8F;
         }

         int var10 = (int)(var7 * 255.0F) << 16 | (int)(var8 * 255.0F) << 8;
         return new int[]{var5 & 0xFF000000 | var10, var6 & 0xFF000000 | var10};
      }
   }

   void q(int var1, Runnable var2) {
      this.j.add(new ScheduledTask(var1, var2));
   }

   void f() {
      if (!this.j.isEmpty()) {
         ArrayList var4 = new ArrayList();
         Iterator var5 = this.j.iterator();

         while (var5.hasNext()) {
            ScheduledTask var6 = (ScheduledTask)var5.next();
            if (--var6.P <= 0) {
               var4.add(var6.E);
               var5.remove();
            }
         }

         var4.forEach(Runnable::run);
      }
   }

   public static boolean g(BlockPos var0) {
      if (var0 == null) {
         return false;
      } else {
         BlockState var4 = s().level.getBlockState(var0);
         if (!s().player.isCreative() && var4.getDestroySpeed(s().level, var0) < 0.0F) {
            return false;
         } else {
            return !var4.isAir() && !var4.is(Blocks.WATER) && !var4.is(Blocks.LAVA) ? var4.getShape(s().level, var0) != Shapes.empty() : false;
         }
      }
   }

   public static boolean p(BlockPos var0) {
      return s().level.getBlockState(var0).isAir();
   }

   static float J(BlockPos var0) {
      return s().level.getBlockState(var0).getDestroySpeed(s().level, var0);
   }

   static double y(ItemStack var0, BlockState var1, boolean var2) {
      y();
      float var6 = var1.getDestroySpeed(null, null);
      if (var6 == -1.0F) {
         return 0.0;
      } else {
         double var7 = B(var0, var1, var2) / var6;
         return var1.requiresCorrectToolForDrops() && !var0.isCorrectToolForDrops(var1) ? var7 / 100.0 : var7 / 30.0;
      }
   }

   static double B(ItemStack var0, BlockState var1, boolean var2) {
      y();
      double var6 = var0.getDestroySpeed(var1);
      if (var6 > 1.0) {
         int var8 = w(Enchantments.EFFICIENCY, var0);
         if (var8 > 0 && !var0.isEmpty()) {
            var6 += var8 * var8 + 1;
         }
      }

      if (MobEffectUtil.hasDigSpeed(s().player)) {
         var6 *= 1.0F + (MobEffectUtil.getDigSpeedAmplification(s().player) + 1) * 0.2F;
      }

      MobEffectInstance var9 = s().player.getEffect(MobEffects.MINING_FATIGUE);
      if (var9 != null) {
         var6 *= switch (var9.getAmplifier()) {
            case 0 -> 0.3F;
            case 1 -> 0.09F;
            case 2 -> 0.0027F;
            default -> 8.1E-4F;
         };
      }

      if (s().player.isEyeInFluid(FluidTags.WATER) && w(Enchantments.AQUA_AFFINITY, s().player.getItemBySlot(EquipmentSlot.HEAD)) <= 0) {
         var6 /= 5.0;
      }

      if (!var2) {
         var6 /= 5.0;
      }

      return var6;
   }

   static int w(ResourceKey var0, ItemStack var1) {
      if (var1.isEmpty()) {
         return 0;
      } else {
         Reference var5 = s().level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(var0);
         return EnchantmentHelper.getItemEnchantmentLevel(var5, var1);
      }
   }

   static int n(BlockPos var0) {
      BlockState var4 = s().level.getBlockState(var0);
      y();
      int var5 = s().player.getInventory().getSelectedSlot();
      int var6 = -1;
      double var7 = -1.0;

      for (int var9 = 0; var9 < 9; var9++) {
         ItemStack var10 = s().player.getInventory().getItem(var9);
         if (!s().player.isCreative() || !var10.is(ItemTags.SWORDS)) {
            double var11 = var10.getDestroySpeed(var4);
            if (var11 > var7 || var11 == var7 && var9 == var5) {
               var7 = var11;
               var6 = var9;
            }
         }
      }

      return var6;
   }

   static void O(int var0) {
      if (var0 >= 0 && var0 < 9) {
         K.player.getInventory().setSelectedSlot(var0);
         ((MultiPlayerGameModeAccessor)K.gameMode).invokeEnsureHasSentCarriedItem();
      }
   }

   static void t(int var0) {
      s().getConnection().send(new ServerboundSetCarriedItemPacket(var0));
   }

   static void g() {
      s().getConnection().send(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
   }

   static void G(Action var0, BlockPos var1, Direction var2) {
      if (var0 == Action.ABORT_DESTROY_BLOCK) {
         K.getConnection().send(new ServerboundPlayerActionPacket(var0, var1, var2, 0));
      } else {
         ((MultiPlayerGameModeAccessor)K.gameMode).invokeStartPrediction(K.level, SpeedMineModule::qsiSUiRL);
      }
   }

   static void w(BlockPos var0) {
      K.gameMode.destroyBlock(var0);
   }

   static void J() {
      s().getConnection().send(new Pos(s().player.getX(), s().player.getY(), s().player.getZ(), s().player.onGround(), s().player.horizontalCollision));
   }

   static void s(BlockPos var0) {
      if (s().level.getFluidState(var0).isEmpty()) {
         BlockState var4 = s().level.getBlockState(var0);
         if (!var4.isAir()) {
            SoundType var5 = var4.getSoundType();
            s().level.playLocalSound(var0, var5.getBreakSound(), SoundSource.BLOCKS, (var5.getVolume() + 1.0F) / 2.0F, var5.getPitch() * 0.8F, false);
         }

         s().level.addDestroyBlockEffect(var0, var4);
      }
   }

   public static List F(BlockPos var0) {
      y();
      ArrayList var4 = new ArrayList<>(List.of(m));
      if (var0.getY() + 1 > s().level.getMaxY()) {
         var4.remove(Direction.UP);
      }

      Vec3 var5 = s().player.getEyePosition();
      Vec3 var6 = Vec3.atCenterOf(var0);
      double var7 = var5.x - var6.x;
      double var9 = var5.z - var6.z;
      if (var7 > 0.5) {
         var4.remove(Direction.WEST);
      } else if (var7 < -0.5) {
         var4.remove(Direction.EAST);
      } else {
         var4.remove(Direction.WEST);
         var4.remove(Direction.EAST);
      }

      if (var9 > 0.5) {
         var4.remove(Direction.NORTH);
      } else if (var9 < -0.5) {
         var4.remove(Direction.SOUTH);
      } else {
         var4.remove(Direction.NORTH);
         var4.remove(Direction.SOUTH);
      }

      if (var5.y < var0.getY()) {
         var4.remove(Direction.UP);
      }

      if (var5.y > var0.getY()) {
         var4.remove(Direction.DOWN);
      }

      return var4;
   }

   static Direction H(BlockPos var0) {
      y();
      List var4 = F(var0);
      return var4.isEmpty() ? Direction.UP : (Direction)var4.getFirst();
   }

   public static Vec3 z(BlockPos var0) {
      Vec3 var4 = s().player.getEyePosition();
      double[][] var5 = a;
      y();

      for (double[] var8 : var5) {
         Vec3 var9 = new Vec3(var0.getX() + var8[0], var0.getY() + var8[1], var0.getZ() + var8[2]);
         BlockHitResult var10 = s().level.clip(new ClipContext(var4, var9, net.minecraft.world.level.ClipContext.Block.COLLIDER, Fluid.NONE, s().player));
         if (var10.getType() == Type.MISS || var10.getBlockPos().equals(var0)) {
            return var9;
         }
      }

      return null;
   }

   public static float[] I(Vec3 var0) {
      Vec3 var1 = var0.subtract(s().player.getEyePosition());
      double var2 = Math.sqrt(var1.x * var1.x + var1.z * var1.z);
      float var4 = (float)(Math.toDegrees(Math.atan2(var1.z, var1.x)) - 90.0);
      float var5 = (float)(-Math.toDegrees(Math.atan2(var1.y, var2)));
      return new float[]{var4, var5};
   }

   public static void e(Vec3 var0) {
      float[] var1 = I(var0);
      s().getConnection().send(new Rot(var1[0], var1[1], s().player.onGround(), s().player.horizontalCollision));
   }

   final Minecraft n() {
      return K;
   }

   static final Minecraft s() {
      return K;
   }

   private static Packet qsiSUiRL(Action var0, BlockPos var1, Direction var2, int var3) {
      return new ServerboundPlayerActionPacket(var0, var1, var2, var3);
   }

   private boolean ybpstuPR() {
      return this.lm.n(SpeedMinePage.Render) && this.P.n(SpeedMineColor.Custom);
   }

   private boolean IZmoRKKW() {
      return this.lm.n(SpeedMinePage.Render) && this.P.n(SpeedMineColor.Custom);
   }

   private boolean VItLZzZb() {
      return this.lm.n(SpeedMinePage.Swap) && this.T.n(SpeedMineSwap.Normal);
   }

   private boolean HVkBZAYS() {
      return this.lm.n(SpeedMinePage.General) && this.l4.v();
   }

   private boolean NnICrjFX() {
      return this.lm.n(SpeedMinePage.General) && this.l4.v();
   }

   private boolean IuwXuMhh() {
      return this.lm.n(SpeedMinePage.General) && this.w.v();
   }

   private boolean TyDWejef() {
      return this.lm.n(SpeedMinePage.General) && this.k.v();
   }

   public static String y() {
      return N;
   }

   static void TZhItcEH(SpeedMineModule var0, BlockPos var1) {
      var0.C = false;
      var0.n().gameMode.startDestroyBlock(var1, Direction.UP);
   }

   static MineProgressRenderer TPpxfGEW(SpeedMineModule var0, float var1, BlockPos var2) {
      Objects.requireNonNull(var0);
      return new MineProgressRenderer(var0, var2, var1);
   }

   static void DWunAQFD(SpeedMineModule var0, int var1) {
      t(var1);
      var0.n().player.getInventory().setSelectedSlot(var1);
      Z = false;
   }

   static boolean wKlWIBFu(ItemEntity var0) {
      return var0.tickCount <= 1;
   }

   static boolean VjLiFezR(long var0, Long var2) {
      return var0 - var2 >= 200L;
   }
}
