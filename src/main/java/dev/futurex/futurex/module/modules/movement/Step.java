package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.setting.slider.SubSlider;
import dev.futurex.futurex.util.player.MotionUtil;
import net.minecraft.network.play.client.CPacketPlayer.Position;

public class Step extends Module {
   public static Mode mode = new Mode("Mode", "Teleport", "Spider", "Vanilla");
   public static Slider height = new Slider("Height", 0.0, 2.0, 2.5, 1);
   public static Mode disable = new Mode("Disable", "Never", "Completion", "Unsafe");
   public static Checkbox useTimer = new Checkbox("Use Timer", false);
   public static SubSlider timerTicks = new SubSlider(useTimer, "Timer Speed", 0.1, 0.5, 2.0, 2);
   public static Checkbox entityStep = new Checkbox("Entity Step", false);
   public static Checkbox pause = new Checkbox("Pause", true);
   public static SubCheckbox sneakPause = new SubCheckbox(pause, "When Sneaking", false);
   public static SubCheckbox waterPause = new SubCheckbox(pause, "When in Liquid", true);
   double[] forwardStep;
   double originalHeight;

   public Step() {
      super("Step", Module.Category.MOVEMENT, "Increases player step height");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(height);
      this.addSetting(disable);
      this.addSetting(useTimer);
      this.addSetting(entityStep);
      this.addSetting(pause);
   }

   @Override
   public void onEnable() {
      if (!this.nullCheck()) {
         this.originalHeight = MixinInterface.mc.field_71439_g.field_70163_u;
      }
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (MixinInterface.mc.field_71439_g.field_70123_F) {
            if (!MixinInterface.mc.field_71439_g.func_70617_f_() && !MixinInterface.mc.field_71439_g.field_71158_b.field_78901_c) {
               if (!MixinInterface.mc.field_71439_g.func_70090_H() && !MixinInterface.mc.field_71439_g.func_180799_ab() || !waterPause.getValue()) {
                  if (MixinInterface.mc.field_71439_g.field_70122_E) {
                     if (useTimer.getValue()) {
                        MixinInterface.mc.field_71428_T.field_194149_e = (float)(50.0 / timerTicks.getValue());
                     }

                     if (entityStep.getValue() && MixinInterface.mc.field_71439_g.func_184218_aH()) {
                        MixinInterface.mc.field_71439_g.field_184239_as.field_70138_W = (float)height.getValue();
                     }

                     if (!MixinInterface.mc.field_71439_g.func_70093_af() || !sneakPause.getValue()) {
                        this.forwardStep = MotionUtil.getMoveSpeed(0.1);
                        if (this.getStepHeight().equals(Step.StepHeight.Unsafe)) {
                           if (disable.getValue() == 2) {
                              this.disable();
                           }
                        } else {
                           switch (mode.getValue()) {
                              case 0:
                                 this.stepTeleport();
                                 break;
                              case 1:
                                 this.stepSpider();
                                 break;
                              case 2:
                                 this.stepVanilla();
                           }

                           if (MixinInterface.mc.field_71439_g.field_70163_u > this.originalHeight + this.getStepHeight().height && disable.getValue() == 1) {
                              this.disable();
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void stepTeleport() {
      this.updateStepPackets(this.getStepHeight().stepArray);
      MixinInterface.mc
         .field_71439_g
         .func_70107_b(
            MixinInterface.mc.field_71439_g.field_70165_t,
            MixinInterface.mc.field_71439_g.field_70163_u + this.getStepHeight().height,
            MixinInterface.mc.field_71439_g.field_70161_v
         );
   }

   public void stepSpider() {
      this.updateStepPackets(this.getStepHeight().stepArray);
      MixinInterface.mc.field_71439_g.field_70181_x = 0.2;
      MixinInterface.mc.field_71439_g.field_70143_R = 0.0F;
   }

   public void stepVanilla() {
      MixinInterface.mc
         .field_71439_g
         .func_70107_b(
            MixinInterface.mc.field_71439_g.field_70165_t,
            MixinInterface.mc.field_71439_g.field_70163_u + this.getStepHeight().height,
            MixinInterface.mc.field_71439_g.field_70161_v
         );
   }

   public void updateStepPackets(double[] stepArray) {
      for (double v : stepArray) {
         MixinInterface.mc
            .field_71439_g
            .field_71174_a
            .func_147297_a(
               new Position(
                  MixinInterface.mc.field_71439_g.field_70165_t,
                  MixinInterface.mc.field_71439_g.field_70163_u + v,
                  MixinInterface.mc.field_71439_g.field_70161_v,
                  MixinInterface.mc.field_71439_g.field_70122_E
               )
            );
      }
   }

   public Step.StepHeight getStepHeight() {
      if (MixinInterface.mc
            .field_71441_e
            .func_184144_a(
               MixinInterface.mc.field_71439_g, MixinInterface.mc.field_71439_g.func_174813_aQ().func_72317_d(this.forwardStep[0], 1.0, this.forwardStep[1])
            )
            .isEmpty()
         && !MixinInterface.mc
            .field_71441_e
            .func_184144_a(
               MixinInterface.mc.field_71439_g, MixinInterface.mc.field_71439_g.func_174813_aQ().func_72317_d(this.forwardStep[0], 0.6, this.forwardStep[1])
            )
            .isEmpty()) {
         return Step.StepHeight.One;
      } else if (MixinInterface.mc
            .field_71441_e
            .func_184144_a(
               MixinInterface.mc.field_71439_g, MixinInterface.mc.field_71439_g.func_174813_aQ().func_72317_d(this.forwardStep[0], 1.6, this.forwardStep[1])
            )
            .isEmpty()
         && !MixinInterface.mc
            .field_71441_e
            .func_184144_a(
               MixinInterface.mc.field_71439_g, MixinInterface.mc.field_71439_g.func_174813_aQ().func_72317_d(this.forwardStep[0], 1.4, this.forwardStep[1])
            )
            .isEmpty()) {
         return Step.StepHeight.OneHalf;
      } else if (MixinInterface.mc
            .field_71441_e
            .func_184144_a(
               MixinInterface.mc.field_71439_g, MixinInterface.mc.field_71439_g.func_174813_aQ().func_72317_d(this.forwardStep[0], 2.1, this.forwardStep[1])
            )
            .isEmpty()
         && !MixinInterface.mc
            .field_71441_e
            .func_184144_a(
               MixinInterface.mc.field_71439_g, MixinInterface.mc.field_71439_g.func_174813_aQ().func_72317_d(this.forwardStep[0], 1.9, this.forwardStep[1])
            )
            .isEmpty()) {
         return Step.StepHeight.Two;
      } else {
         return MixinInterface.mc
                  .field_71441_e
                  .func_184144_a(
                     MixinInterface.mc.field_71439_g,
                     MixinInterface.mc.field_71439_g.func_174813_aQ().func_72317_d(this.forwardStep[0], 2.6, this.forwardStep[1])
                  )
                  .isEmpty()
               && !MixinInterface.mc
                  .field_71441_e
                  .func_184144_a(
                     MixinInterface.mc.field_71439_g,
                     MixinInterface.mc.field_71439_g.func_174813_aQ().func_72317_d(this.forwardStep[0], 2.4, this.forwardStep[1])
                  )
                  .isEmpty()
            ? Step.StepHeight.TwoHalf
            : Step.StepHeight.Unsafe;
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }

   public static enum StepHeight {
      One(1.0, new double[]{0.42, 0.753}),
      OneHalf(1.5, new double[]{0.42, 0.75, 1.0, 1.16, 1.23, 1.2}),
      Two(2.0, new double[]{0.42, 0.78, 0.63, 0.51, 0.9, 1.21, 1.45, 1.43}),
      TwoHalf(2.5, new double[]{0.425, 0.821, 0.699, 0.599, 1.022, 1.372, 1.652, 1.869, 2.019, 1.907}),
      Unsafe(3.0, new double[]{0.0});

      double[] stepArray;
      double height;

      private StepHeight(double height, double[] stepArray) {
         this.height = height;
         this.stepArray = stepArray;
      }
   }
}
