package com.ametium;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;

public class VclipCommand extends Command {
   private static int[] d;

   public VclipCommand() {
      super("vclip", "Lets you clip through blocks vertically.", new String[0]);
   }

   @Override
   public void q(LiteralArgumentBuilder var1) {
      var1.then(x("blocks", DoubleArgumentType.doubleArg()).executes(VclipCommand::HePOYhVp));
   }

   private static int HePOYhVp(CommandContext var0) throws CommandSyntaxException {
      int[] var3 = Z();
      double var4 = DoubleArgumentType.getDouble(var0, "blocks");
      if (S.player != null && S.player.connection != null) {
         int var6 = (int)Math.ceil(Math.abs(var4 / 10.0));
         if (var6 > 20) {
            var6 = 1;
         }

         if (S.player.isPassenger() && S.player.getVehicle() != null) {
            for (int var8 = 0; var8 < var6 - 1; var8++) {
               S.player.connection.send(ServerboundMoveVehiclePacket.fromEntity(S.player.getVehicle()));
            }

            S.player.getVehicle().setPos(S.player.getVehicle().getX(), S.player.getVehicle().getY() + var4, S.player.getVehicle().getZ());
            S.player.connection.send(ServerboundMoveVehiclePacket.fromEntity(S.player.getVehicle()));
         } else {
            for (int var7 = 0; var7 < var6 - 1; var7++) {
               S.player.connection.send(new StatusOnly(true, S.player.horizontalCollision));
            }

            S.player.connection.send(new Pos(S.player.getX(), S.player.getY() + var4, S.player.getZ(), true, S.player.horizontalCollision));
            S.player.setPos(S.player.getX(), S.player.getY() + var4, S.player.getZ());
         }

         return 1;
      } else {
         ChatMessages.k("Not in a world.");
         return 0;
      }
   }

   public static int[] Z() {
      return d;
   }
}
