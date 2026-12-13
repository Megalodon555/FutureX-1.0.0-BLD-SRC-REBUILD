package dev.futurex.futurex.managers.notification;

import dev.futurex.futurex.gui.hud.element.elements.Notifications;
import dev.futurex.futurex.util.world.Timer;
import java.awt.Color;

public class Notification {
   public String message;
   public Timer stayTimer = new Timer();
   public Notification.Type type;

   public Notification(String message, Notification.Type type) {
      this.message = message;
      this.type = type;
      this.stayTimer.reset();
   }

   public boolean isComplete() {
      return this.stayTimer.passed((long)(Notifications.stayTime.getValue() * 1000.0), Timer.Format.System);
   }

   public String getMessage() {
      return this.message;
   }

   public static enum Type {
      Info(new Color(0, 196, 255, 120).getRGB()),
      Warning(new Color(255, 174, 2, 120).getRGB()),
      Tip(new Color(255, 255, 255, 120).getRGB());

      int color;

      private Type(int color) {
         this.color = color;
      }

      public int getColor() {
         return this.color;
      }
   }
}
