package dev.futurex.futurex.module.modules.client;

import dev.futurex.futurex.gui.main.HUDScreen;
import dev.futurex.futurex.managers.ScreenManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import net.minecraftforge.client.event.RenderGameOverlayEvent.Text;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class HUD extends Module {
   public static Checkbox allowOverflow = new Checkbox("Allow Overflow", false);
   public static Checkbox colorSync = new Checkbox("Color Sync", true);
   HUDScreen hudEditor = new HUDScreen();

   public HUD() {
      super("HUD", Module.Category.CLIENT, "The in-game hud editor");
      this.getKeybind().func_151462_b(52);
   }

   @Override
   public void setup() {
      this.addSetting(allowOverflow);
      this.addSetting(colorSync);
   }

   @Override
   public void onEnable() {
      if (!this.nullCheck()) {
         super.onEnable();
         ScreenManager.setScreen(this.hudEditor);
      }
   }

   @SubscribeEvent
   public void onRender(Text event) {
   }
}
