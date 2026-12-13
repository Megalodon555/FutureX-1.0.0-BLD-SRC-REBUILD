package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.event.events.player.MoveEvent;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.player.PlayerUtil;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Jesus extends Module {
   public static Mode mode = new Mode("Mode", "Normal", "Packet", "Push", "Freeze");
   public static Slider offset = new Slider("Offset", 0.0, 0.2, 1.0, 2);
   public static Slider delay = new Slider("Delay", 0.0, 2.0, 10.0, 0);

   public Jesus() {
      super("Jesus", Module.Category.MOVEMENT, "Allows you to walk on water");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(offset);
      this.addSetting(delay);
   }

   @SubscribeEvent
   public void onMoveEvent(MoveEvent event) {
      if (!this.nullCheck()) {
         if (PlayerUtil.isInLiquid() && !MixinInterface.mc.field_71474_y.field_74314_A.func_151468_f()) {
            event.setY(0.0);
         }
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
