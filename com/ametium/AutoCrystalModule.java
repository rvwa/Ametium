package com.ametium;

import com.ametium.mixin.MultiPlayerGameModeAccessor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.Direction.AxisDirection;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.InterpolationHandler;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Vector2f;

public class AutoCrystalModule extends Module {
   static final ExecutorService E = Executors.newFixedThreadPool(4, AutoCrystalModule::xFzuaaHk);
   final EnumSetting Ja = (EnumSetting)this.e(new EnumSetting("Page", AutoCrystalPage.Targets).c());
   final NumberSetting b = (NumberSetting)this.e(NumberSetting.l("Range", 16.0, 1.0, 16.0));
   final NumberSetting Jm = (NumberSetting)this.e(NumberSetting.l("Max Distance", 12.0, 0.1, 12.0));
   final BooleanSetting JG = (BooleanSetting)this.e(new BooleanSetting("Bosses", false));
   final BooleanSetting W = (BooleanSetting)this.e(new BooleanSetting("Ignore Naked", false));
   final BooleanSetting Jq = (BooleanSetting)this.e(new BooleanSetting("Ignore Friends", true));
   final BooleanSetting P = (BooleanSetting)this.e(new BooleanSetting("Assume Armor", false));
   final BooleanSetting o = (BooleanSetting)this.e(new BooleanSetting("Arrow Check", false));
   final BooleanSetting R = (BooleanSetting)this.e(new BooleanSetting("Place", true));
   final NumberSetting m = (NumberSetting)this.e(NumberSetting.X("Place Delay", 0, 0, 1000));
   final NumberSetting Ju = (NumberSetting)this.e(NumberSetting.l("Place Range", 6.0, 0.0, 6.0));
   final NumberSetting JR = (NumberSetting)this.e(NumberSetting.l("Place Walls", 6.0, 0.0, 6.0));
   final EnumSetting JW = (EnumSetting)this.e(new EnumSetting("Sequential", SequentialMode.Multi));
   final BooleanSetting JQ = (BooleanSetting)this.e(new BooleanSetting("Base Place", true));
   final NumberSetting f = (NumberSetting)this.e(NumberSetting.X("Base Delay", 0, 0, 1000));
   final BooleanSetting I = (BooleanSetting)this.e(new BooleanSetting("Air Base", true));
   final BooleanSetting C;
   final BooleanSetting y;
   final BooleanSetting J8;
   final BooleanSetting J7;
   final NumberSetting T;
   final NumberSetting Jp;
   final NumberSetting l;
   final EnumSetting JB;
   final BooleanSetting Z;
   final NumberSetting Jt;
   final NumberSetting JE;
   final EnumSetting Jv;
   final NumberSetting A;
   final NumberSetting JP;
   final NumberSetting n;
   final NumberSetting p;
   final NumberSetting JS;
   final BooleanSetting i;
   final BooleanSetting JH;
   final NumberSetting B;
   final NumberSetting J9;
   final BooleanSetting c;
   final BooleanSetting X;
   final EnumSetting Q;
   final BooleanSetting z;
   final NumberSetting F;
   final NumberSetting M;
   final EnumSetting JC;
   final BooleanSetting JD;
   final NumberSetting s;
   final BooleanSetting e;
   final BooleanSetting JF;
   final NumberSetting h;
   final BooleanSetting Y;
   final BooleanSetting Jd;
   final BooleanSetting r;
   final BooleanSetting JZ;
   final EnumSetting Jk;
   final ColorSetting JY;
   final ColorSetting v;
   final BooleanSetting t;
   final NumberSetting Ji;
   final Map J1;
   final List Jb;
   final List JA;
   CompletableFuture Jh;
   volatile CrystalPlacement G;
   volatile Vec3 Jg;
   volatile long J3;
   volatile List JL;
   volatile LivingEntity JT;
   LivingEntity H;
   volatile Vec3 U;
   volatile BlockPos a;
   volatile BlockPos J;
   volatile BlockPos J5;
   volatile BlockPos S;
   volatile boolean D;
   volatile boolean g;
   volatile boolean N;
   volatile boolean JN;
   volatile float k;
   volatile int Jz;
   int Jo;
   int d;
   int Jj;
   final Object J_;
   final CrystalTimer Js;
   final CrystalTimer j;
   final CrystalTimer x;
   final CrystalTimer L;
   final CrystalTimer O;
   final CrystalTimer w;
   final CrystalTimer u;
   final CrystalTimer Je;
   BlockPos JI;
   float Jx;
   long V;
   volatile float q;
   private static final String cb = "1.12";

   public AutoCrystalModule() {
      super("AutoCrystal", Category.COMBAT);
      this.C = (BooleanSetting)this.e(new BooleanSetting(cb, false));
      this.y = (BooleanSetting)this.e(new BooleanSetting("Strict Face", false));
      this.J8 = (BooleanSetting)this.e(new BooleanSetting("Low Hitbox", false));
      this.J7 = (BooleanSetting)this.e(new BooleanSetting("Break", true));
      this.T = (NumberSetting)this.e(NumberSetting.X("Break Delay", 0, 0, 1000));
      this.Jp = (NumberSetting)this.e(NumberSetting.l("Break Range", 6.0, 0.0, 6.0));
      this.l = (NumberSetting)this.e(NumberSetting.l("Break Walls", 6.0, 0.0, 6.0));
      this.JB = (EnumSetting)this.e(new EnumSetting("Instant", InstantMode.Always));
      this.Z = (BooleanSetting)this.e(new BooleanSetting("Wait Ping", false));
      this.Jt = (NumberSetting)this.e(NumberSetting.X("Min Age", 0, 0, 40));
      this.JE = (NumberSetting)this.e(NumberSetting.X("Extra Hits", 1, 1, 5));
      this.Jv = (EnumSetting)this.e(new EnumSetting("Weakness", SwapMode.Off));
      this.A = (NumberSetting)this.e(NumberSetting.l("Min Place", 4.0, 0.1, 20.1));
      this.JP = (NumberSetting)this.e(NumberSetting.l("Max Self Place", 10.0, 0.0, 20.0));
      this.n = (NumberSetting)this.e(NumberSetting.l("Min Break", 3.5, 0.1, 20.0));
      this.p = (NumberSetting)this.e(NumberSetting.l("Max Self Break", 10.0, 0.0, 20.0));
      this.JS = (NumberSetting)this.e(NumberSetting.l("Ratio", 1.0, 0.5, 2.0));
      this.i = (BooleanSetting)this.e(new BooleanSetting("Anti Suicide", true));
      this.JH = (BooleanSetting)this.e(new BooleanSetting("Face Place", true));
      this.B = (NumberSetting)this.e(NumberSetting.l("Face Health", 12.0, 0.0, 36.0));
      this.J9 = (NumberSetting)this.e(NumberSetting.X("Face Armor", 30, 0, 100));
      this.c = (BooleanSetting)this.e(new BooleanSetting("Shield Break", true));
      this.X = (BooleanSetting)this.e(new BooleanSetting("Damage Sync", true));
      this.Q = (EnumSetting)this.e(new EnumSetting("Swap", SwapMode.Silent));
      this.z = (BooleanSetting)this.e(new BooleanSetting("Swap Back", true));
      this.F = (NumberSetting)this.e(NumberSetting.l("Swap Delay", 0.0, 0.0, 10.0));
      this.M = (NumberSetting)this.e(NumberSetting.l("Swap Cooldown", 0.0, 0.0, 10.0));
      this.JC = (EnumSetting)this.e(new EnumSetting("Rotate", AutoCrystalRotate.Both));
      this.JD = (BooleanSetting)this.e(new BooleanSetting("Predict", true));
      this.s = (NumberSetting)this.e(NumberSetting.X("Predict Ticks", 2, 1, 8));
      this.e = (BooleanSetting)this.e(new BooleanSetting("Multipoint", false));
      this.JF = (BooleanSetting)this.e(new BooleanSetting("Mine Sync", true));
      this.h = (NumberSetting)this.e(NumberSetting.X("Sync Ticks", 1, 1, 5));
      this.Y = (BooleanSetting)this.e(new BooleanSetting("Sync Any Damage", true));
      this.Jd = (BooleanSetting)this.e(new BooleanSetting("Pause Mining", false));
      this.r = (BooleanSetting)this.e(new BooleanSetting("Pause Eating", false));
      this.JZ = (BooleanSetting)this.e(new BooleanSetting("Render", true));
      this.Jk = (EnumSetting)this.e(new EnumSetting("Shape", EspShape.Both));
      this.JY = (ColorSetting)this.e(new ColorSetting("Light", 549296639));
      this.v = (ColorSetting)this.e(new ColorSetting("Line", -4351489));
      this.t = (BooleanSetting)this.e(new BooleanSetting("Damage Text", false));
      this.Ji = (NumberSetting)this.e(NumberSetting.l("Fade", 1.0, 0.1, 1.5));
      this.J1 = Collections.synchronizedMap(new HashMap());
      this.Jb = new ArrayList();
      this.JA = Collections.synchronizedList(new ArrayList());
      this.JL = List.of();
      this.S = BlockPos.ZERO;
      SpeedMineModule.y();
      this.Jz = -1;
      this.Jo = -1;
      this.Jj = -1;
      this.J_ = new Object();
      this.Js = new CrystalTimer();
      this.j = new CrystalTimer();
      this.x = new CrystalTimer();
      this.L = new CrystalTimer();
      this.O = new CrystalTimer();
      this.w = new CrystalTimer();
      this.u = new CrystalTimer();
      this.Je = new CrystalTimer();
      this.q = Float.NaN;
      this.g(AutoCrystalPage.Targets, new Setting[]{this.b, this.Jm, this.JG, this.W, this.Jq, this.P, this.o});
      this.g(AutoCrystalPage.Place, new Setting[]{this.R, this.m, this.Ju, this.JR, this.JW, this.JQ, this.C, this.y, this.J8});
      this.f.m(this::DUiHEKLS);
      this.I.m(this::yvrFsenA);
      this.g(AutoCrystalPage.Break, new Setting[]{this.J7, this.T, this.Jp, this.l, this.JB, this.JE, this.Jv});
      this.Z.m(this::PwMVAFAr);
      this.Jt.m(this::IplJKmiJ);
      this.g(AutoCrystalPage.Damage, new Setting[]{this.A, this.JP, this.n, this.p, this.JS, this.i, this.JH});

      for (Setting var5 : List.of(this.B, this.J9, this.c, this.X)) {
         var5.m(this::cwcUyFdt);
      }

      this.g(AutoCrystalPage.Swap, new Setting[]{this.Q, this.M});
      this.z.m(this::njRuskUQ);
      this.F.m(this::igpAAzQG);
      this.g(AutoCrystalPage.Misc, new Setting[]{this.JC, this.JD, this.e, this.JF, this.Jd, this.r});
      this.s.m(this::PhBxxAVr);
      this.h.m(this::qyCLmVyG);
      this.Y.m(this::bSncZxBh);
      this.g(AutoCrystalPage.Render, new Setting[]{this.JZ, this.Jk, this.JY, this.v, this.t, this.Ji});
   }

   void g(AutoCrystalPage var1, Setting[] var2) {
      SpeedMineModule.y();

      for (Setting var9 : var2) {
         var9.m(c(this.Ja, var1));
      }
   }

   boolean y() {
      return this.JC.n(AutoCrystalRotate.Place) || this.JC.n(AutoCrystalRotate.Both);
   }

   boolean P() {
      return this.JC.n(AutoCrystalRotate.Break) || this.JC.n(AutoCrystalRotate.Both);
   }

   @Override
   protected void u() {
      if (K.player != null) {
         this.U = K.player.getEyePosition();
      }

      this.Jz = -1;
      this.H = this.JT;
      this.JT = null;
      this.a = null;
      this.G = null;
      if (this.Jh != null) {
         this.Jh.complete(null);
      }

      this.x.E();
      this.w.a();
      this.Jo = -1;
   }

   @Override
   protected void o() {
      this.X();
   }

   @Override
   public void e() {
      if (K.player != null && K.level != null && K.gameMode != null) {
         this.n();
         this.c();
         this.U = K.player.getEyePosition();
         this.A();
         this.D = false;
         this.JN = this.S();
         if (this.N) {
            this.N = false;
         } else {
            LivingEntity var4 = this.r();
            if (var4 != null && this.D(var4)) {
               this.N = true;
            }
         }

         this.l();
         this.g = false;
         this.J = null;
         if (!this.X()) {
            this.U();
            if (this.Js.u(this.m.c())) {
               synchronized (this.J_) {
                  this.d();
               }
            }

            if (this.Jg != null && System.currentTimeMillis() - this.J3 > 400L) {
               this.G = null;
               this.Jg = null;
            }
         }
      }
   }

   void l() {
      if (K.player != null && K.level != null && K.gameMode != null) {
         if (this.u.G(25L)) {
            this.y();
         }

         this.k();
      }
   }

   void k() {
      String var3 = SpeedMineModule.y();
      if (this.I()) {
         this.Je.E();
      } else if (this.Je.u(50L)) {
         if (this.Jh != null && this.Jh.isDone()) {
            try {
               CrystalPlacement var4 = (CrystalPlacement)this.Jh.get();
               if (var4 == null) {
                  this.G = null;
                  this.k = 0.0F;
               } else {
                  this.G = var4;
                  this.k = (float)var4.Z();
                  this.JT = var4.T();
               }
            } catch (ExecutionException | InterruptedException var10) {
            }
         }

         if (this.Jh == null || this.Jh.isDone() || this.Jh.isCancelled()) {
            if (this.r(this.JT)) {
               this.JT = null;
            }

            ArrayList var11;
            synchronized (this.Jb) {
               var11 = new ArrayList(this.Jb);
            }

            this.Jh = CompletableFuture.supplyAsync(this::ocgkHEnA, E)
               .completeOnTimeout(null, 750L, TimeUnit.MILLISECONDS)
               .exceptionally(AutoCrystalModule::RUSLrtbI);
         }

         synchronized (this.JA) {
            this.JA.removeIf(AutoCrystalModule::ZIaqIbYP);
         }
      }
   }

   boolean I() {
      return c(K.player.getMainHandItem()) || c(K.player.getOffhandItem());
   }

   static boolean c(ItemStack var0) {
      SpeedMineModule.y();
      return var0.getItem() instanceof BlockItem var4 && var4.getBlock() instanceof ShulkerBoxBlock;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void c() {
      SpeedMineModule.y();
      List var4 = this.Jb;
      synchronized (this.Jb){} // $VF: monitorenter 

      try {
         this.Jb.clear();

         for (Entity var6 : this.x().level.entitiesForRendering()) {
            if (var6 instanceof LivingEntity var7 && !this.r(var7)) {
               if (var6 instanceof Player var8) {
                  this.Jb.add(var8);
               }

               if (this.JG.v() && (var7 instanceof WitherBoss || var7 instanceof EnderDragon || var7 instanceof Warden)) {
                  this.Jb.add(var7);
               }
            }
         }

         // $VF: monitorexit
      } finally {
         // $VF: monitorexit
      }
   }

   LivingEntity r() {
      LivingEntity var4 = this.JT == null && !this.r(this.H) ? this.H : this.JT;
      if (var4 != null) {
         return var4;
      } else {
         double var5 = Double.MAX_VALUE;
         synchronized (this.Jb) {
            for (LivingEntity var9 : this.Jb) {
               double var10 = K.player.distanceTo(var9);
               if (!this.r(var9) && var10 <= var5) {
                  var5 = var10;
                  var4 = var9;
               }
            }
         }

         if (var4 != null) {
            this.JT = var4;
         }

         return var4;
      }
   }

   boolean D(LivingEntity var1) {
      SpeedMineModule.y();

      for (Entity var6 : this.x().level.entitiesForRendering()) {
         if (var6 instanceof ItemEntity var7 && var6.isAlive()) {
            ItemStack var8 = var7.getItem();
            if (var8.getItem() == Items.OBSIDIAN && var8.getCount() >= (int)8852852428068880392L) {
               AABB var9 = var1.getBoundingBox();
               AABB var10 = var9.setMinY(var9.getCenter().y).inflate(0.5, 0.0, 0.5);
               if (var6.getBoundingBox().intersects(var10)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   boolean S() {
      if (this.JN) {
         return false;
      } else {
         LivingEntity var4 = this.JT;
         if (this.o.v() && var4 instanceof Player && var4.isAlive()) {
            for (Entity var6 : this.x().level.entitiesForRendering()) {
               if ("arrow".equals(BuiltInRegistries.ENTITY_TYPE.getKey(var6.getType()).getPath()) && !(var6.getY() < var4.getEyeY())) {
                  Vec3 var7 = var6.position();
                  Vec3 var8 = var4.getEyePosition();
                  double var9 = Math.hypot(var7.x - var8.x, var7.z - var8.z);
                  double var11 = Math.abs(var4.getEyeY() - var6.getEyeY());
                  if (var9 < 0.5 && var11 < 4.0) {
                     return true;
                  }
               }
            }

            return false;
         } else {
            return false;
         }
      }
   }

   boolean r(LivingEntity var1) {
      if (var1 == null) {
         return true;
      } else if (var1 instanceof Player var5 && var5.isCreative()) {
         return true;
      } else if (this.Jq.v() && FriendManager.B(var1)) {
         return true;
      } else if (var1.isAlive() && !var1.isDeadOrDying()) {
         return !(var1.distanceTo(K.player) > this.b.q()) && var1 != K.player ? var1.isSpectator() : true;
      } else {
         return true;
      }
   }

   static SpeedMineModule e() {
      return (SpeedMineModule)ModuleManager.O(SpeedMineModule.class);
   }

   public boolean D() {
      SpeedMineModule var4 = e();
      boolean var5 = false;
      float var6 = 2.0F + 0.5F * this.h.c();
      double var7 = var4.Q() + var4.U() * var6;
      if (var7 >= var4.Y()) {
         BlockPos var9 = var4.Q();
         if (var9 != null && SpeedMineModule.g(var9)) {
            var5 = true;
         }
      }

      if (this.JF.v()) {
         if (var5) {
            return true;
         }

         if (!var4.z(100L)) {
            return true;
         }
      }

      return false;
   }

   void A() {
      String var3 = SpeedMineModule.y();
      ArrayList var4 = new ArrayList();
      if (this.JF.v() && this.D()) {
         SpeedMineModule var5 = e();
         if (var5.e() != null) {
            var4.add(var5.e());
         }

         if (var5.o() != null) {
            var4.add(var5.o());
         }
      }

      this.JL = List.copyOf(var4);
   }

   boolean X() {
      if (SpeedMineModule.b()) {
         return true;
      } else if (this.r(this.JT)) {
         return true;
      } else if (K.player.isSleeping()) {
         return true;
      } else if (K.player.isUsingItem() && this.r.v()) {
         return true;
      } else {
         boolean var4 = K.gameMode.isDestroying();
         if (!var4) {
            SpeedMineModule var5 = e();
            if (SpeedMineModule.g(var5.e())) {
               var4 = var5.u();
            }
         }

         return var4 && this.Jd.v() ? true : K.player.isDeadOrDying();
      }
   }

   CrystalPlacement n(List var1) {
      if (K.player != null && K.level != null) {
         boolean var5 = this.D();
         float var6 = var5 ? 999.0F : this.Jp.q();
         boolean var7 = var5;
         SpeedMineModule var8 = e();
         if (var8.W() && !var8.G()) {
            var7 = false;
         }

         CrystalPlacement var9 = this.G;
         CrystalTarget var10 = null;
         PlaceOptions var11 = new PlaceOptions(this)
            .H(this.C.v())
            .S(this.J8.v())
            .I(!var5)
            .K(this.JQ.v() && this.J())
            .k(var7)
            .S(this.JD.v() ? this.s.c() : 0)
            .J(var6);
         if (var9 != null && var11.s(var9.R())) {
            var10 = this.t(var9.R(), DamageCalculator.i(var9.R()), var1);
         }

         Vec3 var12 = this.U;
         if (var12 == null) {
            return null;
         } else {
            MutableBlockPos var13 = new MutableBlockPos();
            float var14 = this.Ju.q();
            CrystalPlacement var15 = null;

            for (double var16 = -Math.floor(var14); var16 < Math.ceil(var14); var16++) {
               for (double var18 = -Math.floor(var14); var18 < Math.ceil(var14); var18++) {
                  for (double var20 = -Math.floor(var14); var20 < Math.ceil(var14); var20++) {
                     var13.set(var12.x + var16, var12.y + var18, var12.z + var20);
                     boolean var22 = DamageCalculator.i(var13);
                     if (var15 == null || var15.n() == CrystalPlaceCheck.OBSIDIAN || var22) {
                        double var23 = var12.distanceTo(Vec3.atCenterOf(var13));
                        if (!(var23 > var14) && !(var23 > var6) && var11.s(var13)) {
                           boolean var25 = true;
                           if (this.Ju.q() != this.JR.q()) {
                              var25 = this.j(var12, this.T(var13));
                           }

                           if ((var25 || !(var23 > this.JR.q())) && (!this.y.v() || !this.w(var13).isEmpty())) {
                              Vec3 var26 = Vec3.upFromBottomCenterOf(var13, 1.0);
                              double var27 = DamageCalculator.g(var26, K.player, this.L(K.player), 6.0, true, List.of(), var13.immutable(), this.P.v());
                              CrystalTarget var29 = this.t(var13, var22, var1);
                              if (var29 != null) {
                                 CrystalTargetReason var30 = CrystalTargetReason.v(var29.u(), var29.S());
                                 if (!this.l(false, var29.u(), var27, var29.S(), var30)) {
                                    CrystalPlaceCheck var31 = CrystalPlaceCheck.NONE;
                                    if (var10 == null || var9.R().equals(var13) || !(Math.round(var10.S()) >= var29.S())) {
                                       if (!var25 && var23 > this.JR.q()) {
                                          var31 = CrystalPlaceCheck.RAYTRACE;
                                       }

                                       if (this.JQ.v() && !var22) {
                                          AABB var32 = this.L(var29.u()).minmax(var29.u().getBoundingBox());
                                          if (var32.intersects(new AABB(var13)) || !this.a(var13) || !this.I.v() && this.H(var13) == null) {
                                             continue;
                                          }

                                          var31 = CrystalPlaceCheck.OBSIDIAN;
                                       }

                                       if (!(this.JT instanceof Player)) {
                                          var31 = CrystalPlaceCheck.NON_PLAYER;
                                       }

                                       var15 = new CrystalPlacement(var13.immutable(), var29.u(), var29.S(), var31).f(var15);
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            return var15;
         }
      } else {
         return null;
      }
   }

   CrystalTarget t(BlockPos var1, boolean var2, List var3) {
      SpeedMineModule.y();
      CrystalTarget var7 = null;

      for (LivingEntity var9 : var3) {
         if (!this.r(var9) && (!(var1.getY() > var9.getY() + 1.5) || var2)) {
            AABB var10 = this.L(var9);
            double var11 = this.k(false, var9);
            double var13 = this.I(var1, var9, var10, true);
            CrystalTargetReason var15 = CrystalTargetReason.v(var9, var13);
            boolean var16 = var9.isHolding(Items.END_CRYSTAL);
            if (!this.W.v() || DamageCalculator.L(var9) || var16) {
               Vec3 var17 = new Vec3((var10.minX + var10.maxX) * 0.5, var10.minY, (var10.minZ + var10.maxZ) * 0.5);
               double var18 = var17.distanceTo(Vec3.atBottomCenterOf(var1));
               if ((!(var18 > this.Jm.q()) || var15.s || this.N || this.JN)
                  && (!(var11 > var13) && !(var13 < 0.5) || var15.s)
                  && (var7 == null || var13 > var7.S())) {
                  var7 = new CrystalTarget(var9, var13, var15);
               }
            }
         }
      }

      return var7;
   }

   double I(BlockPos var1, LivingEntity var2, AABB var3, boolean var4) {
      SpeedMineModule var8 = e();
      BlockPos var9 = var8.r();
      boolean var10 = var4 || var9 != null && var9.equals(var8.Q());
      Vec3 var11 = Vec3.upFromBottomCenterOf(var1, 1.0);
      BlockPos var12 = var4 ? var1.immutable() : null;
      List var13 = var10 ? this.JL : List.of();
      return DamageCalculator.g(var11, var2, var3, 6.0, true, var13, var12, this.P.v());
   }

   AABB L(LivingEntity var1) {
      return this.JD.v() && var1 instanceof Player var5 ? this.x(var5, this.s.c()) : C(var1);
   }

   static AABB C(Entity var0) {
      SpeedMineModule.y();
      AABB var4 = var0.getBoundingBox();
      InterpolationHandler var5 = var0.getInterpolation();
      if (var5 == null) {
         return var4;
      } else {
         Vec3 var6 = var5.position();
         if (var6.lengthSqr() == 0.0) {
            return var4;
         } else {
            double var7 = var4.getXsize() / 2.0;
            double var9 = var4.getZsize() / 2.0;
            return new AABB(-var7, 0.0, -var9, var7, var4.getYsize(), var9).move(var6);
         }
      }
   }

   double k(boolean var1, LivingEntity var2) {
      if (!this.N && !this.JN) {
         if (this.JH.v()) {
            if (D(var2) <= this.B.q()) {
               return 0.6;
            }

            if (var2 instanceof Player var6 && r(var6) <= this.J9.c()) {
               return 0.6;
            }

            if (var2.isUsingItem() && var2.getUseItem().is(Items.SHIELD) && this.c.v()) {
               return 0.6;
            }
         }

         if (this.x().level.getBlockState(var2.blockPosition()).is(Blocks.NETHER_PORTAL)) {
            return 0.6;
         } else {
            double var10 = this.A.q();
            double var8 = this.n.q();
            if (this.A.q() >= 20.1F) {
               var10 = D(var2);
            }

            if (this.D()) {
               var10 = Math.min(var10, this.Y.v() ? 0.6 : 5.0);
               var8 = 3.0;
            }

            return Math.min(var1 ? var8 : var10, (double)D(var2));
         }
      } else {
         return 0.1;
      }
   }

   boolean l(boolean var1, LivingEntity var2, double var3, double var5, CrystalTargetReason var7) {
      SpeedMineModule.y();
      boolean var11 = K.player.isHolding(Items.TOTEM_OF_UNDYING);
      if (!(var3 >= D(K.player)) || !this.i.v() || var7.g() && var11) {
         if (var1 && var7 == CrystalTargetReason.INTERSECTION) {
            return false;
         } else if (var7.g()) {
            return false;
         } else if (!var1 && var3 > 0.0 && var5 / var3 < this.JS.q()) {
            return true;
         } else {
            if (!(var5 >= D(var2))) {
               if (!(var5 >= this.k(var1, var2))) {
                  return true;
               }

               double var12 = var1 ? this.p.q() : this.JP.q();
               if (!(var3 <= var12)) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return true;
      }
   }

   static float D(LivingEntity var0) {
      return var0.getHealth() + var0.getAbsorptionAmount();
   }

   static float r(Player var0) {
      float var4 = 100.0F;
      SpeedMineModule.y();

      for (EquipmentSlot var8 : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
         ItemStack var9 = var0.getItemBySlot(var8);
         if (var9.isDamageableItem()) {
            float var10 = ((float)var9.getMaxDamage() - var9.getDamageValue()) / var9.getMaxDamage();
            var4 = Math.min(var4, (float)(100 - (int)((1.0F - var10) * 100.0F)));
         }
      }

      return var4;
   }

   void d() {
      String var3 = SpeedMineModule.y();
      if (K.player != null && this.R.v() && !this.Z()) {
         boolean var4 = K.player.getOffhandItem().is(Items.END_CRYSTAL);
         boolean var5 = K.player.isHolding(Items.END_CRYSTAL);
         boolean var6 = this.JT == null;
         if (!this.X.v() && !this.N && !this.JN && !var6 || !var6 && !(this.k < this.A.q()) || !var6 && !(this.k < 5.0F) || this.Js.u(this.v())) {
            CrystalPlacement var7 = this.G;
            if (var7 == null) {
               this.X();
            } else {
               BlockPos var8 = var7.R();
               LivingEntity var9 = this.JT;
               if (var8 != null && var9 != null) {
                  double var10 = this.k(false, var9);
                  double var12 = DamageCalculator.g(Vec3.upFromBottomCenterOf(var8, 1.0), var9, this.L(var9), 6.0, true, this.JL, var8, this.P.v());
                  if (this.JD.v() && var12 > 2.0 && var12 < var10) {
                     var12 = Math.max(var12, this.I(var8, var9, C(var9), true));
                  }

                  if (var12 < var10) {
                     this.X();
                  } else if (!DamageCalculator.i(var8)) {
                     if (var7.n() == CrystalPlaceCheck.OBSIDIAN && this.JQ.v()) {
                        this.K(var8);
                     }
                  } else {
                     int var14 = -1;
                     int var15 = this.f(Items.END_CRYSTAL);
                     if (K.level.getBlockState(var8.above()).getBlock() == Blocks.FIRE) {
                        K.getConnection().send(new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var8.above(), Direction.DOWN));
                        K.getConnection().send(new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var8.above(), Direction.DOWN));
                     } else {
                        if (!this.Q.n(SwapMode.Off) && !var5 && !this.U() && var15 != -1) {
                           var14 = K.player.getInventory().getSelectedSlot();
                           if (this.Q.n(SwapMode.Silent)) {
                              this.d++;
                           }

                           if (this.Q.n(SwapMode.Normal) && this.z.v()) {
                              this.Jo = var14;
                           }

                           this.Q(var15);
                        }

                        if (var5 || var14 != -1) {
                           this.B(var8, var4, var12);
                           if (this.Q.n(SwapMode.Silent)) {
                              if (var14 != -1) {
                                 this.d++;
                                 this.Q(var14);
                              }
                           }
                        }
                     }
                  }
               } else {
                  this.X();
               }
            }
         }
      }
   }

   void B(BlockPos var1, boolean var2, double var3) {
      SpeedMineModule.y();
      Direction var8 = this.n(var1);
      if (var8 != null) {
         if (var1.equals(this.J) || this.J == null || !this.JW.n(SequentialMode.Off)) {
            Vec3 var9 = Vec3.atCenterOf(var1).relative(var8, 0.5);
            Vec3 var10 = this.v(var1, var8);
            if (var10 != null) {
               var9 = var10;
            }

            if (this.Ju.q() == this.JR.q()) {
               var9 = var8.getAxis() == Axis.Y ? Vec3.atCenterOf(var1).relative(var8, 0.5) : Vec3.atCenterOf(var1).relative(var8, 0.5).add(0.0, 0.5, 0.0);
            }

            if (this.y() && !this.g) {
               this.e(var9);
            }

            InteractionHand var11 = var2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
            BlockHitResult var12 = new BlockHitResult(var9, var8, var1, false);
            ((MultiPlayerGameModeAccessor)K.gameMode).invokeStartPrediction(K.level, AutoCrystalModule::KWPelzDc);
            K.player.swing(var11);
            this.a = var1;
            if (this.JZ.v() && this.t.v()) {
               this.JI = var1;
               this.Jx = (float)var3;
               this.V = System.currentTimeMillis() + 150L;
            }

            this.Js.E();
         }
      }
   }

   Direction n(BlockPos var1) {
      SpeedMineModule.y();
      List var5 = this.w(var1);
      if (var5.isEmpty()) {
         var5 = List.of(Direction.values());
      }

      Vec3 var6 = this.U;
      Direction var7 = null;
      double var8 = Double.MAX_VALUE;

      for (Direction var11 : var5) {
         if (this.M(var1, var11)) {
            double var12 = var6.distanceTo(Vec3.atCenterOf(var1).relative(var11, 0.5));
            if (var12 < var8) {
               var8 = var12;
               var7 = var11;
            }
         }
      }

      return var7;
   }

   boolean M(BlockPos var1, Direction var2) {
      if (this.Ju.q() == this.JR.q()) {
         return true;
      } else {
         return this.U.distanceTo(Vec3.atCenterOf(var1)) < this.Ju.q() ? true : this.j(this.U, this.Q(var1, var2));
      }
   }

   Vec3 v(BlockPos var1, Direction var2) {
      SpeedMineModule.y();
      Vec3 var6 = null;
      double var7 = Double.MAX_VALUE;

      for (Vec3 var10 : Z(var1, var2)) {
         if (this.p(var10, var1)) {
            double var11 = this.U.distanceTo(var10);
            if (var11 < var7) {
               var7 = var11;
               var6 = var10;
            }
         }
      }

      return var6;
   }

   boolean p(Vec3 var1, BlockPos var2) {
      if (this.Ju.q() == this.JR.q()) {
         return true;
      } else {
         double var6 = this.U.distanceTo(var1);
         return var6 >= this.JR.q() ? this.H(this.U, var1, var2) : var6 <= this.Ju.q();
      }
   }

   boolean J() {
      SpeedMineModule.y();
      BlockPos var4 = this.J5;
      LivingEntity var5 = this.JT;
      if (var4 != null && var5 != null) {
         if (!new PlaceOptions(this).H(this.C.v()).S(this.J8.v()).s(var4)) {
            return true;
         }

         boolean var6 = this.JR.q() == this.Ju.q() || this.j(this.U, this.T(var4));
         double var7 = K.player.getEyePosition().distanceTo(Vec3.atCenterOf(var4));
         if (var7 > this.Ju.q()) {
            return true;
         }

         if (!var6 && var7 > this.JR.q()) {
            return true;
         }

         double var9 = DamageCalculator.A(Vec3.upFromBottomCenterOf(var4, 1.0), var5, this.L(var5));
         if (var9 >= this.k(false, var5)) {
            return false;
         }
      }

      return this.w.u(Math.max(this.v(), (long)this.f.c()));
   }

   void K(BlockPos var1) {
      String var4 = SpeedMineModule.y();
      if (K.isSameThread() && this.J()) {
         int var5 = this.f(Items.END_CRYSTAL);
         if (K.player.getOffhandItem().is(Items.END_CRYSTAL) || var5 != -1) {
            Direction var6 = this.H(var1);
            Vec3 var7 = Vec3.atCenterOf(var1);
            if (var6 != null) {
               var7 = var7.relative(var6, 0.5);
            }

            int var8 = K.player.getInventory().getSelectedSlot();
            int var9 = this.f(Items.OBSIDIAN);
            if (var9 != -1) {
               if (var6 != null || this.I.v()) {
                  if (this.a(var1)) {
                     if (var9 != var8) {
                        this.Q(var9);
                     }

                     BlockPos var10 = var6 == null ? var1 : var1.relative(var6);
                     Direction var11 = var6 == null ? Direction.UP : var6.getOpposite();
                     BlockHitResult var12 = new BlockHitResult(var7, var11, var10, false);
                     ((MultiPlayerGameModeAccessor)K.gameMode).invokeStartPrediction(K.level, AutoCrystalModule::XUouxGnA);
                     K.player.swing(InteractionHand.MAIN_HAND);
                     this.w.E();
                     if (this.y()) {
                        this.e(var7);
                     }

                     this.J5 = var1;
                     if (var9 != var8) {
                        this.Q(var8);
                     }
                  }
               }
            }
         }
      }
   }

   Direction H(BlockPos var1) {
      SpeedMineModule.y();
      Vec3 var5 = K.player.getEyePosition();
      Direction var6 = null;
      double var7 = Double.MAX_VALUE;

      for (Direction var12 : Direction.values()) {
         BlockPos var13 = var1.relative(var12);
         BlockState var14 = K.level.getBlockState(var13);
         if (!var14.canBeReplaced() && !var14.getCollisionShape(K.level, var13).isEmpty() && this.w(var13).contains(var12.getOpposite())) {
            double var15 = var5.distanceTo(Vec3.atCenterOf(var1).relative(var12, 0.5));
            if (var15 < var7) {
               var7 = var15;
               var6 = var12;
            }
         }
      }

      return var6;
   }

   boolean a(BlockPos var1) {
      if (this.x().level.isInWorldBounds(var1) && this.x().level.getBlockState(var1).canBeReplaced()) {
         for (Entity var6 : this.x().level.getEntities((Entity)null, new AABB(var1))) {
            if (var6.isAlive() && !(var6 instanceof ItemEntity) && !(var6 instanceof ExperienceOrb)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   void U() {
      String var3 = SpeedMineModule.y();
      if (this.J7.v()) {
         if (this.j.u(this.T.c())) {
            if (!this.Z()) {
               if (this.O.u(this.D()) || this.JB.n(InstantMode.Off) || !this.Z.v()) {
                  boolean var4 = this.D();
                  BlockPos var5 = e().Q();
                  if (!SpeedMineModule.g(var5)) {
                     var4 = false;
                     var5 = null;
                  }

                  LivingEntity var6 = this.JT;
                  EndCrystal var7 = null;
                  double var8 = -1337.0;
                  AABB var10 = this.L(var6);

                  for (Entity var12 : K.level.entitiesForRendering()) {
                     if (var12 instanceof EndCrystal var13 && this.Z(var13)) {
                        double var14 = this.I(BlockPos.containing(var12.position()).below(), var6, var10, false);
                        boolean var16 = false;
                        BlockPos var17 = this.a;
                        if (var17 != null
                           && !var12.blockPosition().equals(var17.above())
                           && var12.getBoundingBox().intersects(new AABB(var17.above()).expandTowards(0.0, 1.0, 0.0))
                           && !this.Js.u(200L)) {
                           var16 = true;
                        }

                        double var18 = DamageCalculator.A(var12.position(), K.player, K.player.getBoundingBox());
                        CrystalTargetReason var20 = var16 ? CrystalTargetReason.INTERSECTION : CrystalTargetReason.v(var6, var14);
                        if ((!(var14 <= var18) || var20.s || var16) && !this.l(true, var6, var18, var14, var20)) {
                           if (var16 && var7 == null && (!var4 || var5 == null)) {
                              var7 = var13;
                           }

                           if (!(var14 < this.k(true, var6)) && var14 > var8) {
                              var8 = var14;
                              var7 = var13;
                           }
                        }
                     }
                  }

                  if (var7 != null) {
                     this.g(var7);
                  }
               }
            }
         }
      }
   }

   boolean Z(EndCrystal var1) {
      if (var1.tickCount < this.Jt.c() && !this.D()) {
         return false;
      } else if (!var1.isRemoved() && this.JT != null) {
         boolean var5 = K.player.hasLineOfSight(var1);
         double var6 = K.player.getEyePosition().distanceTo(var1.position());
         return var6 <= (var5 ? this.Jp.q() : this.l.q());
      } else {
         return false;
      }
   }

   void g(EndCrystal var1) {
      SpeedMineModule.y();
      this.Jz = var1.getId();
      this.S(var1.getId());
      this.J = var1.blockPosition().below();
      this.D(var1.getId());
      if (this.P()) {
         AABB var5 = var1.getBoundingBox();
         this.e(new Vec3((var5.minX + var5.maxX) * 0.5, var5.minY + var5.getYsize() * 0.25, (var5.minZ + var5.maxZ) * 0.5));
         this.g = true;
      }

      this.j.E();
      this.w.E();
   }

   public void X(ClientboundAddEntityPacket var1) {
      try {
         if (K.player == null || K.level == null || !this.u()) {
            return;
         }

         if (this.Z() || this.X()) {
            return;
         }

         if (!"end_crystal".equals(BuiltInRegistries.ENTITY_TYPE.getKey(var1.getType()).getPath())) {
            return;
         }

         LivingEntity var5 = this.JT;
         if (var5 == null) {
            return;
         }

         if (this.JB.n(InstantMode.Off) || !this.J7.v()) {
            return;
         }

         if (this.D() && this.Z.v()) {
            return;
         }

         Vec3 var6 = new Vec3(var1.getX(), var1.getY(), var1.getZ());
         boolean var7 = this.Jp.q() == this.l.q() || this.H(K.player.getEyePosition(), var6, null);
         double var8 = K.player.getEyePosition().distanceTo(var6);
         if (var8 > (var7 ? this.Jp.q() : this.l.q())) {
            return;
         }

         double var10 = DamageCalculator.r(var6, var5);
         double var12 = DamageCalculator.r(var6, K.player);
         CrystalTargetReason var14 = CrystalTargetReason.v(var5, var10);
         if (var10 <= var12 && !var14.s) {
            return;
         }

         if (var10 < this.k(true, var5)) {
            return;
         }

         if (this.l(true, var5, var12, var10, var14)) {
            return;
         }

         BlockPos var15 = BlockPos.containing(var6);
         if (this.JB.n(InstantMode.Smart) && this.S.equals(var15)) {
            return;
         }

         if (this.P()) {
            this.e(var6);
         }

         this.S(var1.getId());
         this.J = var15;
         this.S = var15;
         this.Jz = var1.getId();
         this.w.E();
         if (!this.JW.n(SequentialMode.Off) && !this.D) {
            this.O.E();
            synchronized (this.J_) {
               this.d();
            }

            if (this.JW.n(SequentialMode.Single)) {
               this.D = true;
            }
         }

         this.D(var1.getId());
      } catch (Throwable var19) {
      }
   }

   void D(int var1) {
      SpeedMineModule.y();
      int var5 = this.JE.c();
      if (var5 > 1) {
         for (int var6 = 1; var6 < var5; var6++) {
            int var7 = var1 + var6;
            this.S(var7);
            this.JA.add(var7);
         }
      }
   }

   void S(int var1) {
      SpeedMineModule.y();
      boolean var5 = false;
      int var6 = K.player.getInventory().getSelectedSlot();
      if (K.isSameThread()) {
         var5 = this.B();
      }

      K.getConnection().send(new ServerboundAttackPacket(var1));
      K.getConnection().send(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
      if (var5 && this.Jv.n(SwapMode.Silent)) {
         this.d++;
         this.Q(var6);
      }
   }

   boolean B() {
      if (this.Jv.n(SwapMode.Off)) {
         return false;
      } else if (K.player.hasEffect(MobEffects.WEAKNESS) && !K.player.getMainHandItem().has(DataComponents.TOOL)) {
         int var4 = -1;

         for (int var5 = 0; var5 < 9; var5++) {
            if (K.player.getInventory().getItem(var5).has(DataComponents.WEAPON)) {
               var4 = var5;
               break;
            }
         }

         if (var4 == -1) {
            return false;
         } else {
            if (this.Jv.n(SwapMode.Silent)) {
               this.d++;
            }

            this.Q(var4);
            return true;
         }
      } else {
         return false;
      }
   }

   void e(Vec3 var1) {
      if (var1 != null) {
         this.J3 = System.currentTimeMillis();
         this.Jg = var1;
      }
   }

   public void n(float var1) {
      this.q = var1;
   }

   public float[] q() {
      SpeedMineModule.y();
      Vec3 var4 = this.Jg;
      if (!this.JC.n(AutoCrystalRotate.Off) && var4 != null && K.player != null) {
         if (System.currentTimeMillis() - this.J3 > 400L) {
            return null;
         } else {
            float var5 = K.getDeltaTracker().getGameTimeDeltaPartialTick(false);
            Vec3 var6 = var4.subtract(K.player.getEyePosition(var5));
            double var7 = Math.sqrt(var6.x * var6.x + var6.z * var6.z);
            float var9 = (float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(var6.z, var6.x)) - 90.0);
            float var10 = (float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(-var6.y, var7)));
            float var11 = Float.isNaN(this.q) ? K.player.getYRot() : this.q;
            var9 = var11 + Mth.wrapDegrees(var9 - var11);
            return new float[]{var9, var10};
         }
      } else {
         return null;
      }
   }

   void n() {
      String var3 = SpeedMineModule.y();
      int var4 = K.player.getInventory().getSelectedSlot();
      if (this.Jj != -1 && var4 != this.Jj) {
         if (this.d > 0) {
            this.d--;
         } else {
            this.L.E();
            this.x.E();
         }
      }

      this.Jj = var4;
   }

   void Q(int var1) {
      if (var1 >= 0 && var1 < 9) {
         K.player.getInventory().setSelectedSlot(var1);
         ((MultiPlayerGameModeAccessor)K.gameMode).invokeEnsureHasSentCarriedItem();
         this.Jj = var1;
      }
   }

   void X() {
      if (K.player != null && K.gameMode != null) {
         if (this.Q.n(SwapMode.Normal) && this.z.v() && this.Jo != -1) {
            this.Q(this.Jo);
            this.Jo = -1;
         }
      }
   }

   boolean U() {
      return this.Q.n(SwapMode.Normal) && !this.x.u((long)(50.0F * this.F.q()));
   }

   boolean Z() {
      return !this.L.u((long)(50.0F * this.M.q()));
   }

   int f(Item var1) {
      SpeedMineModule.y();

      for (int var5 = 0; var5 < 9; var5++) {
         if (K.player.getInventory().getItem(var5).is(var1)) {
            return var5;
         }
      }

      return -1;
   }

   long v() {
      return (long)(500.0F / Math.max(0.01F, SpeedMineModule.D() / 20.0F));
   }

   int D() {
      SpeedMineModule.y();
      PlayerInfo var4 = K.getConnection().getPlayerInfo(K.player.getUUID());
      return var4 == null ? 0 : var4.getLatency();
   }

   void y() {
      SpeedMineModule.y();

      for (Player var5 : this.x().level.players()) {
         this.J1.computeIfAbsent(var5.getId(), AutoCrystalModule::BwUnmPeQ).m();
      }

      this.J1.keySet().removeIf(AutoCrystalModule::ExYrqgAz);
   }

   AABB x(Player var1, int var2) {
      SpeedMineModule.y();
      MovementPredictor var6 = (MovementPredictor)this.J1.get(var1.getId());
      return var6 == null ? var1.getBoundingBox() : var6.M(var2);
   }

   List w(BlockPos var1) {
      SpeedMineModule.y();
      ArrayList var5 = new ArrayList<>(List.of(Direction.DOWN, Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST, Direction.UP));
      if (var1.getY() + 1 > K.level.getMaxY()) {
         var5.remove(Direction.UP);
      }

      Vec3 var6 = K.player.getEyePosition();
      Vec3 var7 = Vec3.atCenterOf(var1);
      double var8 = var6.x - var7.x;
      double var10 = var6.z - var7.z;
      if (var8 > 0.5) {
         var5.remove(Direction.WEST);
      } else if (var8 < -0.5) {
         var5.remove(Direction.EAST);
      } else {
         var5.remove(Direction.WEST);
         var5.remove(Direction.EAST);
      }

      if (var10 > 0.5) {
         var5.remove(Direction.NORTH);
      } else if (var10 < -0.5) {
         var5.remove(Direction.SOUTH);
      } else {
         var5.remove(Direction.NORTH);
         var5.remove(Direction.SOUTH);
      }

      if (var6.y < var1.getY()) {
         var5.remove(Direction.UP);
      }

      if (var6.y > var1.getY()) {
         var5.remove(Direction.DOWN);
      }

      return var5;
   }

   List T(BlockPos var1) {
      String var4 = SpeedMineModule.y();
      if (!this.e.v()) {
         return List.of(Vec3.atCenterOf(var1));
      } else {
         ArrayList var5 = new ArrayList(8);

         for (double var9 : new double[]{0.05, 0.95}) {
            for (double var14 : new double[]{0.05, 0.95}) {
               for (double var19 : new double[]{0.05, 0.95}) {
                  var5.add(new Vec3(var1.getX() + var9, var1.getY() + var14, var1.getZ() + var19));
               }
            }
         }

         return var5;
      }
   }

   List Q(BlockPos var1, Direction var2) {
      Vec3 var6 = Vec3.atCenterOf(var1).relative(var2, 0.5);
      SpeedMineModule.y();
      ArrayList var7 = new ArrayList();

      for (Vec3 var9 : Z(var1, var2)) {
         var7.add(var9.lerp(var6, 0.1));
      }

      var7.add(var6);
      return var7;
   }

   static List Z(BlockPos var0, Direction var1) {
      SpeedMineModule.y();
      double var5 = var0.getX();
      double var7 = var0.getY();
      double var9 = var0.getZ();
      double var11 = var1.getAxisDirection() == AxisDirection.POSITIVE ? 1.0 : 0.0;
      ArrayList var13 = new ArrayList(4);
      switch (AutoCrystalSwitchMap.k[var1.getAxis().ordinal()]) {
         case 1:
            var5 += var11;
            var13.add(new Vec3(var5, var7, var9));
            var13.add(new Vec3(var5, var7 + 1.0, var9));
            var13.add(new Vec3(var5, var7, var9 + 1.0));
            var13.add(new Vec3(var5, var7 + 1.0, var9 + 1.0));
            break;
         case 2:
            var7 += var11;
            var13.add(new Vec3(var5, var7, var9));
            var13.add(new Vec3(var5 + 1.0, var7, var9));
            var13.add(new Vec3(var5, var7, var9 + 1.0));
            var13.add(new Vec3(var5 + 1.0, var7, var9 + 1.0));
            break;
         case 3:
            var9 += var11;
            var13.add(new Vec3(var5, var7, var9));
            var13.add(new Vec3(var5 + 1.0, var7, var9));
            var13.add(new Vec3(var5, var7 + 1.0, var9));
            var13.add(new Vec3(var5 + 1.0, var7 + 1.0, var9));
      }

      return var13;
   }

   boolean j(Vec3 var1, List var2) {
      SpeedMineModule.y();

      for (Vec3 var7 : var2) {
         if (this.H(var1, var7, null)) {
            return true;
         }
      }

      return false;
   }

   boolean H(Vec3 var1, Vec3 var2, BlockPos var3) {
      SpeedMineModule.y();
      BlockHitResult var7 = K.level.clip(new ClipContext(var1, var2, Block.COLLIDER, Fluid.NONE, K.player));
      return var7.getType() == Type.MISS || var3 != null && var7.getBlockPos().equals(var3);
   }

   @Override
   public void y(LevelRenderContext var1) {
      this.l();
      CrystalPlacement var2 = this.G;
      if (this.JZ.v() && var2 != null) {
         EspRenderer.S(var1, new EspBox(new AABB(var2.R()), this.JY.X(), this.v.X()), (EspShape)this.Jk.U());
      }
   }

   @Override
   public void C(GuiGraphicsExtractor var1, float var2) {
      if (this.JZ.v() && this.t.v() && this.JI != null) {
         long var6 = (long)(this.Ji.q() * 1000.0F);
         if (System.currentTimeMillis() < this.V + var6) {
            i();
            Vector2f var8 = WorldToScreen.r(Vec3.atCenterOf(this.JI));
            if (var8 != null) {
               String var9 = String.format("%.1f", this.Jx);
               AmetiumFonts.f(var1, var9, Math.round(var8.x) - AmetiumFonts.H(var9) / 2, Math.round(var8.y), -1);
            }
         }
      }
   }

   final Minecraft x() {
      return K;
   }

   private static Packet XUouxGnA(BlockHitResult var0, int var1) {
      return new ServerboundUseItemOnPacket(InteractionHand.MAIN_HAND, var0, var1);
   }

   private static Packet KWPelzDc(InteractionHand var0, BlockHitResult var1, int var2) {
      return new ServerboundUseItemOnPacket(var0, var1, var2);
   }

   private static boolean ZIaqIbYP(Integer var0) {
      return K.level.getEntity(var0) != null;
   }

   private static CrystalPlacement RUSLrtbI(Throwable var0) {
      return null;
   }

   private CrystalPlacement ocgkHEnA(List var1) {
      return this.n(var1);
   }

   private boolean bSncZxBh() {
      return this.Ja.n(AutoCrystalPage.Misc) && this.JF.v();
   }

   private boolean qyCLmVyG() {
      return this.Ja.n(AutoCrystalPage.Misc) && this.JF.v();
   }

   private boolean PhBxxAVr() {
      return this.Ja.n(AutoCrystalPage.Misc) && this.JD.v();
   }

   private boolean igpAAzQG() {
      return this.Ja.n(AutoCrystalPage.Swap) && this.Q.n(SwapMode.Normal);
   }

   private boolean njRuskUQ() {
      return this.Ja.n(AutoCrystalPage.Swap) && this.Q.n(SwapMode.Normal);
   }

   private boolean cwcUyFdt() {
      return this.Ja.n(AutoCrystalPage.Damage) && this.JH.v();
   }

   private boolean IplJKmiJ() {
      return this.Ja.n(AutoCrystalPage.Break) && !this.JB.n(InstantMode.Always);
   }

   private boolean PwMVAFAr() {
      return this.Ja.n(AutoCrystalPage.Break) && !this.JB.n(InstantMode.Off);
   }

   private boolean yvrFsenA() {
      return this.Ja.n(AutoCrystalPage.Place) && this.JQ.v();
   }

   private boolean DUiHEKLS() {
      return this.Ja.n(AutoCrystalPage.Place) && this.JQ.v();
   }

   private static Thread xFzuaaHk(Runnable var0) {
      Thread var3 = new Thread(var0, "Ametium-AutoCrystal");
      var3.setDaemon(true);
      return var3;
   }

   static boolean ExYrqgAz(AutoCrystalModule var0, Integer var1) {
      return var0.x().level.getEntity(var1) == null;
   }

   static MovementPredictor BwUnmPeQ(Player var0, Integer var1) {
      return new MovementPredictor(var0);
   }

   public static void i() {
   }
}
