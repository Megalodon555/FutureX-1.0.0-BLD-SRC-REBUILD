package dev.futurex.futurex.util.client.color;

import dev.futurex.futurex.module.modules.client.Colors;
import java.awt.Color;

public class ThemeColor {
   public static int COLOR;
   public static Color RAW;
   public static int BRIGHT;
   public static int GRAY;

   public static void updateColors() {
      GRAY = ColorUtil.toRGBA(112, 112, 112, 255);
      BRIGHT = Colors.rainbow.getValue()
         ? ColorUtil.rainbow(1L)
         : ColorUtil.toRGBA(Colors.clientPicker.getColor().getRed(), Colors.clientPicker.getColor().getGreen(), Colors.clientPicker.getColor().getBlue(), 255);
      COLOR = Colors.rainbow.getValue() ? ColorUtil.rainbow(1L) : Colors.clientPicker.getColor().getRGB();
      RAW = Colors.clientPicker.getColor();
   }
}
