package dev.futurex.futurex.module.modules.misc;

import dev.futurex.futurex.event.events.packet.PacketSendEvent;
import dev.futurex.futurex.module.Module;
import net.minecraft.network.play.client.CPacketChatMessage;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class ColoredText extends Module {
   public ColoredText() {
      super("ColoredText", Module.Category.MISC, "Automatically colors your messages green");
   }

   @SubscribeEvent
   public void onPacketSend(PacketSendEvent event) {
      if (event.getPacket() instanceof CPacketChatMessage) {
         if (((CPacketChatMessage)event.getPacket()).func_149439_c().startsWith("/")
            || ((CPacketChatMessage)event.getPacket()).func_149439_c().startsWith("!")
            || ((CPacketChatMessage)event.getPacket()).func_149439_c().startsWith("$")
            || ((CPacketChatMessage)event.getPacket()).func_149439_c().startsWith("?")
            || ((CPacketChatMessage)event.getPacket()).func_149439_c().startsWith(".")
            || ((CPacketChatMessage)event.getPacket()).func_149439_c().startsWith(",")) {
            return;
         }

         String coloredMessage = " > " + ((CPacketChatMessage)event.getPacket()).func_149439_c();
         int newLine = 0;
         if (coloredMessage.length() > 255) {
            newLine = coloredMessage.length() - 255;
         }

         coloredMessage = coloredMessage.substring(0, coloredMessage.length() - newLine);
         ((CPacketChatMessage)event.getPacket()).field_149440_a = coloredMessage;
      }
   }
}
