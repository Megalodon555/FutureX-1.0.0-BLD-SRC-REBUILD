package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.event.events.packet.PacketReceiveEvent;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.slider.Slider;
import net.minecraft.network.play.server.SPacketEntityVelocity;
import net.minecraft.network.play.server.SPacketExplosion;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Velocity extends Module {
   public static Slider horizontal = new Slider("Horizontal", 0.0, 0.0, 100.0, 0);
   public static Slider vertical = new Slider("Vertical", 0.0, 0.0, 100.0, 0);
   public static Checkbox noPush = new Checkbox("No Push", true);

   public Velocity() {
      super("Velocity", Module.Category.MOVEMENT, "Modifies player velocity");
   }

   @Override
   public void setup() {
      this.addSetting(horizontal);
      this.addSetting(vertical);
      this.addSetting(noPush);
   }

   @SubscribeEvent
   public void onPacketReceive(PacketReceiveEvent event) {
      if (event.getPacket() instanceof SPacketEntityVelocity) {
         event.setCanceled(true);
      }

      if (event.getPacket() instanceof SPacketExplosion) {
         event.setCanceled(true);
      }
   }

   @Override
   public String getHUDData() {
      return " H:0% V:0%";
   }
}
