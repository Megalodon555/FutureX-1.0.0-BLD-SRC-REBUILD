package dev.futurex.futurex.module.modules.player;

import dev.futurex.futurex.event.events.packet.PacketSendEvent;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.mode.Mode;
import net.minecraft.network.play.client.CPacketAnimation;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Swing extends Module {
   public static Mode mode = new Mode("Mode", "Offhand", "Mainhand", "Switch");
   public static Checkbox noAnimation = new Checkbox("Cancel Animation", true);
   public static Checkbox noReset = new Checkbox("No Reset", false);
   public static Checkbox dropSwing = new Checkbox("Drop Swing", false);

   public Swing() {
      super("Swing", Module.Category.PLAYER, "Swings with your offhand");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(noAnimation);
      this.addSetting(noReset);
      this.addSetting(dropSwing);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         switch (mode.getValue()) {
            case 0:
               mc.field_71439_g.field_184622_au = EnumHand.OFF_HAND;
               break;
            case 1:
               mc.field_71439_g.field_184622_au = EnumHand.MAIN_HAND;
         }

         if (mc.field_71474_y.field_74316_C.func_151468_f() && dropSwing.getValue()) {
            mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
         }
      }
   }

   @SubscribeEvent
   public void onPacketSend(PacketSendEvent event) {
      if (event.getPacket() instanceof CPacketAnimation && noAnimation.getValue()) {
         event.setCanceled(true);
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
