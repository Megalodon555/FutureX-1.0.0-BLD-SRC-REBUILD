package dev.futurex.futurex.module.modules.player;

import dev.futurex.futurex.event.events.packet.PacketSendEvent;
import dev.futurex.futurex.module.Module;
import net.minecraft.network.play.client.CPacketCloseWindow;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class ExtraSlots extends Module {
   public ExtraSlots() {
      super("ExtraSlots", Module.Category.PLAYER, "Closes your inventory without the server knowing");
   }

   @SubscribeEvent
   public void onPacketSend(PacketSendEvent event) {
      if (event.getPacket() instanceof CPacketCloseWindow) {
         event.setCanceled(true);
      }
   }
}
