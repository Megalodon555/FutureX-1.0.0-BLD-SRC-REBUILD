package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.setting.slider.SubSlider;
import net.minecraft.network.play.client.CPacketConfirmTeleport;

public class PacketFlight extends Module {
   public static Mode mode = new Mode("Mode", "Phase", "Upward", "Downward");
   public static SubSlider upSpeed = new SubSlider(mode, "Upward Speed", 0.0, 0.0625, 0.1, 4);
   public static SubSlider packetIteration = new SubSlider(mode, "Packet Iteration", 0.0, 20.0, 40.0, 0);
   public static Mode phase = new Mode("Phase", "Full", "Semi", "None");
   public static SubCheckbox packet = new SubCheckbox(phase, "Packet Spoof", false);
   public static SubCheckbox noMove = new SubCheckbox(phase, "Unnatural Movement", false);
   public static SubCheckbox noClip = new SubCheckbox(phase, "NoClip", true);
   public static Checkbox pause = new Checkbox("Pause", false);
   public static SubCheckbox pauseRotation = new SubCheckbox(pause, "Server Rotations", false);
   public static Slider speed = new Slider("Speed", 0.0, 0.18, 1.0, 2);
   public static Checkbox gravity = new Checkbox("Gravity", true);
   public static SubSlider fallSpeed = new SubSlider(gravity, "Fall Speed", 0.0, 0.04, 0.1, 3);

   public PacketFlight() {
      super("PacketFlight", Module.Category.MOVEMENT, "Allows you to fly using packets");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(phase);
      this.addSetting(pause);
      this.addSetting(speed);
      this.addSetting(gravity);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         MixinInterface.mc.field_71439_g.field_71174_a.func_147297_a(new CPacketConfirmTeleport(MixinInterface.mc.field_71439_g.field_70173_aa));
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
