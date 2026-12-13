package dev.futurex.futurex.module.modules.misc;

import dev.futurex.futurex.managers.TickManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.slider.Slider;

public class Timer extends Module {
   public static Slider ticks = new Slider("Ticks", 0.1, 4.0, 20.0, 1);
   public static Checkbox sync = new Checkbox("TPS Sync", false);

   public Timer() {
      super("Timer", Module.Category.MISC, "Modifies client-side ticks");
   }

   @Override
   public void setup() {
      this.addSetting(ticks);
      this.addSetting(sync);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         mc.field_71428_T.field_194149_e = sync.getValue() ? 50.0F / (TickManager.getTPS() / 20.0F) : (float)(50.0 / ticks.getValue());
      }
   }

   @Override
   public String getHUDData() {
      return " " + ticks.getValue();
   }
}
