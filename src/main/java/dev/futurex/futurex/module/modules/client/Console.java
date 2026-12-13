package dev.futurex.futurex.module.modules.client;

import dev.futurex.futurex.gui.main.WindowScreen;
import dev.futurex.futurex.managers.ScreenManager;
import dev.futurex.futurex.module.Module;

public class Console extends Module {
   WindowScreen windowScreen = new WindowScreen();

   public Console() {
      super("Console", Module.Category.CLIENT, "Opens the console window");
      this.getKeybind().func_151462_b(39);
   }

   @Override
   public void onEnable() {
      if (!this.nullCheck()) {
         super.onEnable();
         ScreenManager.setScreen(this.windowScreen);
      }
   }

   @Override
   public void onUpdate() {
      if (this.nullCheck()) {
         this.disable();
      }
   }
}
