package dev.futurex.futurex.event;

import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraftforge.fml.common.eventhandler.Event;

@Cancelable
public class FutureXEvent extends Event {
   FutureXEvent.Stage stage;

   public FutureXEvent() {
   }

   public FutureXEvent(FutureXEvent.Stage stage) {
      this.stage = stage;
   }

   public FutureXEvent.Stage getStage() {
      return this.stage;
   }

   public void setStage(FutureXEvent.Stage stage) {
      this.stage = stage;
      this.setCanceled(false);
   }

   public static enum Stage {
      PRE,
      POST;
   }
}
