package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import net.minecraft.client.settings.KeyBinding;

public class AutoWalk extends Module {
   public AutoWalk() {
      super("AutoWalk", Module.Category.MOVEMENT, "Automatically walks");
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         KeyBinding.func_74510_a(MixinInterface.mc.field_71474_y.field_74351_w.func_151463_i(), true);
      }
   }
}
