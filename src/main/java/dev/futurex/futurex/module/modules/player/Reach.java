package dev.futurex.futurex.module.modules.player;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.slider.Slider;

public class Reach extends Module {
   public static Slider distance = new Slider("Distance", 0.0, 6.0, 10.0, 1);

   public Reach() {
      super("Reach", Module.Category.PLAYER, "Increases players reach distance");
   }

   @Override
   public void setup() {
      this.addSetting(distance);
   }

   @Override
   public String getHUDData() {
      return " " + distance.getValue();
   }
}
