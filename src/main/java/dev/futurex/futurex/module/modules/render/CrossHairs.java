package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.event.events.packet.PacketSendEvent;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.mode.SubMode;
import dev.futurex.futurex.setting.slider.SubSlider;
import dev.futurex.futurex.util.render.Render2DUtil;
import dev.futurex.futurex.util.world.Timer;
import java.awt.Color;
import net.minecraft.network.play.client.CPacketUseEntity;
import net.minecraft.network.play.client.CPacketUseEntity.Action;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent.ElementType;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class CrossHairs extends Module {
   public static Checkbox custom = new Checkbox("Custom", true);
   public static SubMode mode = new SubMode(custom, "Mode", "Dynamic", "Static");
   public static SubSlider thickness = new SubSlider(custom, "Thickness", 0.0, 2.0, 5.0, 1);
   public static SubSlider separation = new SubSlider(custom, "Separation", 0.0, 2.0, 10.0, 1);
   public static SubSlider width = new SubSlider(custom, "Width", 0.0, 4.0, 10.0, 1);
   public static SubSlider bend = new SubSlider(custom, "Bend", 0.0, 0.0, 5.0, 0);
   public static Checkbox hitMarkers = new Checkbox("HitMarkers", true);
   public static ColorPicker hitMarkerPicker = new ColorPicker(hitMarkers, "HitMarkers Picker", new Color(250, 0, 250, 50));
   public static Checkbox color = new Checkbox("Color", true);
   public static ColorPicker colorPicker = new ColorPicker(color, "Color Picker", new Color(250, 0, 250, 50));
   Timer hitTimer = new Timer();

   public CrossHairs() {
      super("CrossHairs", Module.Category.RENDER, "Allows you to change the default crosshair");
   }

   @Override
   public void setup() {
      this.addSetting(custom);
      this.addSetting(hitMarkers);
      this.addSetting(color);
   }

   @SubscribeEvent
   public void onPacketSend(PacketSendEvent event) {
      if (event.getPacket() instanceof CPacketUseEntity && ((CPacketUseEntity)event.getPacket()).func_149565_c() == Action.ATTACK) {
         this.hitTimer.reset();
      }
   }

   @SubscribeEvent
   public void onRenderGameOverlay(RenderGameOverlayEvent event) {
      if (this.hitTimer.reach(300L, Timer.Format.System) && hitMarkers.getValue()) {
         Render2DUtil.drawHitMarkers(hitMarkerPicker.getColor());
      }

      if (custom.getValue() && event.getType() == ElementType.CROSSHAIRS) {
         event.setCanceled(true);
      }

      Render2DUtil.drawCrosshairs(
         separation.getValue(), bend.getValue(), width.getValue(), thickness.getValue(), mode.getValue() == 0, colorPicker.getColor().getRGB()
      );
   }
}
