package dev.futurex.futurex.util.render;

import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.modules.client.ClientFont;
import dev.futurex.futurex.util.client.font.FontRender;
import dev.futurex.futurex.util.world.Timer;
import java.awt.Font;
import java.io.InputStream;

public class FontUtil implements MixinInterface {
   public static FontRender verdana = null;
   public static FontRender lato = null;
   public static FontRender ubuntu = null;
   public static FontRender comfortaa = null;
   public static FontRender comicsans = null;
   public static Timer cursorTimer = new Timer();
   public static boolean blink = false;

   public void load() {
      try {
         lato = new FontRender(getFont("Lato.ttf", (float)ClientFont.scale.getValue()));
         comfortaa = new FontRender(getFont("comfortaa.ttf", (float)ClientFont.scale.getValue()));
         comicsans = new FontRender(getFont("comic-sans.ttf", (float)ClientFont.scale.getValue()));
         verdana = new FontRender(getFont("Verdana.ttf", (float)ClientFont.scale.getValue()));
         ubuntu = new FontRender(getFont("Ubuntu.ttf", (float)ClientFont.scale.getValue()));
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   private static Font getFont(String fontName, float size) {
      try {
         InputStream inputStream = FontUtil.class.getResourceAsStream("/assets/futurex/fonts/" + fontName);
         Font awtClientFont = Font.createFont(0, inputStream);
         awtClientFont = awtClientFont.deriveFont(0, size);
         inputStream.close();
         return awtClientFont;
      } catch (Exception var4) {
         var4.printStackTrace();
         return new Font("default", 0, (int)size);
      }
   }

   public FontRender getCustomFont() {
      switch (ClientFont.family.getValue()) {
         case 0:
            return lato;
         case 1:
            return ubuntu;
         case 2:
            return verdana;
         case 3:
            return comfortaa;
         case 4:
            return comicsans;
         default:
            return lato;
      }
   }

   public static void drawString(String text, float x, float y, int color) {
      if (ModuleManager.getModuleByName("Font").isEnabled()) {
         if (ClientFont.shadow.getValue()) {
            FutureX.fontManager.getCustomFont().func_175063_a(text, x, y, color);
         } else {
            FutureX.fontManager.getCustomFont().func_78276_b(text, (int)x, (int)y, color);
         }
      } else if (ClientFont.shadow.getValue()) {
         mc.field_71466_p.func_175063_a(text, x, y, color);
      } else {
         mc.field_71466_p.func_78276_b(text, (int)x, (int)y, color);
      }
   }

   public static int getString(String text, float x, float y, int color) {
      if (ModuleManager.getModuleByName("Font").isEnabled()) {
         return ClientFont.shadow.getValue()
            ? FutureX.fontManager.getCustomFont().func_175063_a(text, x, y, color)
            : FutureX.fontManager.getCustomFont().func_78276_b(text, (int)x, (int)y, color);
      } else {
         return ClientFont.shadow.getValue() ? mc.field_71466_p.func_175063_a(text, x, y, color) : mc.field_71466_p.func_78276_b(text, (int)x, (int)y, color);
      }
   }

   public static float getStringWidth(String text) {
      return ModuleManager.getModuleByName("Font").isEnabled()
         ? FutureX.fontManager.getCustomFont().func_78256_a(text)
         : mc.field_71466_p.func_78256_a(text) + 4;
   }

   public static float getFontHeight() {
      return ModuleManager.getModuleByName("Font").isEnabled() ? FutureX.fontManager.getCustomFont().field_78288_b : mc.field_71466_p.field_78288_b;
   }

   public static float getTextWidth(String text) {
      return ModuleManager.getModuleByName("Font").isEnabled()
         ? FutureX.fontManager.getCustomFont().func_78256_a(text)
         : mc.field_71466_p.func_78256_a(text);
   }

   public static boolean isCursorVisible() {
      if (cursorTimer.passed(500L, Timer.Format.System)) {
         cursorTimer.reset();
         blink = !blink;
      }

      return blink;
   }

   public static void drawInsertionPoint(float x, float y, int color) {
      if (isCursorVisible()) {
         Render2DUtil.drawRectBase((int)x, y, x + 1.0, y + getFontHeight(), color);
      }
   }

   public static String insertionPoint() {
      return isCursorVisible() ? "|" : "";
   }
}
