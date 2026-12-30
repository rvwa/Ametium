package com.ametium.mixin;

import com.ametium.AutoReconnectModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.TransferState;
import net.minecraft.client.multiplayer.ServerData.Type;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ConnectScreen.class})
public class ConnectScreenMixin {
   @Inject(
      method = {"connect"},
      at = {@At("HEAD")}
   )
   private void mx0(Minecraft var1, ServerAddress var2, ServerData var3, TransferState var4, CallbackInfo var5) {
      AutoReconnectModule.A(var3 != null ? var3 : new ServerData("Ametium", var2.getHost(), Type.OTHER));
   }
}
