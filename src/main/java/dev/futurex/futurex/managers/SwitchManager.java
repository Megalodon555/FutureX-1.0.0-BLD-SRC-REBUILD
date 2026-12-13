package dev.futurex.futurex.managers;

import dev.futurex.futurex.event.events.packet.PacketSendEvent;
import dev.futurex.futurex.mixin.MixinInterface;
import net.minecraft.network.play.client.CPacketHeldItemChange;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.ClientTickEvent;

public class SwitchManager implements MixinInterface {
   public static int tick = 0;

   public SwitchManager() {
      MinecraftForge.EVENT_BUS.register(this);
   }

   @SubscribeEvent
   public void onUpdate(ClientTickEvent event) {
      tick++;
   }

   @SubscribeEvent
   public void onPacketSend(PacketSendEvent event) {
      if (event.getPacket() instanceof CPacketHeldItemChange) {
         tick = 0;
      }
   }

   public static boolean switchReady(int ticks) {
      return tick > ticks;
   }
}
