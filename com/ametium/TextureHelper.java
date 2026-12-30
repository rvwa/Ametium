package com.ametium;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import java.awt.image.BufferedImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

public class TextureHelper {
   private static final Object[] b;
   private static final String[] c;

   public static DynamicTexture x(Identifier var0, int var1, int var2, PixelFunction var3) {
      NativeImage var7 = new NativeImage(Format.RGBA, var1, var2, false);
      EspShape.f();

      for (int var8 = 0; var8 < var2; var8++) {
         for (int var9 = 0; var9 < var1; var9++) {
            var7.setPixel(var9, var8, var3.m(var9, var8));
         }
      }

      DynamicTexture var10 = new DynamicTexture(var0::toString, var7);
      Minecraft.getInstance().getTextureManager().register(var0, var10);
      return var10;
   }

   public static void f(Identifier var0, BufferedImage var1) {
      x(var0, var1.getWidth(), var1.getHeight(), var1::getRGB);
   }

   public static void n(Identifier var0) {
      Minecraft.getInstance().getTextureManager().release(var0);
   }

   static {
      a();
   }

   private static void a() {
      b[0] = "B46S)\u001dD/2\b%^x.";
      b[1] = "I\u001d?\u0003$oB\u0012.LGbW\u001f!'r`F\f=\u000bem";
      b[2] = "qY}\u0002;\u0001wByY7BKr";
      b[3] = "\u0000oXWMvuOSX\\9\bW@_Up`";
      b[4] = void.class;
      c[4] = "java/lang/Void";
      b[5] = "^\u001fD9dZ+?O6u\u0015V'\\1|\\>";
      b[6] = "Axp\u001fDlGctDH/O`";
      b[7] = "o\u000b3\u000b`{\u001a+8\u0004q4g3+\u0003x}\u000f";
      b[8] = "/D\n.,O$K\u001baMA/@\u001f;";
      b[9] = "\u0011p\t-\u007f\u0004\u001a\"_]'gM(_:s\u0000L~\u00074N^E~_`)_\u0013&Q]";
      b[10] = "^\u0012G\u0006%O\u0002N\u0016\u0002O\u001fd\u0015D\u00054\u0016\u0014D\u0016F(q";
      b[11] = "q%H*\u0012\rv+U'\"#Mv\r<Y\u000e='_\u007fEi";
      b[12] = "\u0015h\u0004-\u001fBI4U)u\u001a/o\u0007.\u000e\u001b_>Um\u0012|\u0014;_mE\u0006I*Piu";
   }
}
