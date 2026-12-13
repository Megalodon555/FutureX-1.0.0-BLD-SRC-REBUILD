package dev.futurex.futurex.module.modules.player;

import dev.futurex.futurex.event.events.packet.PacketSendEvent;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.mode.Mode;
import net.minecraft.network.play.client.CPacketEntityAction;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraft.network.play.client.CPacketEntityAction.Action;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class AntiHunger extends Module {
   public static Mode mode = new Mode("Mode", "Packet", "Vanilla");

   public AntiHunger() {
      super("AntiHunger", Module.Category.PLAYER, "Allows you to lose no hunger");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
   }

   @Override
   public void onUpdate() {
      if (mode.getValue() == 1) {
         mc.field_71439_g.func_71024_bL().func_75114_a(20);
      }
   }

   @SubscribeEvent
   public void onPacketSend(PacketSendEvent event) {
      if (mode.getValue() == 0) {
         if (event.getPacket() instanceof CPacketPlayer) {
            ((CPacketPlayer)event.getPacket()).field_149474_g = mc.field_71439_g.field_70143_R > 0.0F || mc.field_71442_b.field_78778_j;
         }

         if (event.getPacket() instanceof CPacketEntityAction && ((CPacketEntityAction)event.getPacket()).func_180764_b() == Action.START_SPRINTING
            || ((CPacketEntityAction)event.getPacket()).func_180764_b() == Action.STOP_SPRINTING) {
            event.setCanceled(true);
         }
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
