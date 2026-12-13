package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.managers.notification.Notification;
import dev.futurex.futurex.managers.notification.NotificationManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.mode.Mode;

public class AntiVoid extends Module {
   public static Mode mode = new Mode("Mode", "Float", "Freeze", "SlowFall", "Teleport", "Timer");

   public AntiVoid() {
      super("AntiVoid", Module.Category.MOVEMENT, "Pulls you out of the void");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (MixinInterface.mc.field_71439_g.field_70163_u <= 0.0) {
            NotificationManager.addNotification(new Notification("Attempting to get you out of the void!", Notification.Type.Info));
            switch (mode.getValue()) {
               case 0:
                  MixinInterface.mc.field_71439_g.field_70181_x = 0.5;
                  break;
               case 1:
                  MixinInterface.mc.field_71439_g.field_70181_x = 0.0;
                  break;
               case 2:
                  MixinInterface.mc.field_71439_g.field_70181_x /= 4.0;
                  break;
               case 3:
                  MixinInterface.mc
                     .field_71439_g
                     .func_70107_b(
                        MixinInterface.mc.field_71439_g.field_70165_t,
                        MixinInterface.mc.field_71439_g.field_70163_u + 2.0,
                        MixinInterface.mc.field_71439_g.field_70161_v
                     );
                  break;
               case 4:
                  MixinInterface.mc.field_71428_T.field_194149_e = 500.0F;
            }
         }
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
