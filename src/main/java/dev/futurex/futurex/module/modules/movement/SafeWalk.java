package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;

public class SafeWalk extends Module {
   public SafeWalk() {
      super("SafeWalk", Module.Category.MOVEMENT, "Prevents you from walking off edges");
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (MixinInterface.mc.field_71439_g.field_70122_E
            && !MixinInterface.mc.field_71439_g.func_70093_af()
            && !MixinInterface.mc.field_71474_y.field_74311_E.func_151468_f()
            && !MixinInterface.mc.field_71474_y.field_74314_A.func_151468_f()
            && MixinInterface.mc
               .field_71441_e
               .func_184144_a(
                  MixinInterface.mc.field_71439_g,
                  MixinInterface.mc.field_71439_g.func_174813_aQ().func_72317_d(0.0, -0.5, 0.0).func_72321_a(-0.001, 0.0, -0.001)
               )
               .isEmpty()) {
            MixinInterface.mc.field_71439_g.field_70159_w = 0.0;
            MixinInterface.mc.field_71439_g.field_70179_y = 0.0;
            MixinInterface.mc.field_71439_g.func_70095_a(true);
         }
      }
   }
}
