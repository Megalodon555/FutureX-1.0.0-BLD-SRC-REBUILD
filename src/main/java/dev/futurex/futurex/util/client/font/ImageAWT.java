package dev.futurex.futurex.util.client.font;

import dev.futurex.futurex.mixin.MixinInterface;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class ImageAWT implements MixinInterface {
   private static final ArrayList<ImageAWT> activeFontRenderers = new ArrayList<>();
   private static int gcTicks = 0;
   private final Font font;
   private int fontHeight = -1;
   private final ImageAWT.CharLocation[] charLocations;
   private final HashMap<String, FontCache> cachedStrings = new HashMap<>();
   private int textureID = 0;
   private int textureWidth = 0;
   private int textureHeight = 0;

   public static void garbageCollectionTick() {
      if (gcTicks++ > 600) {
         activeFontRenderers.forEach(ImageAWT::collectGarbage);
         gcTicks = 0;
      }
   }

   public ImageAWT(Font font, int startChar, int stopChar) {
      this.font = font;
      this.charLocations = new ImageAWT.CharLocation[stopChar];
      this.renderBitmap(startChar, stopChar);
      activeFontRenderers.add(this);
   }

   public ImageAWT(Font font) {
      this(font, 0, 255);
   }

   private void collectGarbage() {
      long currentTime = System.currentTimeMillis();
      this.cachedStrings.entrySet().stream().filter(entry -> currentTime - entry.getValue().getLastUsage() > 30000L).forEach(entry -> {
         GL11.glDeleteLists(entry.getValue().getDisplayList(), 1);
         entry.getValue().setDeleted(true);
         this.cachedStrings.remove(entry.getKey());
      });
   }

   public int getHeight() {
      return (this.fontHeight - 8) / 2;
   }

   public void drawString(String text, double x, double y, int color) {
      GlStateManager.func_179094_E();
      GlStateManager.func_179139_a(0.25, 0.25, 0.25);
      GL11.glTranslated(x * 2.0, y * 2.0 - 2.0, 0.0);
      GlStateManager.func_179144_i(this.textureID);
      float red = (color >> 16 & 0xFF) / 255.0F;
      float green = (color >> 8 & 0xFF) / 255.0F;
      float blue = (color & 0xFF) / 255.0F;
      float alpha = (color >> 24 & 0xFF) / 255.0F;
      GlStateManager.func_179131_c(red, green, blue, alpha);
      double currX = 0.0;
      FontCache cached = this.cachedStrings.get(text);
      if (cached != null) {
         GL11.glCallList(cached.getDisplayList());
         cached.setLastUsage(System.currentTimeMillis());
         GlStateManager.func_179121_F();
      } else {
         int list = -1;
         boolean assumeNonVolatile = false;
         if (assumeNonVolatile) {
            list = GL11.glGenLists(1);
            GL11.glNewList(list, 4865);
         }

         GL11.glBegin(7);

         for (char ch : text.toCharArray()) {
            if (Character.getNumericValue(ch) >= this.charLocations.length) {
               GL11.glEnd();
               GlStateManager.func_179139_a(4.0, 4.0, 4.0);
               mc.field_71466_p.func_175065_a(String.valueOf(ch), (float)currX * 0.25F + 1.0F, 2.0F, color, false);
               currX += mc.field_71466_p.func_78256_a(String.valueOf(ch)) * 4.0;
               GlStateManager.func_179139_a(0.25, 0.25, 0.25);
               GlStateManager.func_179144_i(this.textureID);
               GlStateManager.func_179131_c(red, green, blue, alpha);
               GL11.glBegin(7);
            } else {
               ImageAWT.CharLocation fontChar;
               if (this.charLocations.length > ch && (fontChar = this.charLocations[ch]) != null) {
                  this.drawChar(fontChar, (float)currX, 0.0F);
                  currX += fontChar.width - 8.0;
               }
            }
         }

         GL11.glEnd();
         if (assumeNonVolatile) {
            this.cachedStrings.put(text, new FontCache(list, System.currentTimeMillis()));
            GL11.glEndList();
         }

         GlStateManager.func_179121_F();
      }
   }

   private void drawChar(ImageAWT.CharLocation ch, float x, float y) {
      float width = ch.width;
      float height = ch.height;
      float srcX = ch.x;
      float srcY = ch.y;
      float renderX = srcX / this.textureWidth;
      float renderY = srcY / this.textureHeight;
      float renderWidth = width / this.textureWidth;
      float renderHeight = height / this.textureHeight;
      GL11.glTexCoord2f(renderX, renderY);
      GL11.glVertex2f(x, y);
      GL11.glTexCoord2f(renderX, renderY + renderHeight);
      GL11.glVertex2f(x, y + height);
      GL11.glTexCoord2f(renderX + renderWidth, renderY + renderHeight);
      GL11.glVertex2f(x + width, y + height);
      GL11.glTexCoord2f(renderX + renderWidth, renderY);
      GL11.glVertex2f(x + width, y);
   }

   private void renderBitmap(int startChar, int stopChar) {
      BufferedImage[] fontImages = new BufferedImage[stopChar];
      int rowHeight = 0;
      int charX = 0;
      int charY = 0;

      for (int targetChar = startChar; targetChar < stopChar; targetChar++) {
         BufferedImage fontImage = this.drawCharToImage((char)targetChar);
         ImageAWT.CharLocation fontChar = new ImageAWT.CharLocation(charX, charY, fontImage.getWidth(), fontImage.getHeight());
         if (fontChar.height > this.fontHeight) {
            this.fontHeight = fontChar.height;
         }

         if (fontChar.height > rowHeight) {
            rowHeight = fontChar.height;
         }

         if (this.charLocations.length > targetChar) {
            this.charLocations[targetChar] = fontChar;
            fontImages[targetChar] = fontImage;
            if ((charX += fontChar.width) > 2048) {
               if (charX > this.textureWidth) {
                  this.textureWidth = charX;
               }

               charX = 0;
               charY += rowHeight;
               rowHeight = 0;
            }
         }
      }

      this.textureHeight = charY + rowHeight;
      BufferedImage bufferedImage = new BufferedImage(this.textureWidth, this.textureHeight, 2);
      Graphics2D graphics2D = (Graphics2D)bufferedImage.getGraphics();
      graphics2D.setFont(this.font);
      graphics2D.setColor(new Color(255, 255, 255, 0));
      graphics2D.fillRect(0, 0, this.textureWidth, this.textureHeight);
      graphics2D.setColor(Color.WHITE);

      for (int targetChar = startChar; targetChar < stopChar; targetChar++) {
         if (fontImages[targetChar] != null && this.charLocations[targetChar] != null) {
            graphics2D.drawImage(fontImages[targetChar], this.charLocations[targetChar].x, this.charLocations[targetChar].y, null);
         }
      }

      this.textureID = TextureUtil.func_110989_a(TextureUtil.func_110996_a(), bufferedImage, true, true);
   }

   private BufferedImage drawCharToImage(char ch) {
      Graphics2D graphics2D = (Graphics2D)new BufferedImage(1, 1, 2).getGraphics();
      graphics2D.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
      graphics2D.setFont(this.font);
      FontMetrics fontMetrics = graphics2D.getFontMetrics();
      int charWidth = fontMetrics.charWidth(ch) + 8;
      if (charWidth <= 8) {
         charWidth = 7;
      }

      int charHeight;
      if ((charHeight = fontMetrics.getHeight() + 3) <= 0) {
         charHeight = this.font.getSize();
      }

      BufferedImage fontImage = new BufferedImage(charWidth, charHeight, 2);
      Graphics2D graphics = (Graphics2D)fontImage.getGraphics();
      graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
      graphics.setFont(this.font);
      graphics.setColor(Color.WHITE);
      graphics.drawString(String.valueOf(ch), 3, 1 + fontMetrics.getAscent());
      return fontImage;
   }

   public int getStringWidth(String text) {
      int width = 0;

      for (int ch : text.toCharArray()) {
         int index = ch < this.charLocations.length ? ch : 3;
         ImageAWT.CharLocation fontChar;
         if (this.charLocations.length > index && (fontChar = this.charLocations[index]) != null) {
            width += fontChar.width - 8;
         }
      }

      return width / 2;
   }

   public Font getFont() {
      return this.font;
   }

   private static class CharLocation {
      private final int x;
      private final int y;
      private final int width;
      private final int height;

      CharLocation(int x, int y, int width, int height) {
         this.x = x;
         this.y = y;
         this.width = width;
         this.height = height;
      }
   }
}
