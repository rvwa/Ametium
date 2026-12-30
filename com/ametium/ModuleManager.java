package com.ametium;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class ModuleManager {
   static final List x = new ArrayList();

   ModuleManager() {
   }

   public static void r() {
      s(new AimAssistModule());
      s(new AirPlaceModule());
      s(new AnchorMacroModule());
      s(new AntiHungerModule());
      s(new AntiLevitationModule());
      s(new AutoArmorModule());
      s(new AutoCrystalModule());
      s(new AutoEXPModule());
      s(new AutoLoginModule());
      s(new AutoMineModule());
      s(new AutoReconnectModule());
      s(new AutoRespawnModule());
      s(new AutoTotemModule());
      s(new BetterChatModule());
      s(new BlockESPModule());
      s(new BlockHighlightModule());
      s(new BoatNoclipModule());
      s(new ClickGuiModule());
      s(new ColorModule());
      s(new CriticalsModule());
      s(new CrystalMacroModule());
      s(new FakePlayerModule());
      s(new FastFallModule());
      s(new FastUseModule());
      s(new FlightModule());
      s(new FontModule());
      s(new FrameDupeModule());
      s(new FreecamModule());
      s(new FullBrightModule());
      s(new HUDModule());
      s(new InvenManagerModule());
      s(new InvenTweaksModule());
      s(new KillAuraModule());
      s(new MaceKillModule());
      s(new MultiTaskModule());
      s(new NametagsModule());
      s(new NoFallModule());
      s(new NoJumpDelayModule());
      s(new NoRenderModule());
      s(new NoSlowModule());
      s(new PhaseModule());
      s(new PortalGodModeModule());
      s(new ReachModule());
      s(new RPCModule());
      s(new ShadersModule());
      s(new SpeedModule());
      s(new SpeedMineModule());
      s(new SprintModule());
      s(new StepModule());
      s(new SurroundModule());
      s(new TimerModule());
      s(new TooltipsModule());
      s(new TriggerBotModule());
      s(new VelocityModule());
   }

   static void s(Module var0) {
      x.add(var0);
   }

   public static List P() {
      return x;
   }

   public static List E(Category var0) {
      return x.stream().filter(ModuleManager::gipqFlWX).toList();
   }

   public static Module O(Class var0) {
      SpeedMineModule.y();

      for (Module var5 : x) {
         if (var0.isInstance(var5)) {
            return (Module)var0.cast(var5);
         }
      }

      throw new IllegalArgumentException("Module not registered: " + var0.getSimpleName());
   }

   public static boolean z(Class var0) {
      return O(var0).u();
   }

   public static void C() {
      SpeedMineModule.y();

      for (Module var4 : x) {
         if (var4.u()) {
            X(var4, "tick", var4::e);
         }
      }
   }

   public static void r(LevelRenderContext var0) {
      WorldToScreen.J(var0);
      SpeedMineModule.y();

      for (Module var5 : x) {
         if (var5.u()) {
            X(var5, "world render", ModuleManager::VReYnrrB);
         }
      }
   }

   public static void E(GuiGraphicsExtractor var0, float var1) {
      SpeedMineModule.y();

      for (Module var6 : x) {
         if (var6.u()) {
            X(var6, "hud render", ModuleManager::ZObGPRSM);
         }
      }
   }

   public static void a() {
      SpeedMineModule.y();

      for (Module var4 : x) {
         X(var4, "disconnect", var4::h);
         if (!var4.w() && var4.u()) {
            X(var4, "disable", ModuleManager::sKtZgLIb);
         }
      }
   }

   public static void W(int var0) {
      SpeedMineModule.y();

      for (Module var5 : x) {
         if ((Integer)var5.I().U() == var0) {
            boolean var6 = var5.u();
            X(var5, "toggle", var5::V);
            if (var5.u() != var6) {
               ChatMessages.Y(var5);
            }
         }
      }
   }

   static void X(Module var0, String var1, Runnable var2) {
      try {
         var2.run();
      } catch (LinkageError | Exception var8) {
         Ametium.M.error("Module {} crashed during {}", new Object[]{var0.u(), var1, var8});

         try {
            var0.E(false);
         } catch (LinkageError | Exception var7) {
         }

         ChatMessages.k(var0.u() + " was disabled due to an error (" + var8.getClass().getSimpleName() + ")");
      }
   }

   static void VReYnrrB(Module var0, LevelRenderContext var1) {
      var0.y(var1);
   }

   static boolean gipqFlWX(Category var0, Module var1) {
      return var1.P() == var0;
   }

   static void ZObGPRSM(Module var0, GuiGraphicsExtractor var1, float var2) {
      var0.C(var1, var2);
   }

   static void sKtZgLIb(Module var0) {
      var0.E(false);
   }
}
