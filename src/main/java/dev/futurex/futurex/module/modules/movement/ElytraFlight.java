package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.event.events.packet.PacketReceiveEvent;
import dev.futurex.futurex.event.events.packet.PacketSendEvent;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.module.modules.movement.elytra.ElytraMode;
import dev.futurex.futurex.module.modules.movement.elytra.modes.Control;
import dev.futurex.futurex.module.modules.movement.elytra.modes.Deer;
import dev.futurex.futurex.module.modules.movement.elytra.modes.Dynamic;
import dev.futurex.futurex.module.modules.movement.elytra.modes.DynamicNCP;
import dev.futurex.futurex.module.modules.movement.elytra.modes.Firework;
import dev.futurex.futurex.module.modules.movement.elytra.modes.Glide;
import dev.futurex.futurex.module.modules.movement.elytra.modes.MotionControl;
import dev.futurex.futurex.module.modules.movement.elytra.modes.Pitch;
import dev.futurex.futurex.module.modules.movement.elytra.modes.PitchNCP;
import dev.futurex.futurex.module.modules.movement.elytra.modes.Vanilla;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.setting.slider.SubSlider;
import dev.futurex.futurex.util.player.MotionUtil;
import dev.futurex.futurex.util.world.Timer;
import net.minecraft.network.play.client.CPacketEntityAction;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraft.network.play.client.CPacketEntityAction.Action;
import net.minecraft.network.play.client.CPacketPlayer.Position;
import net.minecraft.network.play.client.CPacketPlayer.PositionRotation;
import net.minecraft.network.play.client.CPacketPlayer.Rotation;
import net.minecraft.network.play.server.SPacketPlayerPosLook;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class ElytraFlight extends Module {
   public static Mode mode = new Mode("Mode", "Control", "MotionControl", "Pitch", "PitchNCP", "Firework", "Deer", "Dynamic", "DynamicNCP", "Glide", "Vanilla");
   public static SubSlider rotationNCP = new SubSlider(mode, "NCP Rotation", 0.0, 30.0, 90.0, 1);
   public static SubCheckbox rotationLock = new SubCheckbox(mode, "Rotation Lock", false);
   public static Mode boost = new Mode("Boost", "None", "Firework", "Accelerate");
   public static Slider hSpeed = new Slider("Glide Speed", 0.0, 2.9, 4.0, 1);
   public static Slider ySpeed = new Slider("Rise Speed", 0.0, 1.0, 3.0, 1);
   public static Slider yOffset = new Slider("Y-Offset", 0.0, 0.009, 0.1, 3);
   public static Slider fallSpeed = new Slider("Fall Speed", 0.0, 0.0, 0.1, 3);
   public static Checkbox takeoff = new Checkbox("Auto-Takeoff", true);
   public static SubCheckbox takeoffTimer = new SubCheckbox(takeoff, "Takeoff Timer", true);
   public static SubSlider takeoffTicks = new SubSlider(takeoff, "Takeoff Timer Ticks", 0.1, 0.2, 1.0, 2);
   public static Checkbox useTimer = new Checkbox("Use Timer", false);
   public static SubSlider timerTicks = new SubSlider(useTimer, "Timer Ticks", 0.1, 1.1, 2.0, 2);
   public static Checkbox pitchSpoof = new Checkbox("Pitch Spoof", false);
   public static Checkbox disable = new Checkbox("Disable", true);
   public static SubCheckbox waterCancel = new SubCheckbox(disable, "In Liquid", true);
   public static SubCheckbox onUpward = new SubCheckbox(disable, "On Upward Motion", false);
   public static SubCheckbox onCollision = new SubCheckbox(disable, "On Collision", false);
   public static SubCheckbox onRubberband = new SubCheckbox(disable, "On Rubberband", false);
   public static SubSlider lowestY = new SubSlider(disable, "Below Y-Level", 0.0, 8.0, 20.0, 0);
   ElytraMode elytraMode = new Control();
   Timer takeOffTimer = new Timer();

   public ElytraFlight() {
      super("ElytraFlight", Module.Category.MOVEMENT, "Allows you to fly faster on an elytra");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(boost);
      this.addSetting(hSpeed);
      this.addSetting(ySpeed);
      this.addSetting(yOffset);
      this.addSetting(fallSpeed);
      this.addSetting(takeoff);
      this.addSetting(useTimer);
      this.addSetting(pitchSpoof);
      this.addSetting(disable);
   }

   @Override
   public void onEnable() {
      if (!this.nullCheck()) {
         if (takeoff.getValue() && !MixinInterface.mc.field_71439_g.func_184613_cA()) {
            if (MixinInterface.mc.field_71439_g.field_70122_E) {
               MixinInterface.mc.field_71439_g.field_70181_x = 0.405F;
            } else if (this.takeOffTimer.passed(5L, Timer.Format.Ticks)) {
               MixinInterface.mc.field_71439_g.field_71174_a.func_147297_a(new CPacketEntityAction(MixinInterface.mc.field_71439_g, Action.START_FALL_FLYING));
            }
         }
      }
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         switch (mode.getValue()) {
            case 0:
               this.elytraMode = new Control();
               break;
            case 1:
               this.elytraMode = new MotionControl();
               break;
            case 2:
               this.elytraMode = new Pitch();
               break;
            case 3:
               this.elytraMode = new PitchNCP();
               break;
            case 4:
               this.elytraMode = new Firework();
               break;
            case 5:
               this.elytraMode = new Deer();
               break;
            case 6:
               this.elytraMode = new Dynamic();
               break;
            case 7:
               this.elytraMode = new DynamicNCP();
               break;
            case 8:
               this.elytraMode = new Glide();
               break;
            case 9:
               this.elytraMode = new Vanilla();
         }

         this.disableCheck();
         this.flyTick();
         if (MixinInterface.mc.field_71439_g.func_184613_cA()) {
            if (!MotionUtil.isMoving()) {
               this.elytraMode.noMovement();
            }

            this.elytraMode.onAscendingMovement();
            this.elytraMode.onVerticalMovement();
            this.elytraMode.onHorizontalMovement();
            this.elytraMode.onRotation();
         }
      }
   }

   public void flyTick() {
      if (!MixinInterface.mc.field_71439_g.func_184613_cA() && takeoffTimer.getValue()) {
         MixinInterface.mc.field_71428_T.field_194149_e = (float)(50.0 / takeoffTicks.getValue());
      }

      if (MixinInterface.mc.field_71439_g.func_184613_cA() && !useTimer.getValue()) {
         MixinInterface.mc.field_71428_T.field_194149_e = 50.0F;
      }

      if (MixinInterface.mc.field_71439_g.func_184613_cA() && useTimer.getValue()) {
         MixinInterface.mc.field_71428_T.field_194149_e = (float)(50.0 / timerTicks.getValue());
      }
   }

   public void disableCheck() {
      if (disable.getValue()) {
         if (!(MixinInterface.mc.field_71439_g.field_70163_u <= lowestY.getValue())) {
            if (!MixinInterface.mc.field_71439_g.func_70090_H() && !MixinInterface.mc.field_71439_g.func_180799_ab() || !waterCancel.getValue()) {
               if (!(MixinInterface.mc.field_71439_g.field_70125_A >= rotationNCP.getValue()) || !onUpward.getValue()) {
                  if (!MixinInterface.mc.field_71439_g.func_184613_cA()
                     || !MixinInterface.mc.field_71474_y.field_74314_A.func_151470_d()
                     || !onUpward.getValue()) {
                     if (!MixinInterface.mc.field_71439_g.field_70123_F || !onCollision.getValue()) {
                        ;
                     }
                  }
               }
            }
         }
      }
   }

   @SubscribeEvent
   public void onPacketRecieve(PacketReceiveEvent event) {
      if (event.getPacket() instanceof SPacketPlayerPosLook && MixinInterface.mc.field_71439_g.func_184613_cA()) {
         if (disable.getValue() && onRubberband.getValue()) {
            return;
         }

         this.elytraMode.onRubberband();
      }
   }

   @SubscribeEvent
   public void onPacketSend(PacketSendEvent event) {
      if (event.getPacket() instanceof CPacketPlayer && pitchSpoof.getValue() && MixinInterface.mc.field_71439_g.func_184613_cA()) {
         if (event.getPacket() instanceof PositionRotation) {
            MixinInterface.mc
               .func_147114_u()
               .func_147297_a(
                  new Position(
                     ((PositionRotation)event.getPacket()).field_149479_a,
                     ((PositionRotation)event.getPacket()).field_149477_b,
                     ((PositionRotation)event.getPacket()).field_149478_c,
                     ((PositionRotation)event.getPacket()).field_149474_g
                  )
               );
            event.setCanceled(true);
         } else if (event.getPacket() instanceof Rotation) {
            event.setCanceled(true);
         }
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
