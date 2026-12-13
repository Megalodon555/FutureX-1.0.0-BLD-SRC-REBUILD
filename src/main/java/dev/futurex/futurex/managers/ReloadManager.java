package dev.futurex.futurex.managers;

import dev.futurex.futurex.managers.notification.Notification;
import dev.futurex.futurex.managers.notification.NotificationManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.ClientTickEvent;

public class ReloadManager implements MixinInterface {
   List<Module> enabledModules = new ArrayList<>();
   boolean reloaded = false;
   boolean guiTip = false;

   public ReloadManager() {
      MinecraftForge.EVENT_BUS.register(this);
   }

   @SubscribeEvent
   public void onUpdate(ClientTickEvent event) {
      if (mc.field_71439_g != null) {
         if (!this.reloaded) {
            if (mc.field_71439_g.field_70173_aa == 20) {
               if (!Files.exists(Paths.get("futurex/")) && !this.guiTip) {
                  NotificationManager.addNotification(new Notification("The Default GUI bind is comma (,)", Notification.Type.Info));
                  NotificationManager.addNotification(new Notification("The Default Console bind is semicolon (;)", Notification.Type.Info));
                  NotificationManager.addNotification(new Notification("The Default HUD bind is period (.)", Notification.Type.Info));
                  this.guiTip = true;
               }

               for (Module module : ModuleManager.getModules()) {
                  if (module.isEnabled()) {
                     this.enabledModules.add(module);
                     module.disable();
                  }
               }
            } else if (mc.field_71439_g.field_70173_aa == 25) {
               for (Module modulex : this.enabledModules) {
                  modulex.enable();
               }

               this.reloaded = true;
            }
         }
      }
   }
}
