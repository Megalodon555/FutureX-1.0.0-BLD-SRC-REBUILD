package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import net.minecraft.client.settings.KeyBinding;

public class AutoJump extends Module {
   public AutoJump() {
      super("AutoJump", Module.Category.MOVEMENT, "Automatically jumps");
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         KeyBinding.func_74510_a(MixinInterface.mc.field_71474_y.field_74314_A.func_151463_i(), true);
      }
   }
}
