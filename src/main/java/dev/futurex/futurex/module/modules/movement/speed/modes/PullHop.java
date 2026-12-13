package dev.futurex.futurex.module.modules.movement.speed.modes;

import dev.futurex.futurex.event.events.player.MoveEvent;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.modules.movement.speed.SpeedMode;
import dev.futurex.futurex.util.player.MotionUtil;

public class PullHop extends SpeedMode {
   @Override
   public void onMotionUpdate() {
      this.lastDist = Math.sqrt(
         Math.pow(MixinInterface.mc.field_71439_g.field_70165_t - MixinInterface.mc.field_71439_g.field_70169_q, 2.0)
            + Math.pow(MixinInterface.mc.field_71439_g.field_70161_v - MixinInterface.mc.field_71439_g.field_70166_s, 2.0)
      );
   }

   @Override
   public void handleSpeed(MoveEvent event) {
      if (MixinInterface.mc.field_71439_g.field_70122_E) {
         MixinInterface.mc.field_71439_g.field_70181_x = 0.3994F;
         event.setY(0.3994F);
      } else {
         MixinInterface.mc.field_71439_g.field_70181_x--;
      }

      MotionUtil.impressMoveSpeed(event, 0.2, 0.6F);
   }
}
