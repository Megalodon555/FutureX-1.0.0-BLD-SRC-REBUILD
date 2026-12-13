package dev.futurex.futurex.util.player.rotation;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.util.world.Timer;

public class Rotation implements MixinInterface {
   public float yaw;
   public float pitch;
   public RotationPriority rotationPriority;
   public Rotation.RotationMode mode;
   public Timer rotationStay = new Timer();

   public Rotation(float yaw, float pitch, Rotation.RotationMode mode, RotationPriority rotationPriority) {
      this.yaw = yaw;
      this.pitch = pitch;
      this.mode = mode;
      this.rotationPriority = rotationPriority;
      this.rotationStay.reset();
   }

   public void updateRotations() {
      try {
         switch (this.mode) {
            case Packet:
               mc.field_71439_g.field_70761_aq = this.yaw;
               mc.field_71439_g.field_70759_as = this.yaw;
               break;
            case Legit:
               mc.field_71439_g.field_70177_z = this.yaw;
               mc.field_71439_g.field_70125_A = this.pitch;
            case None:
         }
      } catch (Exception var2) {
      }
   }

   public void restoreRotation() {
      try {
         this.yaw = mc.field_71439_g.field_70177_z;
         this.pitch = mc.field_71439_g.field_70125_A;
         mc.field_71439_g.field_70759_as = mc.field_71439_g.field_70177_z;
         this.rotationStay.reset();
      } catch (Exception var2) {
      }
   }

   public static enum RotationMode {
      Packet,
      Legit,
      None;
   }
}
