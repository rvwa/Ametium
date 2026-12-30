package com.ametium;

import com.ametium.mixin.ChatComponentAccessor;
import java.util.List;
import java.util.Locale;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.client.multiplayer.chat.GuiMessageSource;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;

public class BetterChatModule extends Module {
   final EnumSetting t = (EnumSetting)this.e(new EnumSetting("Page", BetterChatPage.General).c());
   final BooleanSetting V = (BooleanSetting)this.e(new BooleanSetting("Stack Spam", true));
   final NumberSetting f;
   final StringSetting[] l;
   final BooleanSetting a;
   final BooleanSetting N;
   final BooleanSetting L;
   String Q;
   int U;
   Component J;
   private static final String c = "Word ";

   public BetterChatModule() {
      super("BetterChat", Category.PLAYER);
      SpeedMineModule.y();
      this.f = (NumberSetting)this.e(NumberSetting.X("Word Amount", 1, 0, 20));
      this.l = new StringSetting[20];
      this.a = (BooleanSetting)this.e(new BooleanSetting("Deaths", false));
      this.N = (BooleanSetting)this.e(new BooleanSetting("Advancements", false));
      this.L = (BooleanSetting)this.e(new BooleanSetting("Joins", false));
      this.Q = "";
      this.V.m(c(this.t, BetterChatPage.General));
      this.f.m(c(this.t, BetterChatPage.Filter));

      for (int var4 = 0; var4 < 20; var4++) {
         this.l[var4] = (StringSetting)this.e(new StringSetting(c + (var4 + 1), "", 64));
         this.l[var4].m(this::PLFybzCf);
      }

      this.a.m(c(this.t, BetterChatPage.Hides));
      this.N.m(c(this.t, BetterChatPage.Hides));
      this.L.m(c(this.t, BetterChatPage.Hides));
   }

   @Override
   protected void o() {
      this.T();
   }

   @Override
   public void h() {
      this.T();
   }

   public Component s(ChatComponent var1, Component var2, GuiMessageSource var3) {
      String var6 = SpeedMineModule.y();
      if (var3 == GuiMessageSource.SYSTEM_CLIENT) {
         return var2;
      } else {
         String var7 = var2.getString();
         if (this.a(var7) || this.M(var2)) {
            return null;
         } else if (!this.V.v()) {
            return var2;
         } else {
            if (var7.equals(this.Q) && this.M(var1)) {
               this.U++;
               this.J = var2.copy().append(Component.literal(" (" + this.U + ")").withStyle(ChatFormatting.GRAY));
            } else {
               this.Q = var7;
               this.U = 1;
               this.J = var2;
            }

            return this.J;
         }
      }
   }

   boolean a(String var1) {
      SpeedMineModule.y();
      String var5 = var1.toLowerCase(Locale.ROOT);

      for (int var6 = 0; var6 < this.f.c(); var6++) {
         String var7 = ((String)this.l[var6].U()).trim().toLowerCase(Locale.ROOT);
         if (!var7.isEmpty() && var5.contains(var7)) {
            return true;
         }
      }

      return false;
   }

   boolean M(Component var1) {
      SpeedMineModule.y();
      if (!(var1.getContents() instanceof TranslatableContents var5)) {
         return false;
      } else {
         String var7 = var5.getKey();
         if (this.a.v() && var7.startsWith("death.")) {
            return true;
         } else {
            return this.N.v() && var7.startsWith("chat.type.advancement.")
               ? true
               : this.L.v() && (var7.startsWith("multiplayer.player.joined") || var7.equals("multiplayer.player.left"));
         }
      }
   }

   boolean M(ChatComponent var1) {
      ChatComponentAccessor var5 = (ChatComponentAccessor)var1;
      SpeedMineModule.y();
      List var6 = var5.getAllMessages();
      if (this.J != null && !var6.isEmpty() && ((GuiMessage)var6.getFirst()).content() == this.J) {
         var6.removeFirst();
         var5.invokeRefreshTrimmedMessages();
         return true;
      } else {
         return false;
      }
   }

   void T() {
      this.Q = "";
      this.U = 0;
      this.J = null;
   }

   private boolean PLFybzCf(int var1) {
      return this.t.n(BetterChatPage.Filter) && this.f.c() > var1;
   }
}
