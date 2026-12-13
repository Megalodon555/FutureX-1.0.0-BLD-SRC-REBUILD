package dev.futurex.futurex.module.modules.misc;

import dev.futurex.futurex.event.events.packet.PacketSendEvent;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import net.minecraft.network.play.client.CPacketConfirmTeleport;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Portal extends Module {
   public static Checkbox portalGui = new Checkbox("GUI's", true);
   public static Checkbox godMode = new Checkbox("GodMode", false);

   public Portal() {
      super("Portal", Module.Category.MISC, "Modify portal behavior");
   }

   @Override
   public void setup() {
      this.addSetting(portalGui);
      this.addSetting(godMode);
   }

   @SubscribeEvent
   public void onPacketSend(PacketSendEvent event) {
      if (godMode.getValue() && event.getPacket() instanceof CPacketConfirmTeleport) {
         mc.field_71439_g.field_71086_bY = 0.0F;
         event.setCanceled(true);
      }
   }
}
