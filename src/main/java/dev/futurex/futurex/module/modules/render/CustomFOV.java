package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.slider.Slider;
import net.minecraftforge.client.event.EntityViewRenderEvent.FOVModifier;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class CustomFOV extends Module {
   public static Slider customFOV = new Slider("FOV", 0.0, 120.0, 250.0, 0);
   public static Slider itemFOV = new Slider("Item FOV", 0.0, 120.0, 250.0, 0);

   public CustomFOV() {
      super("CustomFOV", Module.Category.RENDER, "Changes your ingame FOV");
   }

   @Override
   public void setup() {
      this.addSetting(customFOV);
      this.addSetting(itemFOV);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         MixinInterface.mc.field_71474_y.field_74334_X = (float)customFOV.getValue();
      }
   }

   @SubscribeEvent
   public void eventFOV(FOVModifier FOV) {
      FOV.setFOV((float)itemFOV.getValue());
   }
}
