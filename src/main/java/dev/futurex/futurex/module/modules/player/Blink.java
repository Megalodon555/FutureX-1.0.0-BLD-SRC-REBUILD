package dev.futurex.futurex.module.modules.player;

import dev.futurex.futurex.event.events.packet.PacketSendEvent;
import dev.futurex.futurex.managers.notification.Notification;
import dev.futurex.futurex.managers.notification.NotificationManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.util.world.WorldUtil;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketChatMessage;
import net.minecraft.network.play.client.CPacketClientStatus;
import net.minecraft.network.play.client.CPacketConfirmTeleport;
import net.minecraft.network.play.client.CPacketKeepAlive;
import net.minecraft.network.play.client.CPacketTabComplete;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Blink extends Module {
   public static Checkbox playerModel = new Checkbox("Player Model", true);
   Queue<Packet<?>> packets = new ConcurrentLinkedQueue<>();

   public Blink() {
      super("Blink", Module.Category.PLAYER, "Cancels all player packets");
   }

   @Override
   public void setup() {
      this.addSetting(playerModel);
   }

   @Override
   public void onEnable() {
      if (!this.nullCheck()) {
         if (playerModel.getValue()) {
            WorldUtil.createFakePlayer(null, true, true, true, true, 6640);
         }

         NotificationManager.addNotification(new Notification("Cancelling all player packets!", Notification.Type.Info));
      }
   }

   @Override
   public void onDisable() {
      if (!this.nullCheck()) {
         mc.field_71441_e.func_73028_b(69420);

         for (Packet<? extends INetHandler> packet : this.packets) {
            mc.field_71439_g.field_71174_a.func_147297_a(packet);
         }

         this.packets.clear();
      }
   }

   @SubscribeEvent
   public void onPacketSend(PacketSendEvent event) {
      if (!(event.getPacket() instanceof CPacketChatMessage)
         && !(event.getPacket() instanceof CPacketConfirmTeleport)
         && !(event.getPacket() instanceof CPacketKeepAlive)
         && !(event.getPacket() instanceof CPacketTabComplete)
         && !(event.getPacket() instanceof CPacketClientStatus)) {
         this.packets.add(event.getPacket());
         event.setCanceled(true);
      }
   }
}
