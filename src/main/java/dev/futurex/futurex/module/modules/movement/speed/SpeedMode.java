package dev.futurex.futurex.module.modules.movement.speed;

import dev.futurex.futurex.event.events.player.MoveEvent;
import dev.futurex.futurex.mixin.MixinInterface;

public class SpeedMode implements MixinInterface {
   public double moveSpeed = 0.0;
   public double lastDist = 0.0;
   public SpeedMode.Stage stage = SpeedMode.Stage.Cycle;

   public void onMotionUpdate() {
   }

   public void handleSpeed(MoveEvent event) {
   }

   public void onRubberband() {
      this.moveSpeed = 0.0;
      this.stage = SpeedMode.Stage.Cycle;
      this.lastDist = 0.0;
   }

   public void onKnockback() {
   }

   public void setStage(SpeedMode.Stage stage) {
      this.stage = stage;
   }

   public static enum Stage {
      Pre,
      Jump,
      Post,
      Cycle;
   }
}
