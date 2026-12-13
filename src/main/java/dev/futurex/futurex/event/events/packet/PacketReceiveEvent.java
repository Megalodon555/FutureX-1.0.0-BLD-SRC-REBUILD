package dev.futurex.futurex.event.events.packet;

import dev.futurex.futurex.event.FutureXEvent;
import net.minecraft.network.Packet;
import net.minecraftforge.fml.common.eventhandler.Cancelable;

@Cancelable
public class PacketReceiveEvent extends PacketEvent {
   public PacketReceiveEvent(Packet<?> packet, FutureXEvent.Stage stage) {
      super(packet, stage);
   }
}
