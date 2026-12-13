package dev.futurex.futurex.util.render.shader;

import dev.futurex.futurex.mixin.MixinInterface;
import java.awt.Color;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;

public abstract class FramebufferShader extends Shader implements MixinInterface {
   private static Framebuffer framebuffer;
   protected float red;
   protected float green;
   protected float blue;
   protected float alpha = 1.0F;
   protected float radius = 2.0F;
   protected float quality = 1.0F;

   public FramebufferShader(String fragmentShader) {
      super(fragmentShader);
      framebuffer = this.setupFrameBuffer(framebuffer);
   }

   public void startDraw(float partialTicks) {
      GlStateManager.func_179141_d();
      GlStateManager.func_179094_E();
      GlStateManager.func_179123_a();
      framebuffer.func_147614_f();
      framebuffer.func_147610_a(true);
      mc.field_71474_y.field_181151_V = false;
      mc.field_71460_t.func_78479_a(partialTicks, 0);
   }

   public void stopDraw(Color color, float radius, float quality) {
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      mc.func_147110_a().func_147610_a(true);
      this.red = color.getRed() / 255.0F;
      this.green = color.getGreen() / 255.0F;
      this.blue = color.getBlue() / 255.0F;
      this.alpha = color.getAlpha() / 255.0F;
      this.radius = radius;
      this.quality = quality;
      mc.field_71460_t.func_175072_h();
      RenderHelper.func_74518_a();
      mc.field_71460_t.func_78478_c();
      this.drawFramebuffer(framebuffer);
      mc.field_71460_t.func_175072_h();
      GlStateManager.func_179121_F();
      GlStateManager.func_179099_b();
   }

   public Framebuffer setupFrameBuffer(Framebuffer frameBuffer) {
      if (frameBuffer != null) {
         frameBuffer.func_147608_a();
      }

      return new Framebuffer(mc.field_71443_c, mc.field_71440_d, true);
   }

   public void drawFramebuffer(Framebuffer framebuffer) {
      this.startShader();
      ScaledResolution scaledResolution = new ScaledResolution(mc);
      GL11.glBindTexture(3553, framebuffer.field_147617_g);
      GL11.glBegin(7);
      GL11.glTexCoord2d(0.0, 1.0);
      GL11.glVertex2d(0.0, 0.0);
      GL11.glTexCoord2d(0.0, 0.0);
      GL11.glVertex2d(0.0, scaledResolution.func_78328_b());
      GL11.glTexCoord2d(1.0, 0.0);
      GL11.glVertex2d(scaledResolution.func_78326_a(), scaledResolution.func_78328_b());
      GL11.glTexCoord2d(1.0, 1.0);
      GL11.glVertex2d(scaledResolution.func_78326_a(), 0.0);
      GL11.glEnd();
      this.stopShader();
   }
}
