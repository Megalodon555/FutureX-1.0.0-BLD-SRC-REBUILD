package dev.futurex.futurex.module.modules.movement.elytra.modes;

import dev.futurex.futurex.module.modules.movement.ElytraFlight;
import dev.futurex.futurex.module.modules.movement.elytra.ElytraMode;
import dev.futurex.futurex.util.player.FlightUtil;
import dev.futurex.futurex.util.player.rotation.RotationUtil;

public class PitchNCP extends ElytraMode {
   @Override
   public void onVerticalMovement() {
      if (mc.field_71474_y.field_74314_A.func_151470_d()) {
         mc.field_71439_g.field_70125_A = (float)ElytraFlight.rotationNCP.getValue() * -1.0F;
      } else if (mc.field_71474_y.field_74311_E.func_151470_d()) {
         mc.field_71439_g.field_70125_A = (float)ElytraFlight.rotationNCP.getValue();
      }
   }

   @Override
   public void onHorizontalMovement() {
      FlightUtil.horizontalFlight(ElytraFlight.hSpeed.getValue());
   }

   @Override
   public void noMovement() {
      FlightUtil.freezeFlight(ElytraFlight.fallSpeed.getValue(), ElytraFlight.yOffset.getValue());
   }

   @Override
   public void onRotation() {
      RotationUtil.resetPitch(ElytraFlight.rotationNCP.getValue());
      if (ElytraFlight.rotationLock.getValue()) {
         RotationUtil.resetYaw(ElytraFlight.rotationNCP.getValue());
      }
   }
}
