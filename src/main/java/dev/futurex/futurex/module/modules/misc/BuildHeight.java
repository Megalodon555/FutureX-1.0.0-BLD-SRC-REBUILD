package dev.futurex.futurex.module.modules.misc;

import dev.futurex.futurex.event.events.packet.PacketSendEvent;
import dev.futurex.futurex.module.Module;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class BuildHeight extends Module {
   public BuildHeight() {
      super("BuildHeight", Module.Category.MISC, "Allows you to interact with objects at build height");
   }

   @SubscribeEvent
   public void onPacketSend(PacketSendEvent event) {
      if (event.getPacket() instanceof CPacketPlayerTryUseItemOnBlock) {
         if (((CPacketPlayerTryUseItemOnBlock)event.getPacket()).func_187023_a().func_177956_o() < 255) {
            return;
         }

         if (((CPacketPlayerTryUseItemOnBlock)event.getPacket()).func_187024_b() != EnumFacing.UP) {
            return;
         }

         mc.field_71439_g
            .field_71174_a
            .func_147297_a(
               new CPacketPlayerTryUseItemOnBlock(
                  ((CPacketPlayerTryUseItemOnBlock)event.getPacket()).func_187023_a(),
                  EnumFacing.DOWN,
                  ((CPacketPlayerTryUseItemOnBlock)event.getPacket()).func_187022_c(),
                  ((CPacketPlayerTryUseItemOnBlock)event.getPacket()).func_187026_d(),
                  ((CPacketPlayerTryUseItemOnBlock)event.getPacket()).func_187025_e(),
                  ((CPacketPlayerTryUseItemOnBlock)event.getPacket()).func_187020_f()
               )
            );
         event.setCanceled(true);
      }
   }
}
