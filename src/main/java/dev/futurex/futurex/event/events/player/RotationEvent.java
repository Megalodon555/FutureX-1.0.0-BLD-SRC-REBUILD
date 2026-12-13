package dev.futurex.futurex.event.events.player;

import dev.futurex.futurex.event.FutureXEvent;
import net.minecraftforge.fml.common.eventhandler.Cancelable;

@Cancelable
public class RotationEvent extends FutureXEvent {
   float yaw;
   float pitch;

   public float getYaw() {
      return this.yaw;
   }

   public float getPitch() {
      return this.pitch;
   }

   public void setYaw(float yaw) {
      this.yaw = yaw;
   }

   public void setPitch(float pitch) {
      this.pitch = pitch;
   }
}
