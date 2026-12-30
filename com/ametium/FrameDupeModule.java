package com.ametium;

import java.lang.invoke.MethodHandles;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public class FrameDupeModule extends Module {
   static final long M;
   static final long E;
   final EnumSetting q = (EnumSetting)this.e(new EnumSetting("Page", FrameDupePage.General).c());
   final EnumSetting Y = (EnumSetting)this.e(new EnumSetting("Mode", FrameDupeMode.WhiteList));
   final RegistryListSetting Z = (RegistryListSetting)this.e(RegistryListSetting.d("Items", new Item[]{Items.SHULKER_BOX}));
   final NumberSetting B = (NumberSetting)this.e(NumberSetting.l("Range", 6.0, 0.0, 6.0));
   final NumberSetting h = (NumberSetting)this.e(NumberSetting.X("Delay", 0, 0, 10));
   final BooleanSetting J = (BooleanSetting)this.e(new BooleanSetting("Auto Place", true));
   final BooleanSetting L = (BooleanSetting)this.e(new BooleanSetting("Auto Refill", true));
   final BooleanSetting d = (BooleanSetting)this.e(new BooleanSetting("Render", true));
   final EnumSetting A = (EnumSetting)this.e(new EnumSetting("Shape", EspShape.Both));
   final ColorSetting c = (ColorSetting)this.e(new ColorSetting("Place Color", 1258356480));
   final ColorSetting u = (ColorSetting)this.e(new ColorSetting("Break Color", 1275002880));
   int X;
   int D;
   BlockPos I;
   Direction f;
   boolean o;
   int t = -1;
   FrameState g = FrameState.UNKNOWN;
   long z;
   final ArrayDeque G = new ArrayDeque();
   private static final long a = ZkmKeys.a(-7998341954471406764L, -6792806122905033819L, MethodHandles.lookup().lookupClass()).a(183352285408613L);
   private static final long[] b;
   private static final Integer[] e;
   private static final Map i = new HashMap(13);

   public FrameDupeModule() {
      super("FrameDupe", Category.PLAYER);
      this.Y.m(c(this.q, FrameDupePage.General));
      this.Z.m(c(this.q, FrameDupePage.General));
      this.B.m(c(this.q, FrameDupePage.General));
      this.h.m(c(this.q, FrameDupePage.General));
      this.J.m(c(this.q, FrameDupePage.General));
      this.L.m(c(this.q, FrameDupePage.General));
      this.d.m(c(this.q, FrameDupePage.Render));
      this.A.m(c(this.q, FrameDupePage.Render));
      this.c.m(c(this.q, FrameDupePage.Render));
      this.u.m(c(this.q, FrameDupePage.Render));
   }

   @Override
   protected void u() {
      this.X = 0;
      this.D = 0;
      this.t = -1;
      this.g = FrameState.UNKNOWN;
      this.z = 0L;
      this.G.clear();
   }

   @Override
   public void e() {
      if (this.I().player != null && this.I().level != null && this.I().gameMode != null && this.I().getConnection() != null) {
         if (this.D > 0) {
            this.D--;
         }

         long var4 = System.currentTimeMillis();
         long var6 = PlayerInfoUtil.t(this.I().player) + 150L;
         long var8 = PlayerInfoUtil.t(this.I().player) + 1000L;
         this.G.removeIf(FrameDupeModule::QYqoufzt);
         ItemFrame var10 = this.a();
         if (var10 == null) {
            this.t = -1;
            if (this.J.v() && this.f() != -1 && this.g() && this.h()) {
               this.P();
            }
         } else {
            if (var10.getId() != this.t) {
               this.t = var10.getId();
               this.g = FrameState.UNKNOWN;
            }

            if (var4 - this.z > var6) {
               this.g = var10.getItem().isEmpty() ? FrameState.EMPTY : FrameState.FILLED;
            }

            if (this.g != FrameState.UNKNOWN) {
               if (this.g == FrameState.FILLED) {
                  if (!this.g()) {
                     return;
                  }

                  this.F(var10);
                  this.g = FrameState.EMPTY;
               } else {
                  int var11 = this.f();
                  if (var11 == -1 || !this.g()) {
                     return;
                  }

                  this.X(var10, var11);
                  this.g = FrameState.FILLED;
               }

               this.z = var4;
               this.I = var10.getPos();
               this.f = var10.getDirection();
               this.D = (int)-2951292562767347707L;
            }
         }
      }
   }

   boolean g() {
      if (this.X > 0) {
         this.X--;
         return false;
      } else {
         this.X = this.h.c();
         return true;
      }
   }

   ItemFrame a() {
      SpeedMineModule.y();
      double var4 = (Double)this.B.U();
      List var6 = this.I().level.getEntitiesOfClass(ItemFrame.class, new AABB(this.I().player.blockPosition()).inflate(var4), FrameDupeModule::KmTmzyzF);

      for (ItemFrame var8 : var6) {
         if (var8.getId() == this.t) {
            return var8;
         }
      }

      return var6.stream().min(Comparator.comparingDouble(this.I().player::distanceTo)).orElse(null);
   }

   boolean I(ItemStack var1) {
      if (!var1.isEmpty() && !var1.is(Items.ITEM_FRAME) && !var1.is(Items.GLOW_ITEM_FRAME)) {
         boolean var5 = this.Z.A(var1.getItem());
         return this.Y.n(FrameDupeMode.WhiteList) == var5;
      } else {
         return false;
      }
   }

   int z(int var1) {
      SpeedMineModule.y();
      ItemStack var5 = this.I().player.getInventory().getItem(var1);
      if (!this.I(var5)) {
         return 0;
      } else {
         int var6 = 0;

         for (long[] var8 : this.G) {
            if (var8[0] == var1) {
               var6++;
            }
         }

         return var5.getCount() - var6;
      }
   }

   int f() {
      SpeedMineModule.y();

      for (int var4 = 0; var4 < 9; var4++) {
         if (this.z(var4) > 0) {
            return var4;
         }
      }

      return this.L.v() ? this.g() : -1;
   }

   int g() {
      if (this.I().player.containerMenu != this.I().player.inventoryMenu) {
         return -1;
      } else {
         InventoryMenu var4 = this.I().player.inventoryMenu;

         for (int var5 = 9; var5 < 36; var5++) {
            if (this.I(var4.getSlot(var5).getItem())) {
               this.I().gameMode.handleContainerInput(var4.containerId, var5, 8, ContainerInput.SWAP, this.I().player);
               this.G.removeIf(FrameDupeModule::TTEeUPki);
               return this.z(8) > 0 ? 8 : -1;
            }
         }

         return -1;
      }
   }

   void X(ItemFrame var1, int var2) {
      SpeedMineModule.y();
      int var6 = this.I().player.getInventory().getSelectedSlot();
      this.I().player.getInventory().setSelectedSlot(var2);
      this.c();
      this.I().gameMode.interact(this.I().player, var1, new EntityHitResult(var1), InteractionHand.MAIN_HAND);
      this.C();
      this.I().player.getInventory().setSelectedSlot(var6);
      if (!this.I().player.hasInfiniteMaterials()) {
         this.G.addLast(new long[]{var2, System.currentTimeMillis(), this.I().player.getInventory().getItem(var2).getCount()});
      }

      this.o = false;
   }

   void F(ItemFrame var1) {
      this.c();
      this.I().gameMode.attack(this.I().player, var1);
      this.C();
      this.o = true;
   }

   boolean h() {
      BlockPos var4 = this.I().player.blockPosition();
      int var5 = this.B.c();
      double var6 = Double.MAX_VALUE;
      BlockPos var8 = null;
      SpeedMineModule.y();
      Direction var9 = null;

      for (BlockPos var11 : BlockPos.betweenClosed(var4.offset(-var5, -var5, -var5), var4.offset(var5, var5, var5))) {
         double var12 = var4.distSqr(var11);
         if (!(var12 > (double)var5 * var5) && !(var12 >= var6) && this.I().level.getBlockState(var11).isAir()) {
            for (Direction var17 : Direction.values()) {
               BlockPos var18 = var11.relative(var17);
               if (this.I().level.getBlockState(var18).isRedstoneConductor(this.I().level, var18)) {
                  var6 = var12;
                  var8 = var18;
                  var9 = var17.getOpposite();
                  break;
               }
            }
         }
      }

      if (var8 == null) {
         return false;
      } else {
         this.I = var8;
         this.f = var9;
         return true;
      }
   }

   void P() {
      SpeedMineModule.y();
      int var4 = this.j(new Item[]{Items.ITEM_FRAME, Items.GLOW_ITEM_FRAME});
      if (var4 != -1 && this.I != null && this.f != null) {
         int var5 = this.I().player.getInventory().getSelectedSlot();
         this.I().player.getInventory().setSelectedSlot(var4);
         this.c();
         this.I().gameMode.useItemOn(this.I().player, InteractionHand.MAIN_HAND, new BlockHitResult(Vec3.atCenterOf(this.I), this.f, this.I, false));
         this.C();
         this.I().player.getInventory().setSelectedSlot(var5);
      }
   }

   int j(Item[] var1) {
      SpeedMineModule.y();

      for (int var5 = 0; var5 < (int)-9153009481724985335L; var5++) {
         ItemStack var6 = this.I().player.getInventory().getItem(var5);

         for (Item var10 : var1) {
            if (var6.is(var10)) {
               return var5;
            }
         }
      }

      return -1;
   }

   void c() {
      this.I().getConnection().send(new Rot(this.I().player.getYRot(), 90.0F, this.I().player.onGround(), this.I().player.horizontalCollision));
   }

   void C() {
      this.I()
         .getConnection()
         .send(new Rot(this.I().player.getYRot(), this.I().player.getXRot(), this.I().player.onGround(), this.I().player.horizontalCollision));
   }

   @Override
   public void y(LevelRenderContext var1) {
      if (this.d.v() && this.I != null && this.f != null && this.D > 0) {
         ColorSetting var5 = this.o ? this.u : this.c;
         EspRenderer.S(var1, new EspBox(this.n(), var5.X(), var5.X()), (EspShape)this.A.U());
      }
   }

   AABB n() {
      double var1 = this.I.getX();
      double var3 = this.I.getY();
      double var5 = this.I.getZ();

      return switch (FrameDupeSwitchMap.c[this.f.ordinal()]) {
         case 1, 2 -> new AABB(var1 + 0.1, var3, var5 + 0.1, var1 + 0.9, var3 + 0.05, var5 + 0.9);
         case 3 -> new AABB(var1 + 0.1, var3, var5, var1 + 0.9, var3 + 0.9, var5 + 0.05);
         case 4 -> new AABB(var1 + 0.1, var3, var5 + 0.95, var1 + 0.9, var3 + 0.9, var5 + 1.0);
         case 5 -> new AABB(var1, var3, var5 + 0.1, var1 + 0.05, var3 + 0.9, var5 + 0.9);
         case 6 -> new AABB(var1 + 0.95, var3, var5 + 0.1, var1 + 1.0, var3 + 0.9, var5 + 0.9);
         default -> throw new MatchException(null, null);
      };
   }

   final Minecraft I() {
      return K;
   }

   static {
      long var11 = a ^ 32427366057137L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var19 = new long[115];
      int var16 = 0;
      String var17 = "î\u0095ç\u0007\rß^ã¯wëe(³bØ.Û\u009eVYÌ\u0012*\u008f\u0017T¨[zQy}ó«\u008b§¼=vØn\u0081\n\u0082AÇ\u008f\u0013b`¾~-\u008fÑ}ÿ¬?ð.;#õ\u0003´dâ#ÍE\u001b\u0089\r¨]3ù:à\u0010·½þ&ê\u0097\u0096Ü°ª\u009aDï\u0018\u0005¡uÐq E§\u0084Øk\u009bs\u0001Þä\u0096\u0006;ub\u001bVä\u0083\u0080»{eÄVï\u0093$Æ@\u008cSTÎ9\u008a4/noòN\u001c-:â\u0004\u008d\u0091,ÅM¶Øo¿\u0092$r\u008d\u001b* x³M\u009f²\u0011\u0080\u00adýÏ\u000fKÕÐÃ\u0089#]\u000b#Dî\u0010úV0Ò(\tà\u0087êüL¡B:1\u0006ù\u00000z7[\u0014_u2\u0017pTÎ&àx/-ûõþ2\u000f©\u008d\nêÜ\tej\u0003`-e\u0092|\u001aÉßë_nvÙûw\u001d\u000bJI¤¯2-\u008eÔ»óÖ*\u001b\u0015û\u0083Ñ°Áqïµ\u001fYÕ½v\u0090\u001d×\u0098id&\u0093¼ùÀ\u0097ç\u000eþÕXå\u0000Ac%`\u0017\u008cvñ\u0094X¬\u0089\tÿÒó;?H\f\u001eÏs¯¯¨ \u009cLEQ\u0001g¶\u0080YûwtBÄu½á\u009dóCÚå®Õ\u007f{ë\u0088§\u0081\u00ad\u001aJDë\u008a©Út\u000f%!OÂ\u001c\u0019ê(¯ÞÁÖ\b\u0097vc\\S\u0013FQ¨í\u0089¶Õ«X¹RJdÍ\u008d^Ã±9â3X'Ö¨¼Ä+¯Ë\u007f \u0097TZJ\u008aÿv¡P'\u0096®Ü[z\u0087AüòvkI,U\u009e±$ÿÇ+Aü\u001c\u000fÔ5\u0081Q\u0096Ë°Èo¾\u0019±\u0082\u000e \u009dAÈ²(\u0092ohö -à'Ò\u0098\u0002\u0014ú\u0089¢\u000eéb\u0081\u009eJ1\u001cÆÎÿÏÃ9\u001b[î\u009eR|+c\u0080\u00863ÍN/\u008f.ñpg\u008f|\u007f0\u0015Ò±¼\u007fñ\u0010k\nP\u0010\u001eáR\u001a\u008bôA+¯\u009f\u0090Ó\u00071\u000bVÅÈ\u000f\u001d¨W\u001doêy±\u0018\u0099X\u0084\u0002\u0097¼Ö\u001cØ¿m ó'\u0011°2×(è7×\u00adä)qÄ+ä~÷\u008bS\u0081\u0090éÔ\u0098éA{eÛX\u0084¨±\u0017ÁXb¨o\u0003DU2\u0096\u008c6Ñ¯ÉB\u0010«MÅ/\u0007\u009cËÁh/\u0087RÎ\u0099È¶¸/¦SBi6\u009cps\u0012\u000ez\t\u008b\fãæQµ\u001bÔkþ\u0088LýØ\rº=ü\u001e£\u001bc2¡ï`¤[¨&/õ³LC)Ò¼\u008crÎÑ\u009fRU\u009e`\u0080Æ\u0099\u00ad\u0099\u0002b¥xP£¢D[ì¶=\u008f:VÔGÉ×\u0004þke¾Å\u0092°ÿ\u008cpn°ôÚh¡RO?ñÞKå¤\u0006èß´{hRN½\u0084£àë\u001b!eµ\u0092F;:¡\b&$Æ7_\u008b\u0091ÎâDq-Ëå·1W\u001b° ÅnÅL\tÊ\u000fWÊûGìD¿o\u000b¨\u009bæé:\u0016½A¿\u009fðû\u0013\u008cY[\"¿Åå¿Õq\u000bJ)^8+\u0084ç\u0098\u0095\"pMMuü/+|NÐ\u0091\u0091¹«*eDtñbv¨êÃ\u008cõaqÀ\u0080´â·éeè\u000b\u009d\u001c¼¸ü[\u008f\\º\u001db0\u0012½\u000f&`\u008e\u00974";
      int var18 = "î\u0095ç\u0007\rß^ã¯wëe(³bØ.Û\u009eVYÌ\u0012*\u008f\u0017T¨[zQy}ó«\u008b§¼=vØn\u0081\n\u0082AÇ\u008f\u0013b`¾~-\u008fÑ}ÿ¬?ð.;#õ\u0003´dâ#ÍE\u001b\u0089\r¨]3ù:à\u0010·½þ&ê\u0097\u0096Ü°ª\u009aDï\u0018\u0005¡uÐq E§\u0084Øk\u009bs\u0001Þä\u0096\u0006;ub\u001bVä\u0083\u0080»{eÄVï\u0093$Æ@\u008cSTÎ9\u008a4/noòN\u001c-:â\u0004\u008d\u0091,ÅM¶Øo¿\u0092$r\u008d\u001b* x³M\u009f²\u0011\u0080\u00adýÏ\u000fKÕÐÃ\u0089#]\u000b#Dî\u0010úV0Ò(\tà\u0087êüL¡B:1\u0006ù\u00000z7[\u0014_u2\u0017pTÎ&àx/-ûõþ2\u000f©\u008d\nêÜ\tej\u0003`-e\u0092|\u001aÉßë_nvÙûw\u001d\u000bJI¤¯2-\u008eÔ»óÖ*\u001b\u0015û\u0083Ñ°Áqïµ\u001fYÕ½v\u0090\u001d×\u0098id&\u0093¼ùÀ\u0097ç\u000eþÕXå\u0000Ac%`\u0017\u008cvñ\u0094X¬\u0089\tÿÒó;?H\f\u001eÏs¯¯¨ \u009cLEQ\u0001g¶\u0080YûwtBÄu½á\u009dóCÚå®Õ\u007f{ë\u0088§\u0081\u00ad\u001aJDë\u008a©Út\u000f%!OÂ\u001c\u0019ê(¯ÞÁÖ\b\u0097vc\\S\u0013FQ¨í\u0089¶Õ«X¹RJdÍ\u008d^Ã±9â3X'Ö¨¼Ä+¯Ë\u007f \u0097TZJ\u008aÿv¡P'\u0096®Ü[z\u0087AüòvkI,U\u009e±$ÿÇ+Aü\u001c\u000fÔ5\u0081Q\u0096Ë°Èo¾\u0019±\u0082\u000e \u009dAÈ²(\u0092ohö -à'Ò\u0098\u0002\u0014ú\u0089¢\u000eéb\u0081\u009eJ1\u001cÆÎÿÏÃ9\u001b[î\u009eR|+c\u0080\u00863ÍN/\u008f.ñpg\u008f|\u007f0\u0015Ò±¼\u007fñ\u0010k\nP\u0010\u001eáR\u001a\u008bôA+¯\u009f\u0090Ó\u00071\u000bVÅÈ\u000f\u001d¨W\u001doêy±\u0018\u0099X\u0084\u0002\u0097¼Ö\u001cØ¿m ó'\u0011°2×(è7×\u00adä)qÄ+ä~÷\u008bS\u0081\u0090éÔ\u0098éA{eÛX\u0084¨±\u0017ÁXb¨o\u0003DU2\u0096\u008c6Ñ¯ÉB\u0010«MÅ/\u0007\u009cËÁh/\u0087RÎ\u0099È¶¸/¦SBi6\u009cps\u0012\u000ez\t\u008b\fãæQµ\u001bÔkþ\u0088LýØ\rº=ü\u001e£\u001bc2¡ï`¤[¨&/õ³LC)Ò¼\u008crÎÑ\u009fRU\u009e`\u0080Æ\u0099\u00ad\u0099\u0002b¥xP£¢D[ì¶=\u008f:VÔGÉ×\u0004þke¾Å\u0092°ÿ\u008cpn°ôÚh¡RO?ñÞKå¤\u0006èß´{hRN½\u0084£àë\u001b!eµ\u0092F;:¡\b&$Æ7_\u008b\u0091ÎâDq-Ëå·1W\u001b° ÅnÅL\tÊ\u000fWÊûGìD¿o\u000b¨\u009bæé:\u0016½A¿\u009fðû\u0013\u008cY[\"¿Åå¿Õq\u000bJ)^8+\u0084ç\u0098\u0095\"pMMuü/+|NÐ\u0091\u0091¹«*eDtñbv¨êÃ\u008cõaqÀ\u0080´â·éeè\u000b\u009d\u001c¼¸ü[\u008f\\º\u001db0\u0012½\u000f&`\u008e\u00974"
         .length();
      byte var15 = 0;

      label41:
      while (true) {
         int var10001 = var15;
         var15 += 8;
         byte[] var20 = var17.substring(var10001, var15).getBytes("ISO-8859-1");
         long[] var25 = var19;
         var10001 = var16++;
         long var31 = (var20[0] & 255L) << 56
            | (var20[1] & 255L) << 48
            | (var20[2] & 255L) << 40
            | (var20[3] & 255L) << 32
            | (var20[4] & 255L) << 24
            | (var20[5] & 255L) << 16
            | (var20[6] & 255L) << 8
            | var20[7] & 255L;
         byte var34 = -1;

         while (true) {
            long var21 = var31;
            byte[] var23 = var13.doFinal(
               new byte[]{
                  (byte)(var21 >>> 56),
                  (byte)(var21 >>> 48),
                  (byte)(var21 >>> 40),
                  (byte)(var21 >>> 32),
                  (byte)(var21 >>> 24),
                  (byte)(var21 >>> 16),
                  (byte)(var21 >>> 8),
                  (byte)var21
               }
            );
            long var38 = (var23[0] & 255L) << 56
               | (var23[1] & 255L) << 48
               | (var23[2] & 255L) << 40
               | (var23[3] & 255L) << 32
               | (var23[4] & 255L) << 24
               | (var23[5] & 255L) << 16
               | (var23[6] & 255L) << 8
               | var23[7] & 255L;
            switch (var34) {
               case 0:
                  var25[var10001] = var38;
                  if (var15 >= var18) {
                     b = var19;
                     e = new Integer[115];
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[2];
                     int var4 = 0;
                     String var5 = "ês«¼¯ÓCDàåØ\u008aOUR5";
                     int var6 = "ês«¼¯ÓCDàåØ\u008aOUR5".length();
                     byte var3 = 0;

                     do {
                        int var29 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var29, var3).getBytes("ISO-8859-1");
                        var29 = var4++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte[] var10 = var1.doFinal(
                           new byte[]{
                              (byte)(var8 >>> 56),
                              (byte)(var8 >>> 48),
                              (byte)(var8 >>> 40),
                              (byte)(var8 >>> 32),
                              (byte)(var8 >>> 24),
                              (byte)(var8 >>> 16),
                              (byte)(var8 >>> 8),
                              (byte)var8
                           }
                        );
                        var38 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var37 = -1;
                        var0[var29] = var38;
                     } while (var3 < var6);

                     M = var0[1];
                     E = var0[0];
                     return;
                  }
                  break;
               default:
                  var25[var10001] = var38;
                  if (var15 < var18) {
                     continue label41;
                  }

                  var17 = "»\u001b\u009c\"\u0003+\u0082qÈòkÒJjqè";
                  var18 = "»\u001b\u009c\"\u0003+\u0082qÈòkÒJjqè".length();
                  var15 = 0;
            }

            byte var28 = var15;
            var15 += 8;
            var20 = var17.substring(var28, var15).getBytes("ISO-8859-1");
            var25 = var19;
            var10001 = var16++;
            var31 = (var20[0] & 255L) << 56
               | (var20[1] & 255L) << 48
               | (var20[2] & 255L) << 40
               | (var20[3] & 255L) << 32
               | (var20[4] & 255L) << 24
               | (var20[5] & 255L) << 16
               | (var20[6] & 255L) << 8
               | var20[7] & 255L;
            var34 = 0;
         }
      }
   }

   static boolean KmTmzyzF(FrameDupeModule var0, double var1, ItemFrame var3) {
      return var3.isAlive() && var0.I().player.distanceTo(var3) <= var1;
   }

   static boolean QYqoufzt(long var0, long var2, FrameDupeModule var4, long[] var5) {
      return var0 - var5[1] > var2 || var4.I().player.getInventory().getItem((int)var5[0]).getCount() < var5[2];
   }

   static boolean TTEeUPki(long[] var0) {
      return var0[0] == 8L;
   }
}
