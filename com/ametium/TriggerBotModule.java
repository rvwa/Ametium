package com.ametium;

import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

public class TriggerBotModule extends Module {
   final EnumSetting y = (EnumSetting)this.e(new EnumSetting("Page", TriggerBotPage.General).c());
   final NumberSetting o = (NumberSetting)this.e(NumberSetting.l("Range", 6.0, 0.0, 6.0));
   final BooleanSetting z = (BooleanSetting)this.e(new BooleanSetting("Custom Delay", false));
   final NumberSetting R = (NumberSetting)this.e(NumberSetting.X("Delay", 10, 0, 20));
   final RegistryListSetting t = (RegistryListSetting)this.e(RegistryListSetting.D("Targets", new EntityType[]{EntityTypes.PLAYER}));
   final BooleanSetting X = (BooleanSetting)this.e(new BooleanSetting("Ignore Bots", true));
   final BooleanSetting T = (BooleanSetting)this.e(new BooleanSetting("Ignore Invisibles", false));
   final BooleanSetting h = (BooleanSetting)this.e(new BooleanSetting("Ignore Friends", true));
   final BooleanSetting p = (BooleanSetting)this.e(new BooleanSetting("Render", true));
   final ColorSetting V = (ColorSetting)this.e(new ColorSetting("Side Color", 173670550));
   final ColorSetting F = (ColorSetting)this.e(new ColorSetting("Line Color", -10878826));
   LivingEntity c;
   int C;

   public TriggerBotModule() {
      super("TriggerBot", Category.COMBAT);
      this.o.m(c(this.y, TriggerBotPage.General));
      this.z.m(c(this.y, TriggerBotPage.General));
      this.R.m(this::HejuaewU);
      this.t.m(c(this.y, TriggerBotPage.Targets));
      this.X.m(c(this.y, TriggerBotPage.Targets));
      this.T.m(c(this.y, TriggerBotPage.Targets));
      this.h.m(c(this.y, TriggerBotPage.Targets));
      this.p.m(c(this.y, TriggerBotPage.Render));
      this.V.m(c(this.y, TriggerBotPage.Render));
      this.F.m(c(this.y, TriggerBotPage.Render));
   }

   @Override
   protected void o() {
      this.c = null;
      this.C = 0;
   }

   @Override
   public void e() {
      if (this.c().options.keyAttack.isDown()) {
         this.c = null;
         this.C = 0;
      } else {
         this.c = this.w();
         if (this.c == null) {
            this.C = 0;
         } else {
            if (this.z.v()) {
               if (this.C > 0) {
                  this.C--;
                  return;
               }
            } else if (this.c().player.getAttackStrengthScale(0.0F) < 1.0F) {
               return;
            }

            this.c().gameMode.attack(this.c().player, this.c);
            this.c().player.swing(InteractionHand.MAIN_HAND);
            if (this.z.v()) {
               this.C = this.R.c();
            }
         }
      }
   }

   LivingEntity w() {
      SpeedMineModule.y();
      return this.c().crosshairPickEntity instanceof LivingEntity var4 && this.h(var4) && this.c().player.distanceTo(var4) <= this.o.U() ? var4 : null;
   }

   boolean h(LivingEntity var1) {
      if (var1.isAlive() && var1 != this.c().player) {
         if (!this.t.A(var1.getType())) {
            return false;
         } else if (this.T.v() && var1.isInvisible()) {
            return false;
         } else {
            return this.h.v() && FriendManager.B(var1) ? false : !(this.X.v() && var1 instanceof Player var5) || !PlayerInfoUtil.h(var5);
         }
      } else {
         return false;
      }
   }

   @Override
   public void y(LevelRenderContext var1) {
      if (this.p.v() && !this.c().options.keyAttack.isDown()) {
         LivingEntity var5 = this.w();
         if (var5 != null) {
            float var6 = this.c().getDeltaTracker().getGameTimeDeltaPartialTick(false);
            AABB var7 = var5.getBoundingBox().move(var5.getPosition(var6).subtract(var5.position()));
            EspRenderer.S(var1, new EspBox(var7, this.V.X(), this.F.X()), EspShape.Both);
         }
      }
   }

   final Minecraft c() {
      return K;
   }

   private boolean HejuaewU() {
      return this.y.n(TriggerBotPage.General) && this.z.v();
   }
}
