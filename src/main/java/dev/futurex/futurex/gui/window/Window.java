package dev.futurex.futurex.gui.window;

import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.gui.main.GUIScreen;
import dev.futurex.futurex.gui.main.HUDScreen;
import dev.futurex.futurex.gui.main.WindowScreen;
import dev.futurex.futurex.gui.navigation.BarComponent;
import dev.futurex.futurex.gui.window.windows.ConsoleWindow;
import dev.futurex.futurex.gui.window.windows.SocialWindow;
import dev.futurex.futurex.managers.AnimationManager;
import dev.futurex.futurex.managers.ScreenManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.modules.client.ClickGUI;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;
import dev.futurex.futurex.util.render.GUIUtil;
import dev.futurex.futurex.util.render.Render2DUtil;
import dev.futurex.futurex.util.render.builder.Render2DBuilder;
import java.awt.Color;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.ResourceLocation;

public class Window implements MixinInterface {
   public int x;
   public int y;
   public int width;
   public int height;
   public boolean ldown;
   public boolean rdown;
   public boolean dragging;
   public boolean expanding;
   public boolean isTyping;
   public static double barOffset;
   public static double windowOffset;
   public int lastmX;
   public int lastmY;
   public String name;
   public ResourceLocation icon;
   public AnimationManager animationManager = new AnimationManager(200, false);
   public static List<Window> windows = new ArrayList<>();
   public static List<BarComponent> barComponents = new ArrayList<>();

   public Window(String name, int x, int y, int width, int height, ResourceLocation icon) {
      this.name = name;
      this.x = x;
      this.y = y;
      this.width = width;
      this.height = height;
      this.icon = icon;
   }

   public static void createWindows() {
      windows.add(new ConsoleWindow());
      windows.add(new SocialWindow());
      barComponents.add(new BarComponent(new ResourceLocation("futurex:modules.png"), new GUIScreen(), ScreenManager.Screen.Click));
      barComponents.add(new BarComponent(new ResourceLocation("futurex:hud-editor.png"), new HUDScreen(), ScreenManager.Screen.Hud));
      barComponents.add(new BarComponent(new ResourceLocation("futurex:console.png"), new WindowScreen(), ScreenManager.Screen.Console));
   }

   public void drawWindowTitle() {
      Render2DUtil.drawRect(
         this.x - 2, (double)this.y, this.x + this.width + 2, (double)(this.y + 14), 0, ThemeColor.COLOR, -1, false, Render2DBuilder.Render2DMode.Normal
      );
      FontUtil.drawString(this.name, this.x + 1, this.y + 3, -1);
      int cancelColor = new Color(255, 255, 255, 190).getRGB();
      if (GUIUtil.mouseOver(this.x + this.width - 8, this.y + 2, this.x + this.width + 2, this.y + 14 - 2)) {
         cancelColor = new Color(255, 255, 255, 255).getRGB();
      }

      Render2DUtil.drawLine(this.x + this.width + 1, this.y + 14 - 2, this.x + this.width - 9, this.y + 2, 3.0F, cancelColor);
      Render2DUtil.drawLine(this.x + this.width + 1, this.y + 2, this.x + this.width - 9, this.y + 14 - 2, 3.0F, cancelColor);
   }

   public static void drawBar() {
      Render2DUtil.drawRect(
         0, 0.0, new ScaledResolution(mc).func_78326_a(), 30.0, 1, new Color(18, 18, 18, 90).getRGB(), -1, false, Render2DBuilder.Render2DMode.Normal
      );
      Render2DBuilder.prepareScale(2.25F, 2.25F);
      FontUtil.drawString(FutureX.NAME + " " + "1.0.0", 3.0F, 2.0F, -1);
      Render2DBuilder.restoreScale();
   }

   public void drawWindowBase() {
   }

   public void drawWindow() {
   }

   public static void drawSideBar() {
      if (ClickGUI.navigation.getValue()) {
         drawBar();
         barOffset = 1.0;

         for (BarComponent barComponent : barComponents) {
            barComponent.drawBarImage((int)(new ScaledResolution(mc).func_78326_a() - barOffset * 28.0), 1);
            barOffset++;
         }
      }

      windowOffset = 0.0;
      Render2DUtil.drawRect(
         (int)windowOffset,
         (double)(new ScaledResolution(mc).func_78328_b() - 30),
         new ScaledResolution(mc).func_78326_a(),
         (double)new ScaledResolution(mc).func_78328_b(),
         0,
         new Color(18, 18, 18, 90).getRGB(),
         new Color(0, 0, 0, 90).getRGB(),
         false,
         Render2DBuilder.Render2DMode.Both
      );

      for (Window window : windows) {
         int windowColor = new Color(20, 20, 20, 90).getRGB();
         if (GUIUtil.mouseOver(
            (int)windowOffset,
            new ScaledResolution(mc).func_78328_b() - 30,
            (int)(3.0 + windowOffset + FontUtil.getStringWidth(window.name)),
            new ScaledResolution(mc).func_78328_b()
         )) {
            windowColor = new Color(25, 25, 25, 90).getRGB();
            if (GUIUtil.ldown) {
               window.animationManager.setState(window.animationManager.getAnimationFactor() < 0.95);
            }
         }

         Render2DUtil.drawRect(
            (int)(3.0 + windowOffset),
            (double)(new ScaledResolution(mc).func_78328_b() - 30),
            3.0 + windowOffset + FontUtil.getStringWidth(window.name),
            (double)new ScaledResolution(mc).func_78328_b(),
            1,
            window.animationManager.getAnimationFactor() > 0.05 ? ThemeColor.COLOR : windowColor,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         FontUtil.drawString(window.name, (float)(5.0 + windowOffset), new ScaledResolution(mc).func_78328_b() - 18, -1);
         windowOffset = windowOffset + FontUtil.getStringWidth(window.name);
      }
   }

   public void mouseListen() {
      if (this.dragging) {
         this.x = GUIUtil.mX - (this.lastmX - this.x);
         this.y = GUIUtil.mY - (this.lastmY - this.y);
      }

      if (this.expanding) {
         this.width = GUIUtil.mX - this.x;
         this.height = GUIUtil.mY - this.y;
      }

      this.lastmX = GUIUtil.mX;
      this.lastmY = GUIUtil.mY;
   }

   public void reset() {
      this.ldown = false;
      this.rdown = false;
   }

   public void lclickListen(int mouseX, int mouseY, int mouseButton) throws IOException {
      if (GUIUtil.mouseOver(this.x, this.y, this.x + this.width, this.y + 14)) {
         this.dragging = true;
      }

      if (GUIUtil.mouseOver(this.x + this.width - 20, this.y + this.height, this.x + this.width, this.y + this.height + 30)) {
         this.expanding = true;
      }

      if (GUIUtil.mouseOver(this.x, this.y + 14 + this.height, this.x + this.width - 30, this.y + this.height + 30)) {
         this.isTyping = !this.isTyping;
      }
   }

   public void rclickListen(int mouseX, int mouseY, int mouseButton) {
      if (GUIUtil.mouseOver(this.x, this.y, this.x + this.width, this.y + 14)) {
         this.animationManager.setState(false);
      }
   }

   public void mouseWheelListen() {
   }

   public void releaseListen(int mouseX, int mouseY, int state) {
      this.ldown = false;
      this.dragging = false;
      this.expanding = false;
   }

   public void keyListen(char typedChar, int keyCode) {
   }

   public int getX() {
      return this.x;
   }

   public void setX(int newX) {
      this.x = newX;
   }

   public int getY() {
      return this.y;
   }

   public void setY(int newY) {
      this.y = newY;
   }
}
