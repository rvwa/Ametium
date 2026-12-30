package com.ametium;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class KeyNames {
   public static final int j = -1;

   KeyNames() {
   }

   public static int O(int var0) {
      return -100 - var0;
   }

   public static boolean b(int var0) {
      return var0 <= -100;
   }

   public static int d(int var0) {
      return -100 - var0;
   }

   public static boolean m(int var0) {
      if (var0 == -1) {
         return false;
      } else {
         Window var4 = Minecraft.getInstance().getWindow();
         return b(var0) ? GLFW.glfwGetMouseButton(var4.handle(), d(var0)) == 1 : InputConstants.isKeyDown(var4, var0);
      }
   }

   public static String O(int var0) {
      if (var0 == -1) {
         return "None";
      } else if (b(var0)) {
         return switch (d(var0)) {
            case 0 -> "LMB";
            case 1 -> "RMB";
            case 2 -> "MMB";
            default -> "Mouse " + (d(var0) + 1);
         };
      } else {
         return switch (var0) {
            case 32 -> "Space";
            case 257 -> "Enter";
            case 258 -> "Tab";
            case 259 -> "Back";
            case 260 -> "Ins";
            case 261 -> "Del";
            case 262 -> "Right";
            case 263 -> "Left";
            case 264 -> "Down";
            case 265 -> "Up";
            case 266 -> "PgUp";
            case 267 -> "PgDown";
            case 268 -> "Home";
            case 269 -> "End";
            case 280 -> "Caps";
            case 340 -> "LShift";
            case 341 -> "LCtrl";
            case 342 -> "LAlt";
            case 344 -> "RShift";
            case 345 -> "RCtrl";
            case 346 -> "RAlt";
            default -> {
               if (var0 >= 290 && var0 <= 314) {
                  yield "F" + (var0 - 290 + 1);
               } else {
                  String var4 = GLFW.glfwGetKeyName(var0, 0);
                  yield var4 != null ? var4.toUpperCase() : "Key " + var0;
               }
            }
         };
      }
   }
}
