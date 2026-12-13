package dev.futurex.futurex.module.modules.player;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.slider.Slider;
import net.minecraft.util.EnumHand;

public class HandProgress extends Module {
   public static Slider offhandHeight = new Slider("OffHand", 0.0, 0.5, 1.0, 2);
   public static Slider mainhandHeight = new Slider("MainHand", 0.0, 0.5, 1.0, 2);

   public HandProgress() {
      super("HandProgress", Module.Category.PLAYER, "Allows you to change your hand height");
   }

   @Override
   public void setup() {
      this.addSetting(offhandHeight);
      this.addSetting(mainhandHeight);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         mc.field_71460_t.field_78516_c.field_187467_d = mc.field_71439_g.func_184586_b(EnumHand.MAIN_HAND);
         mc.field_71460_t.field_78516_c.field_187468_e = mc.field_71439_g.func_184586_b(EnumHand.OFF_HAND);
         mc.field_71460_t.field_78516_c.field_187469_f = (float)mainhandHeight.getValue();
         mc.field_71460_t.field_78516_c.field_187471_h = (float)offhandHeight.getValue();
      }
   }
}
