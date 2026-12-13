package dev.futurex.futurex.util.client.color;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.modules.client.Colors;
import java.awt.Color;

public abstract class ColorUtil implements MixinInterface {
   public static int rainbow(long offset) {
      float hue = (float)(
         (System.currentTimeMillis() * (Colors.speed.getValue() / 10.0) + offset * 500L)
            % (30000.0 / (Colors.difference.getValue() / 100.0))
            / (30000.0 / (Colors.difference.getValue() / 20.0))
      );
      int rgb = Color.HSBtoRGB(hue, (float)Colors.saturation.getValue(), (float)Colors.brightness.getValue());
      int red = rgb >> 16 & 0xFF;
      int green = rgb >> 8 & 0xFF;
      int blue = rgb & 0xFF;
      return toRGBA(red, green, blue, Colors.clientPicker.getColor().getAlpha());
   }

   public static Color staticRainbow() {
      float hue = (float)(System.currentTimeMillis() % 11520L) / 12000.0F;
      int rgb = Color.HSBtoRGB(hue, 1.0F, 1.0F);
      int red = rgb >> 16 & 0xFF;
      int green = rgb >> 8 & 0xFF;
      int blue = rgb & 0xFF;
      return new Color(red, green, blue);
   }

   public static Color dynamicRainbow(long offset, float brightness, int speed) {
      float hue = (float)(System.nanoTime() + offset * speed) / 1.0E10F % 1.0F;
      int color = (int)Long.parseLong(Integer.toHexString(Color.HSBtoRGB(hue, brightness, 1.0F)), 16);
      return new Color(
         new Color(color).getRed() / 255.0F, new Color(color).getGreen() / 255.0F, new Color(color).getBlue() / 255.0F, new Color(color).getAlpha() / 255.0F
      );
   }

   public static Color alphaIntegrate(Color color, float alpha) {
      float red = color.getRed() / 255.0F;
      float green = color.getGreen() / 255.0F;
      float blue = color.getBlue() / 255.0F;
      return new Color(red, green, blue, alpha);
   }

   public static Color alphaStep(Color color, int index, int count) {
      float[] hsb = new float[3];
      Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), hsb);
      float brightness = Math.abs(((float)(System.currentTimeMillis() % 2000L) / 1000.0F + (float)index / count * 2.0F) % 2.0F - 1.0F);
      brightness = 0.5F + 0.5F * brightness;
      hsb[2] = brightness % 2.0F;
      return new Color(Color.HSBtoRGB(hsb[0], hsb[1], hsb[2]));
   }

   public static int toRGBA(int r, int g, int b, int a) {
      return (r << 16) + (g << 8) + b + (a << 24);
   }
}
