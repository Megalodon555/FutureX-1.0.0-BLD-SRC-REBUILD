package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.mode.Mode;

public class Sprint extends Module {
   public static Mode mode = new Mode("Mode", "Rage", "Legit");

   public Sprint() {
      super("Sprint", Module.Category.MOVEMENT, "Automatically sprints");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         switch (mode.getValue()) {
            case 0:
               if (!MixinInterface.mc.field_71439_g.func_70093_af()
                     && !MixinInterface.mc.field_71439_g.field_70123_F
                     && MixinInterface.mc.field_71474_y.field_74351_w.func_151470_d()
                  || MixinInterface.mc.field_71474_y.field_74370_x.func_151470_d()
                  || MixinInterface.mc.field_71474_y.field_74366_z.func_151470_d()
                  || MixinInterface.mc.field_71474_y.field_74368_y.func_151470_d() && MixinInterface.mc.field_71439_g.func_71024_bL().func_75116_a() > 6.0F) {
                  MixinInterface.mc.field_71439_g.func_70031_b(true);
               }
               break;
            case 1:
               if (MixinInterface.mc.field_71474_y.field_74351_w.func_151470_d()
                  && !MixinInterface.mc.field_71439_g.field_70123_F
                  && !MixinInterface.mc.field_71439_g.func_70093_af()
                  && !MixinInterface.mc.field_71439_g.func_184587_cr()
                  && MixinInterface.mc.field_71439_g.func_71024_bL().func_75116_a() > 6.0F) {
                  MixinInterface.mc.field_71439_g.func_70031_b(true);
               }
         }
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
