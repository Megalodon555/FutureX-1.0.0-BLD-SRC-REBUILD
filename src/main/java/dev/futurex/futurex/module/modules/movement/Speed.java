package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.event.events.packet.PacketReceiveEvent;
import dev.futurex.futurex.event.events.player.MoveEvent;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.module.modules.movement.speed.SpeedMode;
import dev.futurex.futurex.module.modules.movement.speed.modes.CrystalHop;
import dev.futurex.futurex.module.modules.movement.speed.modes.GayHop;
import dev.futurex.futurex.module.modules.movement.speed.modes.PullHop;
import dev.futurex.futurex.module.modules.movement.speed.modes.SmoothHop;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.setting.slider.SubSlider;
import net.minecraft.network.play.server.SPacketExplosion;
import net.minecraft.network.play.server.SPacketPlayerPosLook;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Speed extends Module {
   public static Mode mode = new Mode("Mode", "SmoothHop", "GayHop", "CrystalHop", "PullHop");
   public static Slider multiplier = new Slider("Multiplier", 1.0, 1.2, 1.5, 3);
   public static Checkbox useTimer = new Checkbox("Use Timer", false);
   public static SubSlider timerTicks = new SubSlider(useTimer, "Timer Speed", 0.0, 1.12, 2.0, 2);
   public static Slider speed = new Slider("Speed", 0.0, 0.26, 1.0, 2);
   public static Slider stepHeight = new Slider("Step Height", 0.0, 0.6, 2.0, 1);
   public static Checkbox jump = new Checkbox("Jump", true);
   public static Checkbox disable = new Checkbox("Disable", true);
   public static SubCheckbox inWater = new SubCheckbox(disable, "Disable in Liquid", true);
   public static SubCheckbox rubberband = new SubCheckbox(disable, "Disable on Rubberband", false);
   SpeedMode speedMode = new SmoothHop();

   public Speed() {
      super("Speed", Module.Category.MOVEMENT, "Allows you to go faster");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(multiplier);
      this.addSetting(useTimer);
      this.addSetting(speed);
      this.addSetting(stepHeight);
      this.addSetting(jump);
      this.addSetting(disable);
   }

   @Override
   public void onValueChange() {
      switch (mode.getValue()) {
         case -1:
            this.speedMode = new SmoothHop();
            break;
         case 0:
            this.speedMode = new GayHop();
            break;
         case 1:
            this.speedMode = new CrystalHop();
            break;
         case 2:
            this.speedMode = new PullHop();
      }
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (!MixinInterface.mc.field_71439_g.func_70090_H() && !MixinInterface.mc.field_71439_g.func_180799_ab() || !inWater.getValue()) {
            MixinInterface.mc.field_71439_g.field_70138_W = (float)stepHeight.getValue();
            this.speedMode.onMotionUpdate();
         }
      }
   }

   @SubscribeEvent
   public void onMove(MoveEvent event) {
      if (this.isEnabled()) {
         this.speedMode.handleSpeed(event);
      }
   }

   @SubscribeEvent
   public void onPacketRecieve(PacketReceiveEvent event) {
      if (event.getPacket() instanceof SPacketPlayerPosLook) {
         if (rubberband.getValue()) {
            this.disable();
            return;
         }

         this.speedMode.onRubberband();
      }
   }

   @SubscribeEvent
   public void onPacketReceive(PacketReceiveEvent event) {
      if (event.getPacket() instanceof SPacketExplosion
         && MixinInterface.mc
               .field_71439_g
               .func_70011_f(
                  ((SPacketExplosion)event.getPacket()).field_149158_a,
                  ((SPacketExplosion)event.getPacket()).field_149156_b,
                  ((SPacketExplosion)event.getPacket()).field_149157_c
               )
            <= 6.0) {
         this.speedMode.onKnockback();
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
