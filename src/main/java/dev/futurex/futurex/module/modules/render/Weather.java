package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;

public class Weather extends Module {
   public static Mode mode = new Mode("Mode", "Clear", "Rain", "Thunder");
   public static Slider time = new Slider("Time", 0.0, 6000.0, 24000.0, 0);

   public Weather() {
      super("Weather", Module.Category.RENDER, "Allows you to control weather client-side");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(time);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         MixinInterface.mc.field_71441_e.func_72877_b((long)time.getValue());
         switch (mode.getValue()) {
            case 0:
               MixinInterface.mc.field_71441_e.func_72894_k(0.0F);
               break;
            case 1:
               MixinInterface.mc.field_71441_e.func_72894_k(1.0F);
               break;
            case 2:
               MixinInterface.mc.field_71441_e.func_72894_k(2.0F);
         }
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
