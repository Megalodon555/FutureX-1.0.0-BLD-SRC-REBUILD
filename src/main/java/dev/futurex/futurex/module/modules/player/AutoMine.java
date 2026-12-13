package dev.futurex.futurex.module.modules.player;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.SubSlider;
import dev.futurex.futurex.util.player.rotation.RotationUtil;
import net.minecraft.client.settings.KeyBinding;

public class AutoMine extends Module {
   public static Mode mode = new Mode("Mode", "Auto-Tunnel", "Frenzy");
   public static SubSlider delay = new SubSlider(mode, "Rotate Delay", 0.0, 5.0, 50.0, 1);

   public AutoMine() {
      super("AutoMine", Module.Category.PLAYER, "Automatically mines blocks in your crosshairs");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
   }

   @Override
   public void onUpdate() {
      mc.func_147115_a(true);
      if (mode.getValue() == 0) {
         this.autoTunnel();
      }
   }

   public void autoTunnel() {
      RotationUtil.resetYaw(30.0);
      RotationUtil.resetPitch(30.0);
      int angle = 90;
      float yaw = mc.field_71439_g.field_70177_z;
      yaw = Math.round(yaw / angle) * angle;
      mc.field_71439_g.field_70177_z = yaw;
      KeyBinding.func_74510_a(mc.field_71474_y.field_74351_w.func_151463_i(), true);
      if (mc.field_71439_g.field_70173_aa % delay.getValue() == 0.0) {
         mc.field_71439_g.field_70125_A += 75.0F;
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
