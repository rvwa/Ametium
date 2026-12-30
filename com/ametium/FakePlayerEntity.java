package com.ametium;

import com.mojang.authlib.GameProfile;
import java.util.Objects;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.entity.Entity;

public class FakePlayerEntity extends RemotePlayer {
   final FakePlayerModule E;

   FakePlayerEntity(FakePlayerModule var1, ClientLevel var2, GameProfile var3) {
      Objects.requireNonNull(var1);
      this.E = var1;
      super(var2, var3);
   }

   public boolean skipAttackInteraction(Entity var1) {
      if (this.E.Y == this && var1 == Module.K.player) {
         this.E.B();
      }

      return true;
   }
}
