package dev.futurex.futurex.event.events.packet;

import dev.futurex.futurex.event.FutureXEvent;
import net.minecraft.network.Packet;
import net.minecraftforge.fml.common.eventhandler.Cancelable;

@Cancelable
public class PacketSendEvent extends PacketEvent {
   public PacketSendEvent(Packet<?> packet, FutureXEvent.Stage stage) {
      super(packet, stage);
   }
}
