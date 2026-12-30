package com.ametium.mixin;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.prediction.PredictiveAction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({MultiPlayerGameMode.class})
public interface MultiPlayerGameModeAccessor {
   @Invoker("ensureHasSentCarriedItem")
   void invokeEnsureHasSentCarriedItem();

   @Invoker("startPrediction")
   void invokeStartPrediction(ClientLevel var1, PredictiveAction var2);
}
