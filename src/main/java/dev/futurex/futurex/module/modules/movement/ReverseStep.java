package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.setting.slider.Slider;

public class ReverseStep extends Module {
   public static Slider height = new Slider("Height", 0.0, 2.0, 5.0, 0);
   public static Slider speed = new Slider("Speed", 0.0, 1.0, 20.0, 0);
   public static Checkbox pause = new Checkbox("Pause", true);
   public static SubCheckbox sneakPause = new SubCheckbox(pause, "When Sneaking", false);
   public static SubCheckbox waterPause = new SubCheckbox(pause, "When in Liquid", true);

   public ReverseStep() {
      super("ReverseStep", Module.Category.MOVEMENT, "Allows you to fall faster");
   }

   @Override
   public void setup() {
      this.addSetting(height);
      this.addSetting(speed);
      this.addSetting(pause);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if ((!MixinInterface.mc.field_71439_g.func_70090_H() || !waterPause.getValue())
            && (!MixinInterface.mc.field_71439_g.func_180799_ab() || !waterPause.getValue())
            && !MixinInterface.mc.field_71439_g.func_70617_f_()
            && !MixinInterface.mc.field_71474_y.field_74314_A.func_151470_d()
            && MixinInterface.mc.field_71439_g.field_70122_E) {
            if (!MixinInterface.mc.field_71439_g.func_70093_af() || !sneakPause.getValue()) {
               for (double y = 0.0; y < height.getValue() + 0.5; y += 0.01) {
                  if (!MixinInterface.mc
                     .field_71441_e
                     .func_184144_a(MixinInterface.mc.field_71439_g, MixinInterface.mc.field_71439_g.func_174813_aQ().func_72317_d(0.0, -y, 0.0))
                     .isEmpty()) {
                     MixinInterface.mc.field_71439_g.field_70181_x = -speed.getValue();
                     break;
                  }
               }
            }
         }
      }
   }
}
