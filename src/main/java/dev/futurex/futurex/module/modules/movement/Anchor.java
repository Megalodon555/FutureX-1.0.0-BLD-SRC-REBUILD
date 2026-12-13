package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.setting.slider.SubSlider;
import dev.futurex.futurex.util.world.hole.HoleUtil;
import net.minecraft.util.math.BlockPos;

public class Anchor extends Module {
   public static Slider height = new Slider("Height", 1.0, 3.0, 5.0, 0);
   public static Slider pitch = new Slider("Pitch", 0.0, 75.0, 90.0, 0);
   public static Checkbox pull = new Checkbox("Pull", false);
   public static SubSlider speed = new SubSlider(pull, "Pull Speed", 0.0, 3.0, 10.0, 1);
   boolean anchored;

   public Anchor() {
      super("Anchor", Module.Category.MOVEMENT, "Stops all movement above a hole");
   }

   @Override
   public void setup() {
      this.addSetting(height);
      this.addSetting(pitch);
      this.addSetting(pull);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (!(MixinInterface.mc.field_71439_g.field_70125_A <= 90.0 - pitch.getValue())) {
            for (int i = 0; i < MixinInterface.mc.field_71439_g.field_70163_u - height.getValue(); i++) {
               BlockPos belowPos = new BlockPos(MixinInterface.mc.field_71439_g.field_70165_t, i, MixinInterface.mc.field_71439_g.field_70161_v);
               if (HoleUtil.isHole(belowPos)) {
                  this.anchored = true;
               }
            }

            if (this.anchored) {
               MixinInterface.mc.field_71439_g.field_70159_w = 0.0;
               MixinInterface.mc.field_71439_g.field_70179_y = 0.0;
               if (pull.getValue()) {
                  MixinInterface.mc.field_71439_g.field_70181_x = MixinInterface.mc.field_71439_g.field_70181_x - speed.getValue();
               }
            }
         }
      }
   }
}
