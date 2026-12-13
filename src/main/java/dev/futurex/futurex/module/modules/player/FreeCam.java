package dev.futurex.futurex.module.modules.player;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.slider.Slider;

public class FreeCam extends Module {
   public static Slider speed = new Slider("Speed", 0.0, 0.5, 3.0, 1);
   public static Checkbox playerModel = new Checkbox("Player Model", true);
   public static Checkbox cancelPackets = new Checkbox("Cancel Packets", true);
   public static Checkbox noClip = new Checkbox("NoClip", true);

   public FreeCam() {
      super("FreeCam", Module.Category.PLAYER, "Allows you to fly out of your body");
   }

   @Override
   public void setup() {
      this.addSetting(speed);
      this.addSetting(playerModel);
      this.addSetting(cancelPackets);
      this.addSetting(noClip);
   }
}
