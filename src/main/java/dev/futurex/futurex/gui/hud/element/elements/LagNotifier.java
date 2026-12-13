package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.event.events.packet.PacketReceiveEvent;
import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.gui.main.HUDScreen;
import dev.futurex.futurex.module.modules.client.HUD;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;
import dev.futurex.futurex.util.world.Timer;
import java.text.DecimalFormat;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class LagNotifier extends HUDElement {
   public static Slider threshHold = new Slider("Threshold", 0.0, 3.0, 10.0, 0);
   Timer lagTimer = new Timer();

   public LagNotifier() {
      super("LagNotifier", 300, 2, HUDElement.Category.MISC, AnchorPoint.None);
   }

   @Override
   public void setup() {
      this.addSetting(threshHold);
   }

   @Override
   public void renderElement() {
      float seconds = (float)(System.currentTimeMillis() - this.lagTimer.time) / 1000.0F % 60.0F;
      this.width = (int)FontUtil.getStringWidth("Server has stopped responding for X.X seconds!");
      if (mc.field_71462_r instanceof HUDScreen) {
         FontUtil.drawString("Server has stopped responding for X seconds!", this.x, this.y, HUD.colorSync.getValue() ? ThemeColor.BRIGHT : -1);
      }

      if (!(seconds < threshHold.getValue())) {
         if (!(mc.field_71462_r instanceof HUDScreen)) {
            FontUtil.drawString("Server has stopped responding for " + new DecimalFormat("#.#").format(seconds) + " seconds!", this.x, this.y, -1);
         }
      }
   }

   @SubscribeEvent
   public void onPacketRecieve(PacketReceiveEvent event) {
      this.lagTimer.reset();
   }
}
