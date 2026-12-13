package dev.futurex.futurex.util.render;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.util.client.color.ColorUtil;
import dev.futurex.futurex.util.player.MotionUtil;
import dev.futurex.futurex.util.render.builder.Render2DBuilder;
import java.awt.Color;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager.DestFactor;
import net.minecraft.client.renderer.GlStateManager.SourceFactor;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;

public class Render2DUtil implements MixinInterface {
   public static void drawRect(
      int left,
      double top,
      int right,
      double bottom,
      int borderWidth,
      int insideColor,
      int borderColor,
      boolean scissor,
      Render2DBuilder.Render2DMode render2DMode
   ) {
      if (scissor) {
         Render2DBuilder.prepareScissor(left, top, right, bottom);
         GL11.glEnable(3089);
      }

      switch (render2DMode) {
         case Normal:
            drawRectBase(left, top, right, bottom, insideColor);
            break;
         case Border:
            drawBorderedRect(left, top, right, bottom, borderWidth, new Color(0, 0, 0, 0).getRGB(), borderColor);
            break;
         case Both:
            drawBorderedRect(left, top, right, bottom, borderWidth, insideColor, borderColor);
      }

      if (scissor) {
         GL11.glDisable(3089);
      }
   }

   public static void drawRect(
      int left,
      double top,
      double right,
      double bottom,
      int borderWidth,
      int insideColor,
      int borderColor,
      boolean scissor,
      Render2DBuilder.Render2DMode render2DMode
   ) {
      if (scissor) {
         Render2DBuilder.prepareScissor(left, top, (int)right, bottom);
         GL11.glEnable(3089);
      }

      switch (render2DMode) {
         case Normal:
            drawRectBase(left, top, right, bottom, insideColor);
            break;
         case Border:
            drawBorderedRect(left, top, (int)right, bottom, borderWidth, new Color(0, 0, 0, 0).getRGB(), borderColor);
            break;
         case Both:
            drawBorderedRect(left, top, (int)right, bottom, borderWidth, insideColor, borderColor);
      }

      if (scissor) {
         GL11.glDisable(3089);
      }
   }

   public static void drawBorderedRect(int left, double top, int right, double bottom, int borderWidth, int insideColor, int borderColor) {
      drawRectBase(left + borderWidth, top + borderWidth, right - borderWidth, bottom - borderWidth, insideColor);
      drawRectBase(left, top + borderWidth, left + borderWidth, bottom - borderWidth, borderColor);
      drawRectBase(right - borderWidth, top + borderWidth, right, bottom - borderWidth, borderColor);
      drawRectBase(left, top, right, top + borderWidth, borderColor);
      drawRectBase(left, bottom - borderWidth, right, bottom, borderColor);
   }

   public static void drawBorder(int left, int top, int right, int bottom, int borderWidth, int color) {
      drawRectBase(left, (double)(top + borderWidth), left + borderWidth, (double)(bottom - borderWidth), color);
      drawRectBase(right - borderWidth, (double)(top + borderWidth), right, (double)(bottom - borderWidth), color);
      drawRectBase(left, (double)top, right, (double)(top + borderWidth), color);
      drawRectBase(left, (double)(bottom - borderWidth), right, (double)bottom, color);
   }

   public static void drawRectBase(int left, double top, double right, double bottom, int color) {
      if (left < right) {
         double side = left;
         left = (int)right;
         right = (int)side;
      }

      if (top < bottom) {
         double side = top;
         top = bottom;
         bottom = side;
      }

      GlStateManager.func_179147_l();
      GlStateManager.func_179090_x();
      GlStateManager.func_187428_a(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO);
      GlStateManager.func_179131_c((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, (color >> 24 & 0xFF) / 255.0F);
      RenderUtil.bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181705_e);
      RenderUtil.bufferbuilder.func_181662_b(left, bottom, 0.0).func_181675_d();
      RenderUtil.bufferbuilder.func_181662_b(right, bottom, 0.0).func_181675_d();
      RenderUtil.bufferbuilder.func_181662_b(right, top, 0.0).func_181675_d();
      RenderUtil.bufferbuilder.func_181662_b(left, top, 0.0).func_181675_d();
      RenderUtil.tessellator.func_78381_a();
      GlStateManager.func_179098_w();
      GlStateManager.func_179084_k();
   }

   public static void drawRectBase(int left, double top, int right, double bottom, int color) {
      if (left < right) {
         double side = left;
         left = right;
         right = (int)side;
      }

      if (top < bottom) {
         double side = top;
         top = bottom;
         bottom = side;
      }

      GlStateManager.func_179147_l();
      GlStateManager.func_179090_x();
      GlStateManager.func_187428_a(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO);
      GlStateManager.func_179131_c((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, (color >> 24 & 0xFF) / 255.0F);
      RenderUtil.bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181705_e);
      RenderUtil.bufferbuilder.func_181662_b(left, bottom, 0.0).func_181675_d();
      RenderUtil.bufferbuilder.func_181662_b(right, bottom, 0.0).func_181675_d();
      RenderUtil.bufferbuilder.func_181662_b(right, top, 0.0).func_181675_d();
      RenderUtil.bufferbuilder.func_181662_b(left, top, 0.0).func_181675_d();
      RenderUtil.tessellator.func_78381_a();
      GlStateManager.func_179098_w();
      GlStateManager.func_179084_k();
   }

   public static void drawCircle(int x, int y, double radius, int color) {
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glEnable(2848);
      GL11.glBlendFunc(770, 771);
      GL11.glColor4f((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, (color >> 24 & 0xFF) / 255.0F);
      GL11.glBegin(2);

      for (int i = 0; i <= 360; i++) {
         GL11.glVertex2d(x + Math.sin(i * Math.PI / 180.0) * radius, y + Math.cos(i * Math.PI / 180.0) * radius);
      }

      GL11.glEnd();
      GL11.glDisable(2848);
      GL11.glEnable(3553);
      GL11.glDisable(3042);
   }

   public static void drawFilledCircle(int x, int y, double radius, int color) {
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glEnable(2848);
      GL11.glBlendFunc(770, 771);
      GL11.glColor4f((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, (color >> 24 & 0xFF) / 255.0F);
      GL11.glBegin(6);

      for (int i = 0; i <= 360; i++) {
         GL11.glVertex2d(x + Math.sin(i * Math.PI / 180.0) * radius, y + Math.cos(i * Math.PI / 180.0) * radius);
      }

      GL11.glEnd();
      GL11.glDisable(2848);
      GL11.glEnable(3553);
      GL11.glDisable(3042);
   }

   public static void drawTriangle(double x, double y, float rotation, int color) {
      GL11.glPushMatrix();
      GL11.glScaled(0.5, 0.5, 0.5);
      GL11.glTranslated(x, y, 0.0);
      GL11.glColor4f((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, (color >> 24 & 0xFF) / 255.0F);
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glEnable(2848);
      GL11.glBlendFunc(770, 771);
      GL11.glBegin(4);
      GL11.glVertex2d(0.0, 6.0);
      GL11.glVertex2d(3.0, -2.0);
      GL11.glVertex2d(-3.0, -2.0);
      GL11.glEnd();
      GL11.glDisable(2848);
      GL11.glEnable(2848);
      GL11.glDisable(3553);
      GL11.glRotatef(rotation, 0.0F, 0.0F, 1.0F);
      GL11.glPopMatrix();
   }

   public static void drawHitMarkers(Color color) {
      int screenWidth = new ScaledResolution(mc).func_78326_a();
      int screenHeight = new ScaledResolution(mc).func_78328_b();
      drawLine(
         screenWidth / 2.0F - 4.0F,
         screenHeight / 2.0F - 4.0F,
         screenWidth / 2.0F - 8.0F,
         screenHeight / 2.0F - 8.0F,
         0.75F,
         ColorUtil.toRGBA(color.getRed(), color.getGreen(), color.getBlue(), 255)
      );
      drawLine(
         screenWidth / 2.0F + 4.0F,
         screenHeight / 2.0F - 4.0F,
         screenWidth / 2.0F + 8.0F,
         screenHeight / 2.0F - 8.0F,
         0.75F,
         ColorUtil.toRGBA(color.getRed(), color.getGreen(), color.getBlue(), 255)
      );
      drawLine(
         screenWidth / 2.0F - 4.0F,
         screenHeight / 2.0F + 4.0F,
         screenWidth / 2.0F - 8.0F,
         screenHeight / 2.0F + 8.0F,
         0.75F,
         ColorUtil.toRGBA(color.getRed(), color.getGreen(), color.getBlue(), 255)
      );
      drawLine(
         screenWidth / 2.0F + 4.0F,
         screenHeight / 2.0F + 4.0F,
         screenWidth / 2.0F + 8.0F,
         screenHeight / 2.0F + 8.0F,
         0.75F,
         ColorUtil.toRGBA(color.getRed(), color.getGreen(), color.getBlue(), 255)
      );
   }

   public static void drawCrosshairs(double separation, double bend, double width, double thickness, boolean dynamic, int color) {
      int screenWidth = new ScaledResolution(mc).func_78326_a();
      int screenHeight = new ScaledResolution(mc).func_78328_b();
      separation += MotionUtil.isMoving() && dynamic ? 1.0 : 0.0;
      drawLine(
         (float)(screenWidth / 2 - separation),
         (float)(screenHeight / 2 - bend / 2.0),
         (float)(screenWidth / 2 - separation - width),
         (float)(screenHeight / 2 - bend / 2.0),
         (int)thickness,
         color
      );
      drawLine(
         (float)(screenWidth / 2 + separation),
         (float)(screenHeight / 2 - bend / 2.0),
         (float)(screenWidth / 2 + separation + width),
         (float)(screenHeight / 2 + bend / 2.0),
         (int)thickness,
         color
      );
      drawLine(
         (float)(screenWidth / 2 - bend / 2.0),
         (float)(screenHeight / 2 - separation),
         (float)(screenWidth / 2 - bend / 2.0),
         (float)(screenHeight / 2 - separation - width),
         (int)thickness,
         color
      );
      drawLine(
         (float)(screenWidth / 2 - bend / 2.0),
         (float)(screenHeight / 2 + separation),
         (float)(screenWidth / 2 + bend / 2.0),
         (float)(screenHeight / 2 + separation + width),
         (int)thickness,
         color
      );
   }

   public static void drawLine(float x, float y, float x1, float y1, float thickness, int color) {
      GlStateManager.func_179094_E();
      GlStateManager.func_179090_x();
      GlStateManager.func_179147_l();
      GlStateManager.func_179118_c();
      GlStateManager.func_179120_a(770, 771, 0, 1);
      GlStateManager.func_179103_j(7425);
      GL11.glLineWidth(thickness);
      GL11.glEnable(2848);
      GL11.glHint(3154, 4354);
      RenderUtil.bufferbuilder.func_181668_a(3, DefaultVertexFormats.field_181706_f);
      RenderUtil.bufferbuilder
         .func_181662_b(x, y, 0.0)
         .func_181666_a((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, (color >> 24 & 0xFF) / 255.0F)
         .func_181675_d();
      RenderUtil.bufferbuilder
         .func_181662_b(x1, y1, 0.0)
         .func_181666_a((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, (color >> 24 & 0xFF) / 255.0F)
         .func_181675_d();
      RenderUtil.tessellator.func_78381_a();
      GlStateManager.func_179103_j(7424);
      GL11.glDisable(2848);
      GlStateManager.func_179084_k();
      GlStateManager.func_179141_d();
      GlStateManager.func_179098_w();
      GlStateManager.func_179121_F();
   }

   public static void drawEntityOnScreen(int posX, int posY, int scale, float mouseY, EntityLivingBase ent) {
      GlStateManager.func_179142_g();
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(posX, posY, 50.0F);
      GlStateManager.func_179152_a(-scale, scale, scale);
      GlStateManager.func_179114_b(180.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.func_179114_b(135.0F, 0.0F, 1.0F, 0.0F);
      RenderHelper.func_74519_b();
      GlStateManager.func_179114_b(-135.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.func_179114_b(-((float)Math.atan(mouseY / 40.0F)) * 20.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.func_179109_b(0.0F, 0.0F, 0.0F);
      mc.func_175598_ae().func_178631_a(180.0F);
      mc.func_175598_ae().func_178633_a(false);
      mc.func_175598_ae().func_188391_a(ent, 0.0, 0.0, 0.0, 0.0F, 1.0F, false);
      mc.func_175598_ae().func_178633_a(true);
      GlStateManager.func_179121_F();
      RenderHelper.func_74518_a();
      GlStateManager.func_179101_C();
      GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
      GlStateManager.func_179090_x();
      GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
   }

   public static void drawPickerBase(int pickerX, int pickerY, int pickerWidth, int pickerHeight, float red, float green, float blue, float alpha) {
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glShadeModel(7425);
      GL11.glBegin(9);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      GL11.glVertex2f(pickerX, pickerY);
      GL11.glVertex2f(pickerX, pickerY + pickerHeight);
      GL11.glColor4f(red, green, blue, alpha);
      GL11.glVertex2f(pickerX + pickerWidth, pickerY + pickerHeight);
      GL11.glVertex2f(pickerX + pickerWidth, pickerY);
      GL11.glEnd();
      GL11.glDisable(3008);
      GL11.glBegin(9);
      GL11.glColor4f(0.0F, 0.0F, 0.0F, 0.0F);
      GL11.glVertex2f(pickerX, pickerY);
      GL11.glColor4f(0.0F, 0.0F, 0.0F, 1.0F);
      GL11.glVertex2f(pickerX, pickerY + pickerHeight);
      GL11.glVertex2f(pickerX + pickerWidth, pickerY + pickerHeight);
      GL11.glColor4f(0.0F, 0.0F, 0.0F, 0.0F);
      GL11.glVertex2f(pickerX + pickerWidth, pickerY);
      GL11.glEnd();
      GL11.glEnable(3008);
      GL11.glShadeModel(7424);
      GL11.glEnable(3553);
      GL11.glDisable(3042);
   }

   public static void gradient(int minX, int minY, int maxX, int maxY, int startColor, int endColor, boolean left) {
      if (left) {
         GL11.glEnable(3042);
         GL11.glDisable(3553);
         GL11.glBlendFunc(770, 771);
         GL11.glShadeModel(7425);
         GL11.glBegin(9);
         GL11.glColor4f((startColor >> 16 & 0xFF) / 255.0F, (startColor >> 8 & 0xFF) / 255.0F, (startColor & 0xFF) / 255.0F, (startColor >> 24 & 0xFF) / 255.0F);
         GL11.glVertex2f(minX, minY);
         GL11.glVertex2f(minX, maxY);
         GL11.glColor4f((endColor >> 16 & 0xFF) / 255.0F, (endColor >> 8 & 0xFF) / 255.0F, (endColor & 0xFF) / 255.0F, (endColor >> 24 & 0xFF) / 255.0F);
         GL11.glVertex2f(maxX, maxY);
         GL11.glVertex2f(maxX, minY);
         GL11.glEnd();
         GL11.glShadeModel(7424);
         GL11.glEnable(3553);
         GL11.glDisable(3042);
      } else {
         drawGradientRect(minX, minY, maxX, maxY, startColor, endColor);
      }
   }

   public static void drawGradientRect(int left, int top, int right, int bottom, int startColor, int endColor) {
      GlStateManager.func_179090_x();
      GlStateManager.func_179147_l();
      GlStateManager.func_179118_c();
      GlStateManager.func_187428_a(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO);
      GlStateManager.func_179103_j(7425);
      RenderUtil.bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181706_f);
      RenderUtil.bufferbuilder
         .func_181662_b(right, top, 0.0)
         .func_181666_a((startColor >> 16 & 0xFF) / 255.0F, (startColor >> 8 & 0xFF) / 255.0F, (startColor & 0xFF) / 255.0F, (startColor >> 24 & 0xFF) / 255.0F)
         .func_181675_d();
      RenderUtil.bufferbuilder
         .func_181662_b(left, top, 0.0)
         .func_181666_a((startColor >> 16 & 0xFF) / 255.0F, (startColor >> 8 & 0xFF) / 255.0F, (startColor & 0xFF) / 255.0F, (startColor >> 24 & 0xFF) / 255.0F)
         .func_181675_d();
      RenderUtil.bufferbuilder
         .func_181662_b(left, bottom, 0.0)
         .func_181666_a((endColor >> 16 & 0xFF) / 255.0F, (endColor >> 8 & 0xFF) / 255.0F, (endColor & 0xFF) / 255.0F, (endColor >> 24 & 0xFF) / 255.0F)
         .func_181675_d();
      RenderUtil.bufferbuilder
         .func_181662_b(right, bottom, 0.0)
         .func_181666_a((endColor >> 16 & 0xFF) / 255.0F, (endColor >> 8 & 0xFF) / 255.0F, (endColor & 0xFF) / 255.0F, (endColor >> 24 & 0xFF) / 255.0F)
         .func_181675_d();
      RenderUtil.tessellator.func_78381_a();
      GlStateManager.func_179103_j(7424);
      GlStateManager.func_179084_k();
      GlStateManager.func_179141_d();
      GlStateManager.func_179098_w();
   }

   public static void drawLeftGradientRect(int left, int top, int right, int bottom, int startColor, int endColor) {
      GlStateManager.func_179090_x();
      GlStateManager.func_179147_l();
      GlStateManager.func_179118_c();
      GlStateManager.func_187428_a(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO);
      GlStateManager.func_179103_j(7425);
      RenderUtil.bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181706_f);
      RenderUtil.bufferbuilder
         .func_181662_b(right, top, 0.0)
         .func_181666_a((endColor >> 24 & 0xFF) / 255.0F, (endColor >> 16 & 0xFF) / 255.0F, (endColor >> 8 & 0xFF) / 255.0F, (endColor >> 24 & 0xFF) / 255.0F)
         .func_181675_d();
      RenderUtil.bufferbuilder
         .func_181662_b(left, top, 0.0)
         .func_181666_a((startColor >> 16 & 0xFF) / 255.0F, (startColor >> 8 & 0xFF) / 255.0F, (startColor & 0xFF) / 255.0F, (startColor >> 24 & 0xFF) / 255.0F)
         .func_181675_d();
      RenderUtil.bufferbuilder
         .func_181662_b(left, bottom, 0.0)
         .func_181666_a((startColor >> 16 & 0xFF) / 255.0F, (startColor >> 8 & 0xFF) / 255.0F, (startColor & 0xFF) / 255.0F, (startColor >> 24 & 0xFF) / 255.0F)
         .func_181675_d();
      RenderUtil.bufferbuilder
         .func_181662_b(right, bottom, 0.0)
         .func_181666_a((endColor >> 24 & 0xFF) / 255.0F, (endColor >> 16 & 0xFF) / 255.0F, (endColor >> 8 & 0xFF) / 255.0F, (endColor >> 24 & 0xFF) / 255.0F)
         .func_181675_d();
      RenderUtil.tessellator.func_78381_a();
      GlStateManager.func_179103_j(7424);
      GlStateManager.func_179084_k();
      GlStateManager.func_179141_d();
      GlStateManager.func_179098_w();
   }
}
