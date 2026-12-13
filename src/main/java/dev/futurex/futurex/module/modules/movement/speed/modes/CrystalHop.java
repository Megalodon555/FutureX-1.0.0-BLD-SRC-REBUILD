package dev.futurex.futurex.module.modules.movement.speed.modes;

import dev.futurex.futurex.event.events.player.MoveEvent;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.modules.movement.Speed;
import dev.futurex.futurex.module.modules.movement.speed.SpeedMode;
import dev.futurex.futurex.util.player.MotionUtil;
import dev.futurex.futurex.util.world.Timer;

public class CrystalHop extends SpeedMode {
   Timer boostTimer = new Timer();
   public boolean boostable = false;

   @Override
   public void onMotionUpdate() {
      this.lastDist = Math.sqrt(
         Math.pow(MixinInterface.mc.field_71439_g.field_70165_t - MixinInterface.mc.field_71439_g.field_70169_q, 2.0)
            + Math.pow(MixinInterface.mc.field_71439_g.field_70161_v - MixinInterface.mc.field_71439_g.field_70166_s, 2.0)
      );
      if (this.boostTimer.passed(1200L, Timer.Format.System)) {
         this.boostable = false;
      }
   }

   @Override
   public void handleSpeed(MoveEvent event) {
      if (MotionUtil.isMoving()) {
         if (MixinInterface.mc.field_71439_g.field_70122_E) {
            this.setStage(SpeedMode.Stage.Jump);
         }

         if (Speed.useTimer.getValue()) {
            MixinInterface.mc.field_71428_T.field_194149_e = (float)(50.0 / Speed.timerTicks.getValue());
         }
      }

      if (this.stage == SpeedMode.Stage.Pre && MotionUtil.isMoving()) {
         this.setStage(SpeedMode.Stage.Jump);
         this.moveSpeed = 1.38 * Speed.speed.getValue();
      } else if (this.stage == SpeedMode.Stage.Jump) {
         this.setStage(SpeedMode.Stage.Post);
         if (Speed.jump.getValue()) {
            MixinInterface.mc.field_71439_g.field_70181_x = 0.3994F;
            event.setY(0.3994F);
         }

         this.moveSpeed *= 2.149;
      } else if (this.stage == SpeedMode.Stage.Post) {
         this.setStage(SpeedMode.Stage.Cycle);
         this.moveSpeed = this.lastDist - 0.66 * (this.lastDist - Speed.speed.getValue());
      } else {
         if (MixinInterface.mc
                  .field_71441_e
                  .func_184144_a(
                     MixinInterface.mc.field_71439_g,
                     MixinInterface.mc.field_71439_g.func_174813_aQ().func_72317_d(0.0, MixinInterface.mc.field_71439_g.field_70181_x, 0.0)
                  )
                  .size()
               > 0
            || MixinInterface.mc.field_71439_g.field_70124_G) {
            this.setStage(SpeedMode.Stage.Pre);
         }

         this.moveSpeed = this.lastDist - this.lastDist / 159.0;
      }

      this.moveSpeed = Math.min(Math.max(this.moveSpeed, Speed.speed.getValue()), 0.551);
      if (this.boostable) {
         this.moveSpeed = this.moveSpeed * Speed.multiplier.getValue();
      }

      MotionUtil.impressMoveSpeed(event, this.moveSpeed, (float)Speed.stepHeight.getValue());
   }

   @Override
   public void onRubberband() {
      super.onRubberband();
      this.boostable = false;
   }

   @Override
   public void onKnockback() {
      this.boostTimer.reset();
      this.boostable = true;
   }
}
