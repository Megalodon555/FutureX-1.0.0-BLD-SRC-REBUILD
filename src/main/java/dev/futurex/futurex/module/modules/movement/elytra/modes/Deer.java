package dev.futurex.futurex.module.modules.movement.elytra.modes;

import dev.futurex.futurex.module.modules.movement.ElytraFlight;
import dev.futurex.futurex.module.modules.movement.elytra.ElytraMode;
import dev.futurex.futurex.util.player.FlightUtil;
import dev.futurex.futurex.util.player.rotation.RotationUtil;

public class Deer extends ElytraMode {
   @Override
   public void onVerticalMovement() {
      if (mc.field_71474_y.field_74314_A.func_151470_d()) {
         FlightUtil.horizontalFlight(ElytraFlight.hSpeed.getValue());
         mc.field_71439_g.field_70181_x = ElytraFlight.ySpeed.getValue();
      }
   }

   @Override
   public void onRotation() {
      if (ElytraFlight.rotationLock.getValue()) {
         RotationUtil.resetPitch(ElytraFlight.rotationNCP.getValue());
         RotationUtil.resetYaw(ElytraFlight.rotationNCP.getValue());
      }
   }
}
