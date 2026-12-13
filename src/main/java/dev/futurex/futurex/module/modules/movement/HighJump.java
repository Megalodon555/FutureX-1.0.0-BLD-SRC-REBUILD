package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.slider.Slider;
import net.minecraft.network.play.client.CPacketPlayer.Position;

public class HighJump extends Module {
   public static Checkbox packet = new Checkbox("Packet", true);
   public static Slider height = new Slider("Height", 0.0, 1.5, 10.0, 1);

   public HighJump() {
      super("HighJump", Module.Category.MOVEMENT, "Allows you to jump higher");
   }

   @Override
   public void setup() {
      this.addSetting(packet);
      this.addSetting(height);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (MixinInterface.mc.field_71474_y.field_74314_A.func_151468_f()) {
            MixinInterface.mc.field_71439_g.field_70181_x = height.getValue();
            if (packet.getValue()) {
               MixinInterface.mc
                  .field_71439_g
                  .field_71174_a
                  .func_147297_a(
                     new Position(
                        MixinInterface.mc.field_71439_g.field_70165_t,
                        MixinInterface.mc.field_71439_g.field_70163_u,
                        MixinInterface.mc.field_71439_g.field_70161_v,
                        MixinInterface.mc.field_71439_g.field_70122_E
                     )
                  );
            }
         }
      }
   }
}
