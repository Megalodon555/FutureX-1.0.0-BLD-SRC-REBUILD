package dev.futurex.futurex.util.player;

import dev.futurex.futurex.event.events.player.MoveEvent;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.util.client.MathUtil;
import java.text.DecimalFormat;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.TextFormatting;

public class MotionUtil implements MixinInterface {
   public static void impressMoveSpeed(MoveEvent event, double speed, float stepHeight) {
      float forward = mc.field_71439_g.field_71158_b.field_192832_b;
      float strafe = mc.field_71439_g.field_71158_b.field_78902_a;
      float yaw = mc.field_71439_g.field_70177_z;
      if (!isMoving()) {
         event.setX(0.0);
         event.setZ(0.0);
      } else if (forward != 0.0F) {
         if (strafe >= 1.0F) {
            yaw += forward > 0.0F ? -45 : 45;
            strafe = 0.0F;
         } else if (strafe <= -1.0F) {
            yaw += forward > 0.0F ? 45 : -45;
            strafe = 0.0F;
         }

         if (forward > 0.0F) {
            forward = 1.0F;
         } else if (forward < 0.0F) {
            forward = -1.0F;
         }
      }

      double sin = Math.sin(Math.toRadians(yaw + 90.0F));
      double cos = Math.cos(Math.toRadians(yaw + 90.0F));
      event.setX(forward * speed * cos + strafe * speed * sin);
      event.setZ(forward * speed * sin - strafe * speed * cos);
      mc.field_71439_g.field_70138_W = stepHeight;
      if (!isMoving()) {
         event.setX(0.0);
         event.setZ(0.0);
      }
   }

   public static void setMoveSpeed(double speed, float stepHeight) {
      Entity currentMover = (Entity)(mc.field_71439_g.func_184218_aH() ? mc.field_71439_g.field_184239_as : mc.field_71439_g);
      float forward = mc.field_71439_g.field_71158_b.field_192832_b;
      float strafe = mc.field_71439_g.field_71158_b.field_78902_a;
      float yaw = mc.field_71439_g.field_70177_z;
      if (!isMoving()) {
         currentMover.field_70159_w = 0.0;
         currentMover.field_70179_y = 0.0;
      } else if (forward != 0.0F) {
         if (strafe >= 1.0F) {
            yaw += forward > 0.0F ? -45 : 45;
            strafe = 0.0F;
         } else if (strafe <= -1.0F) {
            yaw += forward > 0.0F ? 45 : -45;
            strafe = 0.0F;
         }

         if (forward > 0.0F) {
            forward = 1.0F;
         } else if (forward < 0.0F) {
            forward = -1.0F;
         }
      }

      double sin = Math.sin(Math.toRadians(yaw + 90.0F));
      double cos = Math.cos(Math.toRadians(yaw + 90.0F));
      currentMover.field_70159_w = forward * speed * cos + strafe * speed * sin;
      currentMover.field_70179_y = forward * speed * sin - strafe * speed * cos;
      currentMover.field_70138_W = stepHeight;
      if (!isMoving()) {
         currentMover.field_70159_w = 0.0;
         currentMover.field_70179_y = 0.0;
      }
   }

   public static double[] getMoveSpeed(double speed) {
      float forward = mc.field_71439_g.field_71158_b.field_192832_b;
      float strafe = mc.field_71439_g.field_71158_b.field_78902_a;
      float yaw = mc.field_71439_g.field_70177_z;
      if (forward != 0.0F) {
         if (strafe >= 1.0F) {
            yaw += forward > 0.0F ? -45 : 45;
            strafe = 0.0F;
         } else if (strafe <= -1.0F) {
            yaw += forward > 0.0F ? 45 : -45;
            strafe = 0.0F;
         }

         if (forward > 0.0F) {
            forward = 1.0F;
         } else if (forward < 0.0F) {
            forward = -1.0F;
         }
      }

      double sin = Math.sin(Math.toRadians(yaw + 90.0F));
      double cos = Math.cos(Math.toRadians(yaw + 90.0F));
      double motionX = forward * speed * cos + strafe * speed * sin;
      double motionZ = forward * speed * sin - strafe * speed * cos;
      if (!isMoving()) {
         motionX = 0.0;
         motionZ = 0.0;
      }

      return new double[]{motionX, motionZ};
   }

   public static boolean isMoving() {
      return mc.field_71439_g.field_191988_bg != 0.0 || mc.field_71439_g.field_70702_br != 0.0;
   }

   public static String getSpeed() {
      DecimalFormat formatter = new DecimalFormat("#.#");
      double deltaX = mc.field_71439_g.field_70165_t - mc.field_71439_g.field_70169_q;
      double deltaZ = mc.field_71439_g.field_70161_v - mc.field_71439_g.field_70166_s;
      double KMH = MathUtil.roundAvoid(MathHelper.func_76133_a(deltaX * deltaX + deltaZ * deltaZ) / 1000.0F / 1.3888889E-5F, 1);
      String formattedString = formatter.format(KMH);
      if (!formattedString.contains(".")) {
         formattedString = formattedString + ".0";
      }

      return formattedString + TextFormatting.WHITE + " km/h";
   }

   public String format(double input) {
      DecimalFormat formatter = new DecimalFormat("#.#");
      String result = formatter.format(input);
      if (!result.contains(".")) {
         result = result + ".0";
      }

      return result;
   }
}
