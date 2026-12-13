package dev.futurex.futurex.mixin.mixins;

import dev.futurex.futurex.event.FutureXEvent;
import dev.futurex.futurex.event.events.packet.PacketReceiveEvent;
import dev.futurex.futurex.event.events.packet.PacketSendEvent;
import dev.futurex.futurex.managers.ModuleManager;
import io.netty.channel.ChannelHandlerContext;
import java.io.IOException;
import java.util.ConcurrentModificationException;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraftforge.common.MinecraftForge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({NetworkManager.class})
public class MixinNetworkManager {
   @Inject(
      method = {"sendPacket(Lnet/minecraft/network/Packet;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void onPacketSend(Packet<?> packet, CallbackInfo ci) {
      PacketSendEvent event = new PacketSendEvent(packet, FutureXEvent.Stage.PRE);
      MinecraftForge.EVENT_BUS.post(event);
      if (event.isCanceled()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"channelRead0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void onPacketReceive(ChannelHandlerContext chc, Packet<?> packet, CallbackInfo ci) {
      PacketReceiveEvent event = new PacketReceiveEvent(packet, FutureXEvent.Stage.PRE);
      MinecraftForge.EVENT_BUS.post(event);
      if (event.isCanceled()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"exceptionCaught"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void exceptionCaught(ChannelHandlerContext exceptionCaught1, Throwable exceptionCaught2, CallbackInfo info) {
      if ((
            exceptionCaught2 instanceof IOException
               || exceptionCaught2 instanceof NullPointerException
               || exceptionCaught2 instanceof ConcurrentModificationException
         )
         && ModuleManager.getModuleByName("AntiPacketKick").isEnabled()) {
         info.cancel();
      }
   }
}
