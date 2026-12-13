package dev.futurex.futurex.module.modules.movement.elytra.modes;

import dev.futurex.futurex.module.modules.movement.ElytraFlight;
import dev.futurex.futurex.module.modules.movement.elytra.ElytraMode;
import dev.futurex.futurex.util.player.FlightUtil;
import dev.futurex.futurex.util.player.rotation.RotationUtil;

public class Vanilla extends ElytraMode {
   @Override
   public void onHorizontalMovement() {
      mc.field_71439_g.field_71075_bZ.func_75092_a((float)(ElytraFlight.hSpeed.getValue() / 23.0));
      mc.field_71439_g.field_71075_bZ.field_75100_b = true;
      if (!mc.field_71439_g.field_71075_bZ.field_75098_d) {
         mc.field_71439_g.field_71075_bZ.field_75101_c = true;
      }
   }

   @Override
   public void noMovement() {
      FlightUtil.freezeFlight(ElytraFlight.fallSpeed.getValue(), 0.0);
   }

   @Override
   public void onRotation() {
      if (ElytraFlight.rotationLock.getValue()) {
         RotationUtil.resetPitch(ElytraFlight.rotationNCP.getValue());
         RotationUtil.resetYaw(ElytraFlight.rotationNCP.getValue());
      }
   }
}
