package dev.futurex.futurex.util.render;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.modules.render.NameTags;
import dev.futurex.futurex.util.client.color.ColorUtil;
import dev.futurex.futurex.util.render.builder.RenderBuilder;
import java.awt.Color;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.opengl.GL11;

public class RenderUtil implements MixinInterface {
   public static ICamera camera = new Frustum();
   public static Tessellator tessellator = Tessellator.func_178181_a();
   public static BufferBuilder bufferbuilder = tessellator.func_178180_c();

   public static void drawBoxBlockPos(BlockPos blockPos, double height, double length, double width, Color color, RenderBuilder.RenderMode renderMode) {
      AxisAlignedBB axisAlignedBB = new AxisAlignedBB(
         blockPos.func_177958_n() - mc.func_175598_ae().field_78730_l,
         blockPos.func_177956_o() - mc.func_175598_ae().field_78731_m,
         blockPos.func_177952_p() - mc.func_175598_ae().field_78728_n,
         blockPos.func_177958_n() + 1 - mc.func_175598_ae().field_78730_l,
         blockPos.func_177956_o() + 1 - mc.func_175598_ae().field_78731_m,
         blockPos.func_177952_p() + 1 - mc.func_175598_ae().field_78728_n
      );
      RenderBuilder.glSetup();
      switch (renderMode) {
         case Fill:
            drawSelectionBox(axisAlignedBB, height, length, width, color);
            break;
         case Outline:
            drawSelectionBoundingBox(axisAlignedBB, height, length, width, new Color(color.getRed(), color.getGreen(), color.getBlue(), 144));
            break;
         case Both:
            drawSelectionBox(axisAlignedBB, height, length, width, color);
            drawSelectionBoundingBox(axisAlignedBB, height, length, width, new Color(color.getRed(), color.getGreen(), color.getBlue(), 144));
            break;
         case Glow:
            RenderBuilder.glPrepare();
            drawSelectionGlowFilledBox(axisAlignedBB, height, length, width, color, new Color(color.getRed(), color.getGreen(), color.getBlue(), 0));
            RenderBuilder.glRestore();
            break;
         case Claw:
            drawClawBox(axisAlignedBB, height, length, width, new Color(color.getRed(), color.getGreen(), color.getBlue(), 255));
      }

      RenderBuilder.glRelease();
   }

   public static void drawBox(AxisAlignedBB axisAlignedBB, double height, double length, double width, Color color, RenderBuilder.RenderMode renderMode) {
      RenderBuilder.glSetup();
      switch (renderMode) {
         case Fill:
            drawSelectionBox(axisAlignedBB, height, length, width, color);
            break;
         case Outline:
            drawSelectionBoundingBox(axisAlignedBB, height, length, width, color);
            break;
         case Both:
            drawSelectionBox(axisAlignedBB, height, length, width, color);
            drawSelectionBoundingBox(axisAlignedBB, height, length, width, color);
            break;
         case Glow:
            RenderBuilder.glPrepare();
            drawSelectionGlowFilledBox(axisAlignedBB, height, length, width, color, new Color(color.getRed(), color.getGreen(), color.getBlue(), 0));
            RenderBuilder.glRestore();
            break;
         case Claw:
            drawClawBox(axisAlignedBB, height, length, width, color);
      }

      RenderBuilder.glRelease();
   }

   public static void drawSelectionBox(AxisAlignedBB axisAlignedBB, double height, double length, double width, Color color) {
      bufferbuilder.func_181668_a(5, DefaultVertexFormats.field_181706_f);
      addChainedFilledBoxVertices(
         bufferbuilder,
         axisAlignedBB.field_72340_a,
         axisAlignedBB.field_72338_b,
         axisAlignedBB.field_72339_c,
         axisAlignedBB.field_72336_d + length,
         axisAlignedBB.field_72337_e + height,
         axisAlignedBB.field_72334_f + width,
         color
      );
      tessellator.func_78381_a();
   }

   public static void addChainedFilledBoxVertices(
      BufferBuilder builder, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, Color color
   ) {
      builder.func_181662_b(minX, minY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(minX, minY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(minX, minY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(minX, minY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(minX, maxY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(minX, maxY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(minX, maxY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(minX, minY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(maxX, maxY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(maxX, minY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(maxX, minY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(maxX, minY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(maxX, maxY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(maxX, maxY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(maxX, maxY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(maxX, minY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(minX, maxY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(minX, minY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(minX, minY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(maxX, minY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(minX, minY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(maxX, minY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(maxX, minY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(minX, maxY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(minX, maxY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(minX, maxY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(maxX, maxY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(maxX, maxY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(maxX, maxY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      builder.func_181662_b(maxX, maxY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
   }

   public static void drawSelectionBoundingBox(AxisAlignedBB axisAlignedBB, double height, double length, double width, Color color) {
      bufferbuilder.func_181668_a(3, DefaultVertexFormats.field_181706_f);
      addChainedBoundingBoxVertices(
         bufferbuilder,
         axisAlignedBB.field_72340_a,
         axisAlignedBB.field_72338_b,
         axisAlignedBB.field_72339_c,
         axisAlignedBB.field_72336_d + length,
         axisAlignedBB.field_72337_e + height,
         axisAlignedBB.field_72334_f + width,
         color
      );
      tessellator.func_78381_a();
   }

   public static void addChainedBoundingBoxVertices(
      BufferBuilder buffer, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, Color color
   ) {
      buffer.func_181662_b(minX, minY, minZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(minX, minY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, minY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, minY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(minX, minY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(minX, minY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(minX, maxY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, maxY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, maxY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(minX, maxY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(minX, maxY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(minX, maxY, maxZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(minX, minY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, maxY, maxZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(maxX, minY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, maxY, minZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(maxX, minY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, minY, minZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
   }

   public static void drawSelectionGlowFilledBox(AxisAlignedBB axisAlignedBB, double height, double length, double width, Color startColor, Color endColor) {
      bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181706_f);
      addChainedGlowBoxVertices(
         axisAlignedBB.field_72340_a,
         axisAlignedBB.field_72338_b,
         axisAlignedBB.field_72339_c,
         axisAlignedBB.field_72336_d + length,
         axisAlignedBB.field_72337_e + height,
         axisAlignedBB.field_72334_f + width,
         startColor,
         endColor
      );
      tessellator.func_78381_a();
   }

   public static void addChainedGlowBoxVertices(double minX, double minY, double minZ, double maxX, double maxY, double maxZ, Color startColor, Color endColor) {
      bufferbuilder.func_181662_b(minX, minY, minZ)
         .func_181666_a(startColor.getRed() / 255.0F, startColor.getGreen() / 255.0F, startColor.getBlue() / 255.0F, startColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(maxX, minY, minZ)
         .func_181666_a(startColor.getRed() / 255.0F, startColor.getGreen() / 255.0F, startColor.getBlue() / 255.0F, startColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(maxX, minY, maxZ)
         .func_181666_a(startColor.getRed() / 255.0F, startColor.getGreen() / 255.0F, startColor.getBlue() / 255.0F, startColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(minX, minY, maxZ)
         .func_181666_a(startColor.getRed() / 255.0F, startColor.getGreen() / 255.0F, startColor.getBlue() / 255.0F, startColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(minX, maxY, minZ)
         .func_181666_a(endColor.getRed() / 255.0F, endColor.getGreen() / 255.0F, endColor.getBlue() / 255.0F, endColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(minX, maxY, maxZ)
         .func_181666_a(endColor.getRed() / 255.0F, endColor.getGreen() / 255.0F, endColor.getBlue() / 255.0F, endColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(maxX, maxY, maxZ)
         .func_181666_a(endColor.getRed() / 255.0F, endColor.getGreen() / 255.0F, endColor.getBlue() / 255.0F, endColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(maxX, maxY, minZ)
         .func_181666_a(endColor.getRed() / 255.0F, endColor.getGreen() / 255.0F, endColor.getBlue() / 255.0F, endColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(minX, minY, minZ)
         .func_181666_a(startColor.getRed() / 255.0F, startColor.getGreen() / 255.0F, startColor.getBlue() / 255.0F, startColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(minX, maxY, minZ)
         .func_181666_a(endColor.getRed() / 255.0F, endColor.getGreen() / 255.0F, endColor.getBlue() / 255.0F, endColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(maxX, maxY, minZ)
         .func_181666_a(endColor.getRed() / 255.0F, endColor.getGreen() / 255.0F, endColor.getBlue() / 255.0F, endColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(maxX, minY, minZ)
         .func_181666_a(startColor.getRed() / 255.0F, startColor.getGreen() / 255.0F, startColor.getBlue() / 255.0F, startColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(maxX, minY, minZ)
         .func_181666_a(startColor.getRed() / 255.0F, startColor.getGreen() / 255.0F, startColor.getBlue() / 255.0F, startColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(maxX, maxY, minZ)
         .func_181666_a(endColor.getRed() / 255.0F, endColor.getGreen() / 255.0F, endColor.getBlue() / 255.0F, endColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(maxX, maxY, maxZ)
         .func_181666_a(endColor.getRed() / 255.0F, endColor.getGreen() / 255.0F, endColor.getBlue() / 255.0F, endColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(maxX, minY, maxZ)
         .func_181666_a(startColor.getRed() / 255.0F, startColor.getGreen() / 255.0F, startColor.getBlue() / 255.0F, startColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(minX, minY, maxZ)
         .func_181666_a(startColor.getRed() / 255.0F, startColor.getGreen() / 255.0F, startColor.getBlue() / 255.0F, startColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(maxX, minY, maxZ)
         .func_181666_a(startColor.getRed() / 255.0F, startColor.getGreen() / 255.0F, startColor.getBlue() / 255.0F, startColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(maxX, maxY, maxZ)
         .func_181666_a(endColor.getRed() / 255.0F, endColor.getGreen() / 255.0F, endColor.getBlue() / 255.0F, endColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(minX, maxY, maxZ)
         .func_181666_a(endColor.getRed() / 255.0F, endColor.getGreen() / 255.0F, endColor.getBlue() / 255.0F, endColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(minX, minY, minZ)
         .func_181666_a(startColor.getRed() / 255.0F, startColor.getGreen() / 255.0F, startColor.getBlue() / 255.0F, startColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(minX, minY, maxZ)
         .func_181666_a(startColor.getRed() / 255.0F, startColor.getGreen() / 255.0F, startColor.getBlue() / 255.0F, startColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(minX, maxY, maxZ)
         .func_181666_a(endColor.getRed() / 255.0F, endColor.getGreen() / 255.0F, endColor.getBlue() / 255.0F, endColor.getAlpha() / 255.0F)
         .func_181675_d();
      bufferbuilder.func_181662_b(minX, maxY, minZ)
         .func_181666_a(endColor.getRed() / 255.0F, endColor.getGreen() / 255.0F, endColor.getBlue() / 255.0F, endColor.getAlpha() / 255.0F)
         .func_181675_d();
   }

   public static void drawClawBox(AxisAlignedBB axisAlignedBB, double height, double length, double width, Color color) {
      bufferbuilder.func_181668_a(3, DefaultVertexFormats.field_181706_f);
      addChainedClawBoxVertices(
         bufferbuilder,
         axisAlignedBB.field_72340_a,
         axisAlignedBB.field_72338_b,
         axisAlignedBB.field_72339_c,
         axisAlignedBB.field_72336_d + length,
         axisAlignedBB.field_72337_e + height,
         axisAlignedBB.field_72334_f + width,
         color
      );
      tessellator.func_78381_a();
   }

   public static void addChainedClawBoxVertices(BufferBuilder buffer, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, Color color) {
      buffer.func_181662_b(minX, minY, minZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(minX, minY, maxZ - 0.8).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(minX, minY, maxZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(minX, minY, minZ + 0.8).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, minY, minZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(maxX, minY, maxZ - 0.8).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, minY, maxZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(maxX, minY, minZ + 0.8).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(minX, minY, minZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(maxX - 0.8, minY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(minX, minY, maxZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(maxX - 0.8, minY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, minY, minZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(minX + 0.8, minY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, minY, maxZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(minX + 0.8, minY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(minX, minY, minZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(minX, minY + 0.2, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(minX, minY, maxZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(minX, minY + 0.2, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, minY, minZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(maxX, minY + 0.2, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, minY, maxZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(maxX, minY + 0.2, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(minX, maxY, minZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(minX, maxY, maxZ - 0.8).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(minX, maxY, maxZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(minX, maxY, minZ + 0.8).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, maxY, minZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(maxX, maxY, maxZ - 0.8).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, maxY, maxZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(maxX, maxY, minZ + 0.8).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(minX, maxY, minZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(maxX - 0.8, maxY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(minX, maxY, maxZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(maxX - 0.8, maxY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, maxY, minZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(minX + 0.8, maxY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, maxY, maxZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(minX + 0.8, maxY, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(minX, maxY, minZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(minX, maxY - 0.2, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(minX, maxY, maxZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(minX, maxY - 0.2, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, maxY, minZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(maxX, maxY - 0.2, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      buffer.func_181662_b(maxX, maxY, maxZ).func_181666_a(color.getRed(), color.getGreen(), color.getBlue(), 0.0F).func_181675_d();
      buffer.func_181662_b(maxX, maxY - 0.2, maxZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
   }

   public static void drawNametag(String text, double x, double y, double z, float width, float height, double distanceScale, boolean background) {
      GlStateManager.func_179088_q();
      GlStateManager.func_179136_a(1.0F, -1500000.0F);
      GlStateManager.func_179140_f();
      GlStateManager.func_179109_b((float)x, (float)y + 1.4F, (float)z);
      GlStateManager.func_179114_b(-mc.func_175598_ae().field_78735_i, 0.0F, 1.0F, 0.0F);
      float var10001 = mc.field_71474_y.field_74320_O == 2 ? -1.0F : 1.0F;
      GlStateManager.func_179114_b(mc.func_175598_ae().field_78732_j, var10001, 0.0F, 0.0F);
      GlStateManager.func_179139_a(-(distanceScale / 100.0), -(distanceScale / 100.0), distanceScale / 100.0);
      GlStateManager.func_179097_i();
      GlStateManager.func_179147_l();
      GlStateManager.func_179147_l();
      if (background) {
         GuiScreen.func_73734_a(
            (int)(-width) - 1,
            (int)(-(height - 1.0F)),
            (int)width + 2,
            3,
            ColorUtil.toRGBA(NameTags.colorPicker.getRed(), NameTags.colorPicker.getGreen(), NameTags.colorPicker.getBlue(), NameTags.colorPicker.getAlpha())
         );
      }

      GlStateManager.func_179084_k();
      FontUtil.drawString(text, -width + 1.0F, -height + 3.0F, -1);
   }

   public static void drawNametagFromBlockPos(BlockPos pos, float height, String text) {
      GlStateManager.func_179094_E();
      glBillboardDistanceScaled(pos.func_177958_n() + 0.5F, pos.func_177956_o() + height, pos.func_177952_p() + 0.5F, mc.field_71439_g, 1.0F);
      GlStateManager.func_179097_i();
      GlStateManager.func_179137_b(-(mc.field_71466_p.func_78256_a(text) / 2.0), 0.0, 0.0);
      FontUtil.drawString(text, 0.0F, 0.0F, -1);
      GlStateManager.func_179121_F();
   }

   public static void glBillboardDistanceScaled(float x, float y, float z, EntityPlayer player, float scale) {
      glBillboard(x, y, z);
      int distance = (int)player.func_70011_f(x, y, z);
      float scaleDistance = distance / 2.0F / (2.0F + (2.0F - scale));
      if (scaleDistance < 1.0F) {
         scaleDistance = 1.0F;
      }

      GlStateManager.func_179152_a(scaleDistance, scaleDistance, scaleDistance);
   }

   public static void glBillboard(float x, float y, float z) {
      float scale = 0.02666667F;
      GlStateManager.func_179137_b(x - mc.func_175598_ae().field_78725_b, y - mc.func_175598_ae().field_78726_c, z - mc.func_175598_ae().field_78723_d);
      GlStateManager.func_187432_a(0.0F, 1.0F, 0.0F);
      GlStateManager.func_179114_b(-mc.field_71439_g.field_70177_z, 0.0F, 1.0F, 0.0F);
      GlStateManager.func_179114_b(mc.field_71439_g.field_70125_A, mc.field_71474_y.field_74320_O == 2 ? -1.0F : 1.0F, 0.0F, 0.0F);
      GlStateManager.func_179152_a(-scale, -scale, scale);
   }

   public static void drawLine3D(float x, float y, float z, float minX, float minY, float minZ, float thickness, Color color) {
      GlStateManager.func_179094_E();
      GlStateManager.func_179090_x();
      GlStateManager.func_179147_l();
      GlStateManager.func_179118_c();
      GlStateManager.func_179120_a(770, 771, 0, 1);
      GlStateManager.func_179103_j(7425);
      GL11.glLineWidth(thickness);
      GL11.glEnable(2848);
      GL11.glHint(3154, 4354);
      GlStateManager.func_179097_i();
      GL11.glEnable(34383);
      bufferbuilder.func_181668_a(1, DefaultVertexFormats.field_181706_f);
      bufferbuilder.func_181662_b(x, y, z).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      bufferbuilder.func_181662_b(minX, minY, minZ).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
      tessellator.func_78381_a();
      GlStateManager.func_179103_j(7424);
      GL11.glDisable(2848);
      GlStateManager.func_179126_j();
      GL11.glDisable(34383);
      GlStateManager.func_179084_k();
      GlStateManager.func_179141_d();
      GlStateManager.func_179098_w();
      GlStateManager.func_179121_F();
   }
}
