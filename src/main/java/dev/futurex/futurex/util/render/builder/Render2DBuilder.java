package dev.futurex.futurex.util.render.builder;

import dev.futurex.futurex.mixin.MixinInterface;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class Render2DBuilder implements MixinInterface {
   public static void prepareScissor(int x, double y, int width, double height) {
      GL11.glPushAttrib(524288);
      GL11.glScissor(
         x * new ScaledResolution(mc).func_78325_e(),
         (int)(new ScaledResolution(mc).func_78328_b() - height) * new ScaledResolution(mc).func_78325_e(),
         (width - x) * new ScaledResolution(mc).func_78325_e(),
         (int)(height - y) * new ScaledResolution(mc).func_78325_e()
      );
      GL11.glEnable(3089);
   }

   public static void restoreScissor() {
      GL11.glDisable(3089);
      GL11.glPopAttrib();
   }

   public static void prepareScale(float factorX, float factorY) {
      GlStateManager.func_179094_E();
      GlStateManager.func_179152_a(factorX, factorY, 1.0F);
   }

   public static void restoreScale() {
      GlStateManager.func_179121_F();
   }

   public static void scaleProportion(int x, int y, float factorX, float factorY) {
      GlStateManager.func_179152_a(factorX, factorY, 1.0F);
      GlStateManager.func_179109_b(x, y, 1.0F);
   }

   public static void rotate(int x, int y, int z, int angle) {
      GlStateManager.func_179114_b(x, y, z, angle);
   }

   public static void translate(int x, int y) {
      GlStateManager.func_179109_b(x, y, 1.0F);
   }

   public static enum Render2DMode {
      Normal,
      Border,
      Both;
   }
}
