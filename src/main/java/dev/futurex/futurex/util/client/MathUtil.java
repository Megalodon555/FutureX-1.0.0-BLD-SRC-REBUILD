package dev.futurex.futurex.util.client;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class MathUtil {
   public static double roundDouble(double number, int scale) {
      BigDecimal bd = new BigDecimal(number);
      bd = bd.setScale(scale, RoundingMode.HALF_UP);
      return bd.doubleValue();
   }

   public static double roundAvoid(double value, int places) {
      double scale = Math.pow(10.0, places);
      return Math.round(value * scale) / scale;
   }

   public static int roundUp(double value) {
      double difference = 1.0 - value;
      return (int)(value + difference);
   }

   public static float clamp(float val, float min, float max) {
      if (val <= min) {
         val = min;
      }

      if (val >= max) {
         val = max;
      }

      return val;
   }
}
