package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.event.events.packet.PacketReceiveEvent;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import net.minecraft.init.SoundEvents;
import net.minecraft.network.play.server.SPacketEffect;
import net.minecraft.network.play.server.SPacketParticles;
import net.minecraft.network.play.server.SPacketSoundEffect;
import net.minecraftforge.client.event.RenderBlockOverlayEvent;
import net.minecraftforge.client.event.RenderBlockOverlayEvent.OverlayType;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class NoRender extends Module {
   public static Checkbox hurtCamera = new Checkbox("Hurt Camera", true);
   public static Checkbox fire = new Checkbox("Fire", true);
   public static Checkbox water = new Checkbox("Water", true);
   public static Checkbox armor = new Checkbox("Armor", false);
   public static Checkbox bossBar = new Checkbox("Boss Bars", true);
   public static Checkbox witherSkulls = new Checkbox("Wither Skulls", true);
   public static Checkbox blockOverlay = new Checkbox("Block Overlay", true);
   public static Checkbox noCluster = new Checkbox("Cluster", true);
   public static Checkbox particles = new Checkbox("Particles", true);
   public static Checkbox fireworks = new Checkbox("Fireworks", true);
   public static Checkbox offhand = new Checkbox("Offhand", true);
   public static Checkbox enchantmentTables = new Checkbox("Enchantment Tables", false);
   public static Checkbox beacons = new Checkbox("Beacons", false);

   public NoRender() {
      super("NoRender", Module.Category.RENDER, "Prevents certain things from rendering");
   }

   @Override
   public void setup() {
      this.addSetting(hurtCamera);
      this.addSetting(fire);
      this.addSetting(armor);
      this.addSetting(bossBar);
      this.addSetting(witherSkulls);
      this.addSetting(blockOverlay);
      this.addSetting(noCluster);
      this.addSetting(particles);
      this.addSetting(fireworks);
      this.addSetting(offhand);
      this.addSetting(enchantmentTables);
      this.addSetting(beacons);
   }

   @SubscribeEvent
   public void onRenderBlockOverlay(RenderBlockOverlayEvent event) {
      if (fire.getValue() && event.getOverlayType().equals(OverlayType.FIRE)) {
         event.setCanceled(true);
      }

      if (water.getValue() && event.getOverlayType().equals(OverlayType.WATER)) {
         event.setCanceled(true);
      }

      if (blockOverlay.getValue() && event.getOverlayType().equals(OverlayType.BLOCK)) {
         event.setCanceled(true);
      }
   }

   @SubscribeEvent
   public void onPacketRecieve(PacketReceiveEvent event) {
      if ((event.getPacket() instanceof SPacketParticles || event.getPacket() instanceof SPacketEffect) && particles.getValue()) {
         event.setCanceled(true);
      }

      if (event.getPacket() instanceof SPacketSoundEffect
         && offhand.getValue()
         && ((SPacketSoundEffect)event.getPacket()).func_186978_a() == SoundEvents.field_187719_p) {
         event.setCanceled(true);
      }
   }
}
