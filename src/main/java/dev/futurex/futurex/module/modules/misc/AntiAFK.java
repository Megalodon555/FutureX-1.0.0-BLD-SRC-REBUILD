package dev.futurex.futurex.module.modules.misc;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.slider.Slider;

public class AntiAFK extends Module {
   public static Slider delay = new Slider("Delay", 0.0, 50.0, 100.0, 0);
   public static Checkbox jump = new Checkbox("Jump", true);
   public static Checkbox chat = new Checkbox("Chat", false);
   dev.futurex.futurex.util.world.Timer afkTimer = new dev.futurex.futurex.util.world.Timer();

   public AntiAFK() {
      super("AntiAFK", Module.Category.MISC, "Prevents you from getting kicked for being AFK");
   }

   @Override
   public void setup() {
      this.addSetting(delay);
      this.addSetting(jump);
      this.addSetting(chat);
   }

   @Override
   public void onUpdate() {
      if (this.afkTimer.passed((long)delay.getValue(), dev.futurex.futurex.util.world.Timer.Format.Ticks)) {
         if (jump.getValue()) {
            mc.field_71439_g.func_70664_aZ();
         }

         if (chat.getValue()) {
            mc.field_71439_g.func_71165_d("!kd");
         }
      }
   }
}
