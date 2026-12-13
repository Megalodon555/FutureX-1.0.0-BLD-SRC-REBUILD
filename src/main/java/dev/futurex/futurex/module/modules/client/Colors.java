package dev.futurex.futurex.module.modules.client;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.slider.SubSlider;
import java.awt.Color;

public class Colors extends Module {
   public static Checkbox rainbow = new Checkbox("Rainbow", true);
   public static SubSlider saturation = new SubSlider(rainbow, "Saturation", 0.0, 0.8, 1.0, 2);
   public static SubSlider brightness = new SubSlider(rainbow, "Brightness", 0.0, 0.8, 1.0, 2);
   public static SubSlider difference = new SubSlider(rainbow, "Difference", 1.0, 30.0, 100.0, 0);
   public static SubSlider speed = new SubSlider(rainbow, "Speed", 1.0, 30.0, 100.0, 0);
   public static Checkbox clientColor = new Checkbox("Color", true);
   public static ColorPicker clientPicker = new ColorPicker(clientColor, "Color Picker", new Color(175, 32, 32, 250));

   public Colors() {
      super("Colors", Module.Category.CLIENT, "The client-wide color scheme.");
      this.enable();
      this.setDrawn(false);
   }

   @Override
   public void setup() {
      this.addSetting(rainbow);
      this.addSetting(clientColor);
   }

   @Override
   public void onDisable() {
      this.enable();
   }
}
