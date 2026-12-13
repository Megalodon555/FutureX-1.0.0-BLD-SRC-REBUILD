package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.mode.Mode;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;

public class FullBright extends Module {
   public static Mode mode = new Mode("Mode", "Gamma", "Potion");
   float oldBright;

   public FullBright() {
      super("FullBright", Module.Category.RENDER, "Adjusts light levels");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (mode.getValue() == 1) {
            mc.field_71439_g.func_70690_d(new PotionEffect(new PotionEffect(MobEffects.field_76439_r, 80950, 1, false, false)));
         }
      }
   }

   @Override
   public void onEnable() {
      if (!this.nullCheck()) {
         this.oldBright = mc.field_71474_y.field_74333_Y;
         if (mode.getValue() == 0) {
            mc.field_71474_y.field_74333_Y = 100.0F;
         }
      }
   }

   @Override
   public void onDisable() {
      mc.field_71439_g.func_184589_d(MobEffects.field_76439_r);
      if (mode.getValue() == 0) {
         mc.field_71474_y.field_74333_Y = this.oldBright;
      }
   }
}
