package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import net.minecraft.network.play.client.CPacketPlayer.Position;

public class AirJump extends Module {
   public static Checkbox packet = new Checkbox("Packet", true);

   public AirJump() {
      super("AirJump", Module.Category.MOVEMENT, "Allows you to jump in the air");
   }

   @Override
   public void setup() {
      this.addSetting(packet);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         MixinInterface.mc.field_71439_g.field_70122_E = true;
         if (packet.getValue()) {
            MixinInterface.mc
               .field_71439_g
               .field_71174_a
               .func_147297_a(
                  new Position(
                     MixinInterface.mc.field_71439_g.field_70165_t,
                     MixinInterface.mc.field_71439_g.field_70163_u + 0.41999998688698,
                     MixinInterface.mc.field_71439_g.field_70161_v,
                     true
                  )
               );
            MixinInterface.mc
               .field_71439_g
               .field_71174_a
               .func_147297_a(
                  new Position(
                     MixinInterface.mc.field_71439_g.field_70165_t,
                     MixinInterface.mc.field_71439_g.field_70163_u + 0.7531999805211997,
                     MixinInterface.mc.field_71439_g.field_70161_v,
                     true
                  )
               );
            MixinInterface.mc
               .field_71439_g
               .field_71174_a
               .func_147297_a(
                  new Position(
                     MixinInterface.mc.field_71439_g.field_70165_t,
                     MixinInterface.mc.field_71439_g.field_70163_u + 1.00133597911214,
                     MixinInterface.mc.field_71439_g.field_70161_v,
                     true
                  )
               );
            MixinInterface.mc
               .field_71439_g
               .field_71174_a
               .func_147297_a(
                  new Position(
                     MixinInterface.mc.field_71439_g.field_70165_t,
                     MixinInterface.mc.field_71439_g.field_70163_u + 1.16610926093821,
                     MixinInterface.mc.field_71439_g.field_70161_v,
                     true
                  )
               );
         }
      }
   }
}
