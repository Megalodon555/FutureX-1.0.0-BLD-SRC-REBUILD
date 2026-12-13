package dev.futurex.futurex.event.events.packet;

import dev.futurex.futurex.event.FutureXEvent;
import net.minecraft.network.Packet;
import net.minecraftforge.fml.common.eventhandler.Cancelable;

@Cancelable
public class PacketEvent extends FutureXEvent {
   Packet<?> packet;

   public PacketEvent(Packet<?> packet, FutureXEvent.Stage stage) {
      super(stage);
      this.packet = packet;
   }

   public Packet<?> getPacket() {
      return this.packet;
   }
}
