package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.managers.notification.Notification;
import dev.futurex.futurex.managers.notification.NotificationManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import java.util.Objects;
import net.minecraft.potion.Potion;

public class AntiLevitation extends Module {
   public AntiLevitation() {
      super("AntiLevitation", Module.Category.MOVEMENT, "Removes the levitation potion effect");
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (MixinInterface.mc.field_71439_g.func_70644_a(Objects.requireNonNull(Potion.func_180142_b("levitation")))) {
            NotificationManager.addNotification(new Notification("Removing levitation effect!", Notification.Type.Info));
            MixinInterface.mc.field_71439_g.func_184596_c(Potion.func_180142_b("levitation"));
         }
      }
   }
}
