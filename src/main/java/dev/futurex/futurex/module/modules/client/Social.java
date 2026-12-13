package dev.futurex.futurex.module.modules.client;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;

public class Social extends Module {
   public static Checkbox friends = new Checkbox("Friends", true);
   public static Checkbox enemies = new Checkbox("Enemies", true);

   public Social() {
      super("Social", Module.Category.CLIENT, "Allows social system to function");
      this.enable();
      this.setDrawn(false);
   }

   @Override
   public void setup() {
      this.addSetting(friends);
      this.addSetting(enemies);
   }
}
