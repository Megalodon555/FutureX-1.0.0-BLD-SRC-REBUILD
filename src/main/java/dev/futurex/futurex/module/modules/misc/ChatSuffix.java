package dev.futurex.futurex.module.modules.misc;

import dev.futurex.futurex.event.events.packet.PacketSendEvent;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.util.client.MessageUtil;
import net.minecraft.network.play.client.CPacketChatMessage;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class ChatSuffix extends Module {
   public String suffix = "FutureX";

   public ChatSuffix() {
      super("ChatSuffix", Module.Category.MISC, "Appends a chat suffix to messages");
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

         ((CPacketChatMessage)event.getPacket()).field_149440_a = ((CPacketChatMessage)event.getPacket()).func_149439_c()
            + " ⏐ "
            + MessageUtil.toUnicode(this.suffix);
      }
   }
}
