package dev.futurex.futurex.managers;

import dev.futurex.futurex.event.events.packet.PacketReceiveEvent;
import dev.futurex.futurex.util.client.MathUtil;
import net.minecraft.network.play.server.SPacketTimeUpdate;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class TickManager {
   public long prevTime = -1L;
   public static float[] TPS = new float[20];
   public int currentTick;

   public TickManager() {
      int i = 0;

      for (int len = TPS.length; i < len; i++) {
         TPS[i] = 0.0F;
      }

      MinecraftForge.EVENT_BUS.register(this);
   }

   public static float getTPS() {
      int tickCount = 0;
      float tickRate = 0.0F;

      for (float tick : TPS) {
         if (tick > 0.0F) {
            tickRate += tick;
            tickCount++;
         }
      }

      return (float)MathUtil.roundAvoid(MathUtil.clamp(tickRate / tickCount, 0.0F, 20.0F), 2);
   }

   @SubscribeEvent
   public void onPacketReceive(PacketReceiveEvent event) {
      if (event.getPacket() instanceof SPacketTimeUpdate) {
         if (this.prevTime != -1L) {
            TPS[this.currentTick % TPS.length] = MathHelper.func_76131_a(20.0F / ((float)(System.currentTimeMillis() - this.prevTime) / 1000.0F), 0.0F, 20.0F);
            this.currentTick++;
         }

         this.prevTime = System.currentTimeMillis();
      }
   }
}
