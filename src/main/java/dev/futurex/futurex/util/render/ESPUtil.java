package dev.futurex.futurex.util.render;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.util.combat.EnemyUtil;
import java.awt.Color;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;

public class ESPUtil implements MixinInterface {
   public static void renderOne(float width) {
      checkSetupFBO();
      GL11.glPushAttrib(1048575);
      GL11.glDisable(3008);
      GL11.glDisable(3553);
      GL11.glDisable(2896);
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      GL11.glLineWidth(width);
      GL11.glEnable(2848);
      GL11.glEnable(2960);
      GL11.glClear(1024);
      GL11.glClearStencil(15);
      GL11.glStencilFunc(512, 1, 15);
      GL11.glStencilOp(7681, 7681, 7681);
      GL11.glPolygonMode(1032, 6913);
   }

   public static void renderTwo() {
      GL11.glStencilFunc(512, 0, 15);
      GL11.glStencilOp(7681, 7681, 7681);
      GL11.glPolygonMode(1032, 6914);
   }

   public static void renderThree() {
      GL11.glStencilFunc(514, 1, 15);
      GL11.glStencilOp(7680, 7680, 7680);
      GL11.glPolygonMode(1032, 6913);
   }

   public static void renderFour() {
      setColor(new Color(255, 255, 255));
      GL11.glDepthMask(false);
      GL11.glDisable(2929);
      GL11.glEnable(10754);
      GL11.glPolygonOffset(1.0F, -2000000.0F);
      OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0F, 240.0F);
   }

   public static void renderFive() {
      GL11.glPolygonOffset(1.0F, 2000000.0F);
      GL11.glDisable(10754);
      GL11.glEnable(2929);
      GL11.glDepthMask(true);
      GL11.glDisable(2960);
      GL11.glDisable(2848);
      GL11.glHint(3154, 4352);
      GL11.glEnable(3042);
      GL11.glEnable(2896);
      GL11.glEnable(3553);
      GL11.glEnable(3008);
      GL11.glPopAttrib();
   }

   public static void draw2D(Entity drawEntity) {
      GL11.glBegin(2);
      GL11.glVertex2d(-drawEntity.field_70130_N, 0.0);
      GL11.glVertex2d(-drawEntity.field_70130_N, drawEntity.field_70131_O);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex2d(-drawEntity.field_70130_N, 0.0);
      GL11.glVertex2d(drawEntity.field_70130_N, 0.0);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex2d(drawEntity.field_70130_N, 0.0);
      GL11.glVertex2d(drawEntity.field_70130_N, drawEntity.field_70131_O);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex2d(-drawEntity.field_70130_N, drawEntity.field_70131_O);
      GL11.glVertex2d(drawEntity.field_70130_N, drawEntity.field_70131_O);
      GL11.glEnd();
      if (drawEntity instanceof EntityPlayer) {
         GL11.glBegin(9);
         setColor(getHealthColor(EnemyUtil.getHealth((EntityPlayer)drawEntity)));
         GL11.glVertex2d(-drawEntity.field_70130_N - 0.05, 0.0);
         GL11.glVertex2d(-drawEntity.field_70130_N - 0.075, 0.0);
         GL11.glVertex2d(-drawEntity.field_70130_N - 0.075, drawEntity.field_70131_O / 20.0F * ((EntityPlayer)drawEntity).func_110143_aJ());
         GL11.glVertex2d(-drawEntity.field_70130_N - 0.05, drawEntity.field_70131_O / 20.0F * ((EntityPlayer)drawEntity).func_110143_aJ());
         GL11.glEnd();
         GL11.glBegin(9);
         setColor(new Color(232, 188, 65));
         GL11.glVertex2d(-drawEntity.field_70130_N - 0.1, 0.0);
         GL11.glVertex2d(-drawEntity.field_70130_N - 0.125, 0.0);
         GL11.glVertex2d(-drawEntity.field_70130_N - 0.125, drawEntity.field_70131_O / 16.0F * ((EntityPlayer)drawEntity).func_110139_bj());
         GL11.glVertex2d(-drawEntity.field_70130_N - 0.1, drawEntity.field_70131_O / 16.0F * ((EntityPlayer)drawEntity).func_110139_bj());
         GL11.glEnd();
      }
   }

   public static void setColor(Color c) {
      GL11.glColor4d(c.getRed() / 255.0F, c.getGreen() / 255.0F, c.getBlue() / 255.0F, c.getAlpha() / 255.0F);
   }

   public static void checkSetupFBO() {
      Framebuffer fbo = mc.func_147110_a();
      if (fbo.field_147624_h > -1) {
         setupFBO(fbo);
         fbo.field_147624_h = -1;
      }
   }

   public static void setupFBO(Framebuffer fbo) {
      EXTFramebufferObject.glDeleteRenderbuffersEXT(fbo.field_147624_h);
      int stencil_depth_buffer_ID = EXTFramebufferObject.glGenRenderbuffersEXT();
      EXTFramebufferObject.glBindRenderbufferEXT(36161, stencil_depth_buffer_ID);
      EXTFramebufferObject.glRenderbufferStorageEXT(36161, 34041, mc.field_71443_c, mc.field_71440_d);
      EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36128, 36161, stencil_depth_buffer_ID);
      EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36096, 36161, stencil_depth_buffer_ID);
   }

   public static Color getHealthColor(float health) {
      if (health <= 4.0F) {
         return new Color(200, 0, 0);
      } else if (health <= 8.0F) {
         return new Color(231, 143, 85);
      } else if (health <= 12.0F) {
         return new Color(219, 201, 106);
      } else {
         return health <= 16.0F ? new Color(117, 231, 85) : new Color(44, 186, 19);
      }
   }
}
