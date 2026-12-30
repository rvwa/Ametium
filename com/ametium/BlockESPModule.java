package com.ametium;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.HashSet;
import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;

public class BlockESPModule extends Module {
   static BlockESPModule E;
   final EnumSetting U = (EnumSetting)this.e(new EnumSetting("Page", BlockESPPage.General).c());
   final RegistryListSetting q = (RegistryListSetting)this.e(
      RegistryListSetting.f("Blocks", new Block[]{Blocks.CHEST, Blocks.TRAPPED_CHEST, Blocks.ENDER_CHEST})
   );
   final NumberSetting b = (NumberSetting)this.e(NumberSetting.X("Range", 32, 8, 160));
   final EnumSetting u = (EnumSetting)this.e(new EnumSetting("Shape", EspShape.Both));
   final ColorSetting D = (ColorSetting)this.e(new ColorSetting("Sides", 1090466611));
   final ColorSetting M = (ColorSetting)this.e(new ColorSetting("Lines", -419482829));
   final Set w = new ReferenceOpenHashSet();
   final LongOpenHashSet Q = new LongOpenHashSet();
   final Long2ObjectOpenHashMap t = new Long2ObjectOpenHashMap();
   Set N;
   ClientLevel j;
   boolean o = true;
   long[] x = new long[0];
   int[] C = new int[0];

   public BlockESPModule() {
      super("BlockESP", Category.RENDER);
      this.q.m(c(this.U, BlockESPPage.General));
      this.b.m(c(this.U, BlockESPPage.General));
      this.u.m(c(this.U, BlockESPPage.Render));
      this.D.m(c(this.U, BlockESPPage.Render));
      this.M.m(c(this.U, BlockESPPage.Render));
      E = this;
      ClientChunkEvents.CHUNK_LOAD.register(this::ooopbdYN);
      ClientChunkEvents.CHUNK_UNLOAD.register(this::PfRgIuTx);
   }

   public static void G(Level var0, BlockPos var1) {
      SpeedMineModule.y();
      BlockESPModule var5 = E;
      if (var5 != null && var5.u() && var0 == var5.j && q().isSameThread()) {
         long var6 = var1.asLong();
         if (var5.w.contains(var0.getBlockState(var1).getBlock())) {
            var5.k(var6);
         } else {
            var5.E(var6);
         }
      }
   }

   @Override
   protected void u() {
      this.N = null;
      this.j = null;
      this.C();
   }

   @Override
   protected void o() {
      this.b();
      this.j = null;
      this.N = null;
   }

   @Override
   public void e() {
      this.C();
   }

   @Override
   public void y(LevelRenderContext var1) {
      SpeedMineModule.y();
      this.C();
      if (this.o) {
         this.P();
      }

      if (this.x.length != 0 && this.U().player != null) {
         BlockPos var5 = this.U().player.blockPosition();
         int var6 = var5.getX();
         int var7 = var5.getY();
         int var8 = var5.getZ();
         int var9 = this.b.c();
         long var10 = (long)var9 * var9;
         long[] var12 = new long[this.x.length];
         int[] var13 = new int[this.x.length];
         int var14 = 0;

         for (int var15 = 0; var15 < this.x.length; var15++) {
            long var16 = this.x[var15];
            int var18 = BlockPos.getX(var16) - var6;
            int var19 = BlockPos.getY(var16) - var7;
            int var20 = BlockPos.getZ(var16) - var8;
            if (E(var18, var19, var20) <= var10) {
               int var21 = this.C[var15];
               if (var21 != 0) {
                  if ((var21 & 1) != 0 && E(var18 - 1, var19, var20) > var10) {
                     var21 &= -2;
                  }

                  if ((var21 & 2) != 0 && E(var18 + 1, var19, var20) > var10) {
                     var21 &= -3;
                  }

                  if ((var21 & 4) != 0 && E(var18, var19 - 1, var20) > var10) {
                     var21 &= -5;
                  }

                  if ((var21 & 8) != 0 && E(var18, var19 + 1, var20) > var10) {
                     var21 &= -9;
                  }

                  if ((var21 & 16) != 0 && E(var18, var19, var20 - 1) > var10) {
                     var21 &= -17;
                  }

                  if ((var21 & 32) != 0 && E(var18, var19, var20 + 1) > var10) {
                     var21 &= -33;
                  }
               }

               var12[var14] = var16;
               var13[var14] = var21;
               var14++;
            }
         }

         EspRenderer.b(var1, var12, var13, var14, (EspShape)this.u.U(), this.D.X(), this.M.X());
      }
   }

   static long E(long var0, long var2, long var4) {
      return var0 * var0 + var2 * var2 + var4 * var4;
   }

   static long O(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   static long w(long var0) {
      return O(BlockPos.getX(var0) >> 4, BlockPos.getZ(var0) >> 4);
   }

   void C() {
      if (this.U().level != null && this.U().player != null) {
         Set var4 = (Set)this.q.U();
         if (this.U().level != this.j || !var4.equals(this.N)) {
            this.N = new HashSet(var4);
            this.j = this.U().level;
            this.w.clear();

            for (Block var6 : this.q.y()) {
               if (this.q.A(var6)) {
                  this.w.add(var6);
               }
            }

            this.b();
            if (!this.w.isEmpty()) {
               int var11 = this.U().options.getEffectiveRenderDistance() + 2;
               int var12 = this.U().player.blockPosition().getX() >> 4;
               int var7 = this.U().player.blockPosition().getZ() >> 4;

               for (int var8 = var12 - var11; var8 <= var12 + var11; var8++) {
                  for (int var9 = var7 - var11; var9 <= var7 + var11; var9++) {
                     LevelChunk var10 = this.U().level.getChunkSource().getChunk(var8, var9, false);
                     if (var10 != null) {
                        this.B(var10);
                     }
                  }
               }
            }
         }
      } else {
         if (this.j != null) {
            this.b();
            this.j = null;
         }
      }
   }

   void b() {
      this.Q.clear();
      this.t.clear();
      this.o = true;
   }

   void B(LevelChunk var1) {
      SpeedMineModule.y();
      int var5 = var1.getPos().getMinBlockX();
      int var6 = var1.getPos().getMinBlockZ();
      this.l(O(var5 >> 4, var6 >> 4));
      if (!this.w.isEmpty()) {
         LevelChunkSection[] var7 = var1.getSections();
         int var8 = var1.getMinY();

         for (int var9 = 0; var9 < var7.length; var9++) {
            LevelChunkSection var10 = var7[var9];
            if (var10 != null && !var10.hasOnlyAir() && var10.maybeHas(BlockESPModule::BymHwAYe)) {
               int var11 = var8 + (var9 << 4);

               for (int var12 = 0; var12 < 16; var12++) {
                  for (int var13 = 0; var13 < 16; var13++) {
                     for (int var14 = 0; var14 < 16; var14++) {
                        if (this.w.contains(var10.getBlockState(var14, var12, var13).getBlock())) {
                           this.k(BlockPos.asLong(var5 + var14, var11 + var12, var6 + var13));
                        }
                     }
                  }
               }
            }
         }
      }
   }

   void l(long var1) {
      SpeedMineModule.y();
      LongOpenHashSet var6 = (LongOpenHashSet)this.t.remove(var1);
      if (var6 != null) {
         LongIterator var7 = var6.iterator();

         while (var7.hasNext()) {
            this.Q.remove(var7.nextLong());
         }

         this.o = true;
      }
   }

   void k(long var1) {
      if (this.Q.add(var1)) {
         ((LongOpenHashSet)this.t.computeIfAbsent(w(var1), BlockESPModule::dSYcbgAf)).add(var1);
         this.o = true;
      }
   }

   void E(long var1) {
      String var5 = SpeedMineModule.y();
      if (this.Q.remove(var1)) {
         long var6 = w(var1);
         LongOpenHashSet var8 = (LongOpenHashSet)this.t.get(var6);
         if (var8 != null) {
            var8.remove(var1);
            if (var8.isEmpty()) {
               this.t.remove(var6);
            }
         }

         this.o = true;
      }
   }

   void P() {
      SpeedMineModule.y();
      this.o = false;
      long[] var4 = new long[this.Q.size()];
      int[] var5 = new int[var4.length];
      int var6 = 0;

      for (LongIterator var7 = this.Q.iterator(); var7.hasNext(); var6++) {
         long var8 = var7.nextLong();
         int var10 = BlockPos.getX(var8);
         int var11 = BlockPos.getY(var8);
         int var12 = BlockPos.getZ(var8);
         byte var13 = 0;
         if (this.Q.contains(BlockPos.asLong(var10 - 1, var11, var12))) {
            var13 |= 1;
         }

         if (this.Q.contains(BlockPos.asLong(var10 + 1, var11, var12))) {
            var13 |= 2;
         }

         if (this.Q.contains(BlockPos.asLong(var10, var11 - 1, var12))) {
            var13 |= 4;
         }

         if (this.Q.contains(BlockPos.asLong(var10, var11 + 1, var12))) {
            var13 |= 8;
         }

         if (this.Q.contains(BlockPos.asLong(var10, var11, var12 - 1))) {
            var13 |= 16;
         }

         if (this.Q.contains(BlockPos.asLong(var10, var11, var12 + 1))) {
            var13 |= 32;
         }

         var4[var6] = var8;
         var5[var6] = var13;
      }

      this.x = var4;
      this.C = var5;
   }

   final Minecraft U() {
      return K;
   }

   static final Minecraft q() {
      return K;
   }

   private void PfRgIuTx(ClientLevel var1, LevelChunk var2) {
      if (this.u() && var1 == this.j) {
         this.l(O(var2.getPos().getMinBlockX() >> 4, var2.getPos().getMinBlockZ() >> 4));
      }
   }

   private void ooopbdYN(ClientLevel var1, LevelChunk var2) {
      if (this.u() && var1 == this.j) {
         this.B(var2);
      }
   }

   static boolean BymHwAYe(BlockESPModule var0, BlockState var1) {
      return var0.w.contains(var1.getBlock());
   }

   static LongOpenHashSet dSYcbgAf(long var0) {
      return new LongOpenHashSet();
   }
}
