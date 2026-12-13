package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.player.FlightUtil;

public class Flight extends Module {
   public static Mode mode = new Mode("Mode", "Creative", "Vanilla");
   public static Slider hSpeed = new Slider("Horizontal Speed", 0.0, 1.0, 3.0, 1);
   public static Slider ySpeed = new Slider("Vertical Speed", 0.0, 1.0, 3.0, 1);

   public Flight() {
      super("Flight", Module.Category.MOVEMENT, "Allows you to fly");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(hSpeed);
      this.addSetting(ySpeed);
   }

   @Override
   public void onDisable() {
      MixinInterface.mc.field_71439_g.field_71075_bZ.field_75100_b = false;
      MixinInterface.mc.field_71439_g.field_71075_bZ.field_75101_c = false;
   }

   @Override
   public void onEnable() {
      if (MixinInterface.mc.field_71439_g.field_71075_bZ.field_75100_b) {
         MixinInterface.mc.field_71439_g.field_71075_bZ.field_75100_b = false;
      }
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         switch (mode.getValue()) {
            case 0:
               if (MixinInterface.mc.field_71474_y.field_74314_A.func_151470_d()) {
                  MixinInterface.mc.field_71439_g.field_70181_x = ySpeed.getValue();
               } else if (MixinInterface.mc.field_71474_y.field_74311_E.func_151470_d()) {
                  MixinInterface.mc.field_71439_g.field_70181_x = ySpeed.getValue() * -1.0;
               } else {
                  MixinInterface.mc.field_71439_g.field_70181_x = 0.0;
               }

               FlightUtil.horizontalFlight(hSpeed.getValue());
               break;
            case 1:
               MixinInterface.mc.field_71439_g.field_71075_bZ.func_75092_a((float)(hSpeed.getValue() / 23.0));
               MixinInterface.mc.field_71439_g.field_71075_bZ.field_75100_b = true;
               MixinInterface.mc.field_71439_g.field_71075_bZ.field_75101_c = true;
         }
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
