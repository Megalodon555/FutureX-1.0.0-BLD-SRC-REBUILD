package dev.futurex.futurex.module.modules.client;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;

public class ClientFont extends Module {
   public static Mode family = new Mode("Family", "Lato", "Ubuntu", "Verdana", "Comfortaa", "Comic Sans");
   public static Slider scale = new Slider("Scale", 0.0, 40.0, 60.0, 1);
   public static Checkbox shadow = new Checkbox("Shadow", true);
   public static Checkbox override = new Checkbox("Override Vanilla", true);

   public ClientFont() {
      super("Font", Module.Category.CLIENT, "Allows you to customize the client font");
      this.setDrawn(false);
   }

   @Override
   public void setup() {
      this.addSetting(family);
      this.addSetting(scale);
      this.addSetting(shadow);
      this.addSetting(override);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         scale.setValue(scale.getValue());
      }
   }
}
