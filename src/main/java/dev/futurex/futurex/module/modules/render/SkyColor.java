package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import java.awt.Color;
import net.minecraftforge.client.event.EntityViewRenderEvent.FogColors;
import net.minecraftforge.client.event.EntityViewRenderEvent.FogDensity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class SkyColor extends Module {
   public static Checkbox color = new Checkbox("Sky", true);
   public static ColorPicker skyPicker = new ColorPicker(color, "Sky Picker", new Color(250, 0, 250, 50));
   public static Checkbox fog = new Checkbox("Fog", true);
   public static ColorPicker fogPicker = new ColorPicker(fog, "Fog Picker", new Color(250, 0, 250, 50));
   public static SubCheckbox fogCancel = new SubCheckbox(fog, "No Fog", true);

   public SkyColor() {
      super("SkyColor", Module.Category.RENDER, "Changes the color of the sky");
   }

   @Override
   public void setup() {
      this.addSetting(color);
      this.addSetting(fog);
   }

   @SubscribeEvent
   public void onFogRender(FogColors event) {
      if (fog.getValue()) {
         event.setRed(fogPicker.getColor().getRed() / 255.0F);
         event.setGreen(fogPicker.getColor().getGreen() / 255.0F);
         event.setBlue(fogPicker.getColor().getBlue() / 255.0F);
      }
   }

   @SubscribeEvent
   public void fog(FogDensity event) {
      if (fog.getValue() && fogCancel.getValue()) {
         event.setDensity(0.0F);
         event.setCanceled(true);
      }
   }
}
