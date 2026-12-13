package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.slider.Slider;
import net.minecraftforge.client.event.EntityViewRenderEvent.FOVModifier;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class ViewModel extends Module {
   public static Slider itemFOV = new Slider("Item FOV", 0.0, 120.0, 250.0, 0);
   public static Slider armPitch = new Slider("Arm Pitch", 0.0, 90.0, 360.0, 0);
   public static Slider armYaw = new Slider("Arm Yaw", 0.0, 220.0, 360.0, 0);

   public ViewModel() {
      super("ViewModel", Module.Category.RENDER, "Changes the arm position");
   }

   @Override
   public void setup() {
      this.addSetting(itemFOV);
      this.addSetting(armPitch);
      this.addSetting(armYaw);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         MixinInterface.mc.field_71439_g.field_71155_g = (float)armPitch.getValue();
         MixinInterface.mc.field_71439_g.field_71154_f = (float)armYaw.getValue();
      }
   }

   @SubscribeEvent
   public void FOVEvent(FOVModifier event) {
      event.setFOV((float)itemFOV.getValue());
   }
}
