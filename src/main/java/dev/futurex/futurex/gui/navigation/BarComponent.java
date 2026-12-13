package dev.futurex.futurex.gui.navigation;

import dev.futurex.futurex.managers.ScreenManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.GUIUtil;
import dev.futurex.futurex.util.render.Render2DUtil;
import dev.futurex.futurex.util.render.builder.Render2DBuilder;
import java.awt.Color;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class BarComponent implements MixinInterface {
   public ResourceLocation resourceLocation;
   public GuiScreen guiScreen;
   public ScreenManager.Screen screen;

   public BarComponent(ResourceLocation resourceLocation, GuiScreen guiScreen, ScreenManager.Screen screen) {
      this.resourceLocation = resourceLocation;
      this.guiScreen = guiScreen;
      this.screen = screen;
   }

   public void drawBarImage(int x, int y) {
      int color = new Color(18, 18, 18, 0).getRGB();
      if (GUIUtil.mouseOver(x, y, x + 26, y + 26)) {
         color = new Color(23, 23, 23, 40).getRGB();
         if (GUIUtil.ldown) {
            ScreenManager.setScreen(this.guiScreen);
         }
      }

      Render2DUtil.drawRect(
         x - 2,
         (double)(y - 2),
         x + 26,
         (double)(y + 28),
         0,
         ScreenManager.screen.equals(this.screen) ? ThemeColor.COLOR : color,
         -1,
         false,
         Render2DBuilder.Render2DMode.Normal
      );
      GlStateManager.func_179141_d();
      mc.func_110434_K().func_110577_a(this.resourceLocation);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      GL11.glPushMatrix();
      GuiScreen.func_152125_a(x, y, 0.0F, 0.0F, 256, 256, 26, 26, 256.0F, 256.0F);
      GL11.glPopMatrix();
      GlStateManager.func_179118_c();
      GlStateManager.func_179086_m(256);
   }
}
