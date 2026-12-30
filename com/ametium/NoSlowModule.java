package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class NoSlowModule extends Module {
   final EnumSetting f = (EnumSetting)this.e(new EnumSetting("Page", NoSlowPage.General).c());
   final BooleanSetting G = (BooleanSetting)this.e(new BooleanSetting("Items", true));
   final BooleanSetting Q = (BooleanSetting)this.e(new BooleanSetting("Strict", false));
   final BooleanSetting M = (BooleanSetting)this.e(new BooleanSetting("Sneaking", false));
   final BooleanSetting y = (BooleanSetting)this.e(new BooleanSetting("Hunger", false));
   final BooleanSetting W = (BooleanSetting)this.e(new BooleanSetting("Slowness", false));
   final BooleanSetting P = (BooleanSetting)this.e(new BooleanSetting("Cobwebs", true));
   final BooleanSetting F = (BooleanSetting)this.e(new BooleanSetting("Berry Bushes", true));
   final BooleanSetting m = (BooleanSetting)this.e(new BooleanSetting("Soul Sand", true));
   final BooleanSetting X = (BooleanSetting)this.e(new BooleanSetting("Honey", true));
   final BooleanSetting D = (BooleanSetting)this.e(new BooleanSetting("Slime", true));
   final BooleanSetting O = (BooleanSetting)this.e(new BooleanSetting("Water", false));

   public NoSlowModule() {
      super("NoSlow", Category.MOVEMENT);
      this.G.m(c(this.f, NoSlowPage.General));
      this.Q.m(this::FeJMhjSD);
      this.M.m(c(this.f, NoSlowPage.General));
      this.y.m(c(this.f, NoSlowPage.General));
      this.W.m(c(this.f, NoSlowPage.General));
      this.P.m(c(this.f, NoSlowPage.Blocks));
      this.F.m(c(this.f, NoSlowPage.Blocks));
      this.m.m(c(this.f, NoSlowPage.Blocks));
      this.X.m(c(this.f, NoSlowPage.Blocks));
      this.D.m(c(this.f, NoSlowPage.Blocks));
      this.O.m(c(this.f, NoSlowPage.Blocks));
   }

   @Override
   public void e() {
      if (this.G.v() && this.Q.v() && this.m().player.isUsingItem() && !this.m().player.onGround()) {
         this.m().getConnection().send(new ServerboundSetCarriedItemPacket(this.m().player.getInventory().getSelectedSlot()));
      }
   }

   boolean E(Entity var1) {
      return this.u() && var1 != null && var1 == this.m().player;
   }

   public boolean P() {
      return this.u() && this.G.v();
   }

   public boolean A() {
      return this.u() && this.M.v();
   }

   public boolean j() {
      return this.u() && this.y.v();
   }

   public boolean m(Entity var1) {
      return this.E(var1) && this.W.v();
   }

   public boolean n(Entity var1, BlockState var2) {
      if (!this.E(var1)) {
         return false;
      } else if (var2.is(Blocks.COBWEB)) {
         return this.P.v();
      } else {
         return var2.is(Blocks.SWEET_BERRY_BUSH) ? this.F.v() : false;
      }
   }

   public float A(Entity var1, Block var2, float var3) {
      if (!this.E(var1)) {
         return var3;
      } else if (var2 == Blocks.SOUL_SAND && this.m.v()) {
         return 1.0F;
      } else {
         return var2 == Blocks.HONEY_BLOCK && this.X.v() ? 1.0F : var3;
      }
   }

   public boolean W(Entity var1) {
      return this.E(var1) && this.D.v();
   }

   public float z(Entity var1, Block var2, float var3) {
      return var2 == Blocks.SLIME_BLOCK && this.W(var1) ? Blocks.STONE.getFriction() : var3;
   }

   public boolean I(Entity var1) {
      return this.E(var1) && this.O.v();
   }

   final Minecraft m() {
      return K;
   }

   private boolean FeJMhjSD() {
      return this.f.n(NoSlowPage.General) && this.G.v();
   }
}
