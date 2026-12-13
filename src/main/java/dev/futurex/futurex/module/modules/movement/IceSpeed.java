package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.slider.Slider;
import net.minecraft.init.Blocks;

public class IceSpeed extends Module {
   public static Slider slipperiness = new Slider("Slipperiness", 0.0, 0.0, 1.0, 2);

   public IceSpeed() {
      super("IceSpeed", Module.Category.MOVEMENT, "Reduces the slipperiness of ice");
   }

   @Override
   public void setup() {
      this.addSetting(slipperiness);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         Blocks.field_150432_aD.field_149765_K = (float)slipperiness.getValue();
         Blocks.field_150403_cj.field_149765_K = (float)slipperiness.getValue();
         Blocks.field_185778_de.field_149765_K = (float)slipperiness.getValue();
      }
   }

   @Override
   public void onDisable() {
      Blocks.field_150432_aD.field_149765_K = 0.98F;
      Blocks.field_150403_cj.field_149765_K = 0.98F;
      Blocks.field_185778_de.field_149765_K = 0.98F;
   }
}
