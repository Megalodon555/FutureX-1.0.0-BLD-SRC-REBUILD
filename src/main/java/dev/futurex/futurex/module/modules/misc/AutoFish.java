package dev.futurex.futurex.module.modules.misc;

import dev.futurex.futurex.event.events.packet.PacketReceiveEvent;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.util.player.InventoryUtil;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.network.play.server.SPacketSoundEffect;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class AutoFish extends Module {
   public AutoFish() {
      super("AutoFish", Module.Category.MISC, "Automatically fishes for you");
   }

   @SubscribeEvent
   public void onPacketRecieve(PacketReceiveEvent event) {
      if (InventoryUtil.getHeldItem(Items.field_151112_aM)
         && event.getPacket() instanceof SPacketSoundEffect
         && SoundEvents.field_187609_F.equals(((SPacketSoundEffect)event.getPacket()).func_186978_a())) {
         mc.func_147121_ag();
      }
   }
}
