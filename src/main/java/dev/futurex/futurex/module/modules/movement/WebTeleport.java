package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.mode.Mode;

public class WebTeleport extends Module {
   public static Mode mode = new Mode("Mode", "Normal", "Vanilla");

   public WebTeleport() {
      super("WebTeleport", Module.Category.MOVEMENT, "Allows you to fall through webs faster");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (MixinInterface.mc.field_71439_g.field_70134_J) {
            switch (mode.getValue()) {
               case 0:
                  for (int i = 0; i < 10; i++) {
                     MixinInterface.mc.field_71439_g.field_70181_x--;
                  }
                  break;
               case 1:
                  MixinInterface.mc.field_71439_g.field_70134_J = false;
            }
         }
      }
   }
}
