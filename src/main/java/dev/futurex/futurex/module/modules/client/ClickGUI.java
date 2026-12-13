package dev.futurex.futurex.module.modules.client;

import dev.futurex.futurex.gui.main.GUIScreen;
import dev.futurex.futurex.managers.ScreenManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.setting.slider.SubSlider;

public class ClickGUI extends Module {
   public static Checkbox animations = new Checkbox("Animations", true);
   public static SubSlider animationSpeed = new SubSlider(animations, "Animation Speed", 0.0, 300.0, 500.0, 0);
   public static Checkbox sounds = new Checkbox("Sounds", true);
   public static SubSlider pitch = new SubSlider(sounds, "Pitch", 0.0, 1.0, 1.0, 2);
   public static Slider scrollSpeed = new Slider("Scroll Speed", 0.0, 10.0, 20.0, 0);
   public static Checkbox blurEffect = new Checkbox("Blur", true);
   public static Checkbox allowOverflow = new Checkbox("Allow Overflow", true);
   public static Checkbox snapSlider = new Checkbox("Slider Snap", true);
   public static SubSlider snapSub = new SubSlider(snapSlider, "Snap Distance", 1.0, 5.0, 10.0, 0);
   public static Checkbox navigation = new Checkbox("Navigation", true);
   public static SubCheckbox descriptions = new SubCheckbox(navigation, "Descriptions", true);
   public static Checkbox outline = new Checkbox("Outline", true);
   public static Checkbox indicators = new Checkbox("Indicators", true);
   public static Checkbox pauseGame = new Checkbox("Pause Game", false);
   GUIScreen clickGui = new GUIScreen();

   public ClickGUI() {
      super("ClickGUI", Module.Category.CLIENT, "Opens the ClickGUI");
      this.getKeybind().func_151462_b(51);
   }

   @Override
   public void setup() {
      this.addSetting(animations);
      this.addSetting(sounds);
      this.addSetting(scrollSpeed);
      this.addSetting(blurEffect);
      this.addSetting(snapSlider);
      this.addSetting(allowOverflow);
      this.addSetting(navigation);
      this.addSetting(outline);
      this.addSetting(indicators);
      this.addSetting(pauseGame);
   }

   @Override
   public void onEnable() {
      if (!this.nullCheck()) {
         super.onEnable();
         ScreenManager.setScreen(this.clickGui);
      }
   }

   @Override
   public void onUpdate() {
      if (this.nullCheck()) {
         this.disable();
      }
   }
}
