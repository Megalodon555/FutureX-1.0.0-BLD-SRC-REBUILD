package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;

public class LongJump extends Module {
   public static Mode mode = new Mode("Mode", "Bypass", "Glide", "Deer");
   public static Slider speed = new Slider("Speed", 0.0, 4.0, 10.0, 0);
   public static Checkbox packet = new Checkbox("Packet", true);
   public static Checkbox knockback = new Checkbox("Knockback", true);

   public LongJump() {
      super("LongJump", Module.Category.MOVEMENT, "Increases player jump distance");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(speed);
      this.addSetting(packet);
      this.addSetting(knockback);
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
