package dev.futurex.futurex.util.player;

import dev.futurex.futurex.mixin.MixinInterface;
import net.minecraft.init.Items;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.util.EnumHand;

public class FlightUtil implements MixinInterface {
   public static void horizontalFlight(double speed) {
      MotionUtil.setMoveSpeed(speed, 0.6F);
   }

   public static void fireworkElytra(double rotation) {
      if (mc.field_71474_y.field_74314_A.func_151470_d() || mc.field_71439_g.field_70125_A >= rotation) {
         InventoryUtil.switchToSlot(Items.field_151152_bP);
         mc.field_71439_g.field_71174_a.func_147297_a(new CPacketPlayerTryUseItem(EnumHand.MAIN_HAND));
      }
   }

   public static void freezeFlight(double fallSpeed, double yOffset) {
      if (mc.field_71439_g.field_184239_as == null) {
         mc.field_71439_g.field_70159_w = 0.0;
         mc.field_71439_g.field_70181_x = 0.0;
         mc.field_71439_g.field_70179_y = 0.0;
         mc.field_71439_g.func_70016_h(0.0, 0.0, 0.0);
         mc.field_71439_g.func_70107_b(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u - fallSpeed + yOffset, mc.field_71439_g.field_70161_v);
      } else {
         mc.field_71439_g.field_184239_as.field_70159_w = 0.0;
         mc.field_71439_g.field_184239_as.field_70181_x = 0.0;
         mc.field_71439_g.field_184239_as.field_70179_y = 0.0;
         mc.field_71439_g.field_184239_as.func_70016_h(0.0, 0.0, 0.0);
         mc.field_71439_g
            .field_184239_as
            .func_70107_b(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u - fallSpeed + yOffset, mc.field_71439_g.field_70161_v);
      }
   }
}
