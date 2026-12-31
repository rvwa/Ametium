package com.ametium;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.minecraft.client.Minecraft;

public abstract class Command {
   protected static final Minecraft S = Minecraft.getInstance();
   private final String g;
   private final String b;
   private final String[] h;
   private static int[] d;

   protected Command(String var1, String var2, String[] var3) {
      this.g = var1;
      this.b = var2;
      this.h = var3;
   }

   public abstract void q(LiteralArgumentBuilder var1);

   public String W() {
      return this.g;
   }

   public String n() {
      return this.b;
   }

   public String[] e() {
      return this.h;
   }

   protected static LiteralArgumentBuilder H(String var0) {
      return LiteralArgumentBuilder.literal(var0);
   }

   protected static RequiredArgumentBuilder x(String var0, ArgumentType var1) {
      return RequiredArgumentBuilder.argument(var0, var1);
   }

   public static int[] Z() {
      return d;
   }
}
