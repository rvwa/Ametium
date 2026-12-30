package com.ametium;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;

public class GameInfo {
   private static final Minecraft A = Minecraft.getInstance();

   static boolean D() {
      return A.player != null && A.level != null;
   }

   static int U() {
      return D() ? PlayerInfoUtil.t(A.player) : 0;
   }

   static double S() {
      return D() ? A.player.getDeltaMovement().horizontalDistance() * 20.0 : 0.0;
   }

   static String F() {
      return A.getCurrentServer() != null ? A.getCurrentServer().ip : "Singleplayer";
   }

   static String i() {
      return A.player != null ? A.player.getName().getString() : A.getUser().getName();
   }

   static String q() {
      return !D() ? "Plains" : A.level.getBiome(A.player.blockPosition()).unwrapKey().map(GameInfo::QBtjvJoX).orElse("-");
   }

   static float P() {
      return D() ? A.player.getYRot() : 0.0F;
   }

   static float n() {
      return D() ? A.player.getXRot() : 0.0F;
   }

   static float s() {
      return D() ? A.player.getHealth() : 20.0F;
   }

   static float p() {
      return D() ? A.player.getAbsorptionAmount() : 0.0F;
   }

   static long g() {
      Runtime var2 = Runtime.getRuntime();
      return var2.totalMemory() - var2.freeMemory() >> 20;
   }

   private static int Y(float var0) {
      return Math.floorMod(Math.round(Mth.wrapDegrees(var0) / 90.0F), 4);
   }

   static String E(float var0) {
      return switch (Y(var0)) {
         case 0 -> "South [+Z]";
         case 1 -> "West [-X]";
         case 2 -> "North [-Z]";
         default -> "East [+X]";
      };
   }

   static String f(float var0) {
      return switch (Y(var0)) {
         case 0 -> "S";
         case 1 -> "W";
         case 2 -> "N";
         default -> "E";
      };
   }

   private static String QBtjvJoX(ResourceKey var0) {
      String var3 = var0.identifier().getPath().replace('_', ' ');
      return Character.toUpperCase(var3.charAt(0)) + var3.substring(1);
   }
}
