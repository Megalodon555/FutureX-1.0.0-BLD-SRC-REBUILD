package dev.futurex.futurex.managers;

import dev.futurex.futurex.event.events.packet.PacketReceiveEvent;
import dev.futurex.futurex.managers.social.friend.FriendManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.modules.combat.AutoCrystal;
import dev.futurex.futurex.module.modules.misc.Notifier;
import dev.futurex.futurex.util.client.MessageUtil;
import java.util.HashMap;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.server.SPacketEntityStatus;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.ClientTickEvent;

public class GearManager implements MixinInterface {
   public static HashMap<EntityPlayer, Integer> expMap = new HashMap<>();
   public static HashMap<EntityPlayer, Integer> crystalMap = new HashMap<>();
   public static HashMap<String, Integer> totemMap = new HashMap<>();
   public static boolean lastTickPop = false;
   public static int ticks = 0;

   public GearManager() {
      MinecraftForge.EVENT_BUS.register(this);
   }

   @SubscribeEvent
   public void onUpdate(ClientTickEvent event) {
      if (lastTickPop) {
         ticks++;
      }

      if (ticks > 20) {
         lastTickPop = false;
      }
   }

   @SubscribeEvent
   public void onPacketRecieve(PacketReceiveEvent event) {
      if (event.getPacket() instanceof SPacketEntityStatus && ((SPacketEntityStatus)event.getPacket()).func_149160_c() == 35) {
         if (((SPacketEntityStatus)event.getPacket()).func_149161_a(mc.field_71441_e).equals(AutoCrystal.crystalTarget)) {
            lastTickPop = true;
         }

         totemMap.put(
            ((SPacketEntityStatus)event.getPacket()).func_149161_a(mc.field_71441_e).func_70005_c_(),
            totemMap.containsKey(((SPacketEntityStatus)event.getPacket()).func_149161_a(mc.field_71441_e).func_70005_c_())
               ? totemMap.get(((SPacketEntityStatus)event.getPacket()).func_149161_a(mc.field_71441_e).func_70005_c_()) + 1
               : 1
         );
         if (ModuleManager.getModuleByName("Notifier").isEnabled() && Notifier.totem.getValue()) {
            if (FriendManager.isFriend(((SPacketEntityStatus)event.getPacket()).func_149161_a(mc.field_71441_e).func_70005_c_())) {
               MessageUtil.sendClientMessage(
                  "Your friend, "
                     + ((SPacketEntityStatus)event.getPacket()).func_149161_a(mc.field_71441_e).func_70005_c_()
                     + ", popped "
                     + TextFormatting.RED
                     + totemMap.get(((SPacketEntityStatus)event.getPacket()).func_149161_a(mc.field_71441_e).func_70005_c_())
                     + TextFormatting.WHITE
                     + " totems!"
               );
            } else {
               MessageUtil.sendClientMessage(
                  ((SPacketEntityStatus)event.getPacket()).func_149161_a(mc.field_71441_e).func_70005_c_()
                     + " popped "
                     + totemMap.get(((SPacketEntityStatus)event.getPacket()).func_149161_a(mc.field_71441_e).func_70005_c_())
                     + " totems!"
               );
            }
         }
      }
   }
}
