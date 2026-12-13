package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.mode.Mode;

public class NoBob extends Module {
   public static Mode mode = new Mode("Mode", "Vanilla", "Settings");

   public NoBob() {
      super("NoBob", Module.Category.RENDER, "Prevents the bobbing animation");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (mode.getValue() == 0) {
            MixinInterface.mc.field_71439_g.field_70140_Q = 4.0F;
         } else {
            MixinInterface.mc.field_71474_y.field_74336_f = false;
         }
      }
   }
}
