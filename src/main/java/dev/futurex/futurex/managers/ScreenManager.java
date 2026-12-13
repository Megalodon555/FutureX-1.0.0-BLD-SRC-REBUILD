package dev.futurex.futurex.managers;

import dev.futurex.futurex.gui.main.GUIScreen;
import dev.futurex.futurex.gui.main.HUDScreen;
import dev.futurex.futurex.gui.main.WindowScreen;
import dev.futurex.futurex.mixin.MixinInterface;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ResourceLocation;

public class ScreenManager implements MixinInterface {
   public static ScreenManager.Screen screen = ScreenManager.Screen.Click;

   public static void setScreen(GuiScreen guiScreen) {
      mc.func_147108_a(guiScreen);
      if (guiScreen instanceof GUIScreen) {
         screen = ScreenManager.Screen.Click;
      } else if (guiScreen instanceof HUDScreen) {
         screen = ScreenManager.Screen.Hud;
      } else if (guiScreen instanceof WindowScreen) {
         screen = ScreenManager.Screen.Console;
      }

      mc.field_71460_t.func_175069_a(new ResourceLocation("shaders/post/blur.json"));
   }

   public static enum Screen {
      Click,
      Hud,
      Console;
   }
}
