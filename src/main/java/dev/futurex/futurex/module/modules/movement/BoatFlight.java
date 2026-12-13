package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.event.events.packet.PacketReceiveEvent;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.setting.slider.SubSlider;
import dev.futurex.futurex.util.player.FlightUtil;
import net.minecraft.network.play.server.SPacketMoveVehicle;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class BoatFlight extends Module {
   public static Mode mode = new Mode("Mode", "Control", "Row");
   public static Slider hSpeed = new Slider("Horizontal Speed", 0.0, 2.9, 4.0, 1);
   public static Slider ySpeed = new Slider("Vertical Speed", 0.0, 1.0, 3.0, 1);
   public static Slider yOffset = new Slider("Y-Offset", 0.0, 0.009, 0.1, 3);
   public static Slider fallSpeed = new Slider("Fall Speed", 0.0, 0.0, 0.1, 3);
   public static Checkbox useTimer = new Checkbox("Use Timer", false);
   public static SubSlider timerTicks = new SubSlider(useTimer, "Timer Speed", 0.1, 1.1, 2.0, 2);
   public static Checkbox disable = new Checkbox("Disable", true);
   public static SubCheckbox waterCancel = new SubCheckbox(disable, "In Liquid", true);
   public static SubCheckbox onUpward = new SubCheckbox(disable, "On Upward Motion", false);
   public static SubCheckbox onCollision = new SubCheckbox(disable, "On Collision", false);
   public static SubSlider lowestY = new SubSlider(disable, "Below Y-Level", 0.0, 8.0, 20.0, 0);

   public BoatFlight() {
      super("BoatFlight", Module.Category.MOVEMENT, "Allows you to fly on rideable entities");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(hSpeed);
      this.addSetting(ySpeed);
      this.addSetting(yOffset);
      this.addSetting(fallSpeed);
      this.addSetting(useTimer);
      this.addSetting(disable);
   }

   @Override
   public void onDisable() {
      MixinInterface.mc.field_71428_T.field_194149_e = 50.0F;
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         this.disableCheck();
         this.flyTick();
         switch (mode.getValue()) {
            case 0:
               this.flyControl();
               break;
            case 1:
               this.flySwim();
         }
      }
   }

   public void flyControl() {
      if (MixinInterface.mc.field_71439_g.func_184218_aH()) {
         MixinInterface.mc.field_71439_g.field_71159_c.field_71439_g.field_184239_as.field_70177_z = MixinInterface.mc.field_71439_g.field_70177_z;
         MixinInterface.mc.field_71439_g.field_184239_as.field_70181_x = MixinInterface.mc.field_71439_g.field_184239_as.field_70181_x + yOffset.getValue();
         MixinInterface.mc.field_71439_g.field_184239_as.func_70016_h(0.0, -fallSpeed.getValue(), 0.0);
         if (MixinInterface.mc.field_71474_y.field_74314_A.func_151470_d()) {
            MixinInterface.mc.field_71439_g.field_184239_as.field_70181_x = ySpeed.getValue();
         } else if (MixinInterface.mc.field_71474_y.field_74311_E.func_151470_d()) {
            MixinInterface.mc.field_71439_g.field_184239_as.field_70181_x = ySpeed.getValue() * -1.0;
         }

         FlightUtil.horizontalFlight(hSpeed.getValue());
      }
   }

   public void flySwim() {
      if (MixinInterface.mc.field_71439_g.func_184218_aH()) {
         MixinInterface.mc.field_71439_g.field_71159_c.field_71439_g.field_184239_as.field_70177_z = MixinInterface.mc.field_71439_g.field_70177_z;
         MixinInterface.mc.field_71439_g.field_184239_as.field_70181_x = MixinInterface.mc.field_71439_g.field_184239_as.field_70181_x + yOffset.getValue();
         MixinInterface.mc.field_71439_g.field_184239_as.func_70016_h(0.0, -fallSpeed.getValue(), 0.0);
         if (MixinInterface.mc.field_71474_y.field_74314_A.func_151470_d()) {
            MixinInterface.mc.field_71439_g.field_184239_as.field_70181_x = ySpeed.getValue();
         } else if (MixinInterface.mc.field_71474_y.field_74311_E.func_151470_d()) {
            MixinInterface.mc.field_71439_g.field_184239_as.field_70181_x = ySpeed.getValue() * -1.0;
         }
      }
   }

   public void flyTick() {
      if (MixinInterface.mc.field_71439_g.func_184218_aH() && !useTimer.getValue()) {
         MixinInterface.mc.field_71428_T.field_194149_e = 50.0F;
      }

      if (MixinInterface.mc.field_71439_g.func_184218_aH() && useTimer.getValue()) {
         MixinInterface.mc.field_71428_T.field_194149_e = (float)(50.0 / timerTicks.getValue());
      }
   }

   public void disableCheck() {
      if (disable.getValue()) {
         if (!(MixinInterface.mc.field_71439_g.field_70163_u <= lowestY.getValue())) {
            if (!MixinInterface.mc.field_71439_g.func_70090_H() && !MixinInterface.mc.field_71439_g.func_180799_ab() || !waterCancel.getValue()) {
               if (!(MixinInterface.mc.field_71439_g.field_70125_A >= 40.0F) || !onUpward.getValue()) {
                  if (!MixinInterface.mc.field_71439_g.func_184838_M()
                     || !MixinInterface.mc.field_71474_y.field_74314_A.func_151470_d()
                     || !onUpward.getValue()) {
                     if (!MixinInterface.mc.field_71439_g.field_70123_F || !onCollision.getValue()) {
                        ;
                     }
                  }
               }
            }
         }
      }
   }

   @SubscribeEvent
   public void onPacketRecieve(PacketReceiveEvent event) {
      if (event.getPacket() instanceof SPacketMoveVehicle) {
         event.setCanceled(true);
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
