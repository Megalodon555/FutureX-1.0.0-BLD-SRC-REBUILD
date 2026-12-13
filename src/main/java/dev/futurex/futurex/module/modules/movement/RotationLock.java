package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import java.util.Objects;

public class RotationLock extends Module {
   public static Checkbox playerYaw = new Checkbox("Yaw", true);
   public static Checkbox playerPitch = new Checkbox("Pitch", true);

   public RotationLock() {
      super("RotationLock", Module.Category.MOVEMENT, "Locks player rotation");
   }

   @Override
   public void setup() {
      this.addSetting(playerYaw);
      this.addSetting(playerPitch);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         int angle = 90;
         float yaw = MixinInterface.mc.field_71439_g.field_70177_z;
         float pitch = MixinInterface.mc.field_71439_g.field_70125_A;
         yaw = Math.round(yaw / angle) * angle;
         pitch = Math.round(pitch / angle) * angle;
         if (playerYaw.getValue()) {
            MixinInterface.mc.field_71439_g.field_70177_z = yaw;
         }

         if (playerPitch.getValue()) {
            MixinInterface.mc.field_71439_g.field_70125_A = pitch;
         }

         if (MixinInterface.mc.field_71439_g.func_184218_aH()) {
            Objects.requireNonNull(MixinInterface.mc.field_71439_g.func_184187_bx()).field_70177_z = yaw;
         }
      }
   }
}
