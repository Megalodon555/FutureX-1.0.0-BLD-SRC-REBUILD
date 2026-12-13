package dev.futurex.futurex.gui.hud;

import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.gui.hud.component.HUDComponent;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.gui.main.GUIScreen;
import dev.futurex.futurex.gui.main.HUDScreen;
import dev.futurex.futurex.gui.main.WindowScreen;
import dev.futurex.futurex.gui.navigation.BarComponent;
import dev.futurex.futurex.managers.AnimationManager;
import dev.futurex.futurex.managers.HUDElementManager;
import dev.futurex.futurex.managers.ScreenManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.modules.client.ClickGUI;
import dev.futurex.futurex.module.modules.client.HUD;
import dev.futurex.futurex.util.client.MathUtil;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;
import dev.futurex.futurex.util.render.GUIUtil;
import dev.futurex.futurex.util.render.Render2DUtil;
import dev.futurex.futurex.util.render.builder.Render2DBuilder;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Mouse;

public class HUDFrame implements MixinInterface {
   public int x;
   public int y;
   public int width;
   public int height;
   public double offset;
   public double barOffset;
   public boolean ldown;
   public boolean rdown;
   public boolean dragging;
   public int lastmX;
   public int lastmY;
   public String name;
   public HUDElement.Category category;
   public AnimationManager animationManager;
   public List<HUDComponent> components = new ArrayList<>();
   public List<BarComponent> barComponents = new ArrayList<>();
   public static List<HUDFrame> frames = new ArrayList<>();

   public HUDFrame(String name, int x, int y, HUDElement.Category category) {
      this.name = name;
      this.x = x;
      this.y = y;
      this.category = category;
      this.width = 105;
      this.height = 14;
      this.animationManager = new AnimationManager((int)ClickGUI.animationSpeed.getValue(), true);

      for (HUDElement element : HUDElementManager.getElementsInCategory(category)) {
         this.components.add(new HUDComponent(this, element));
      }

      this.barComponents.add(new BarComponent(new ResourceLocation("futurex:modules.png"), new GUIScreen(), ScreenManager.Screen.Click));
      this.barComponents.add(new BarComponent(new ResourceLocation("futurex:hud-editor.png"), new HUDScreen(), ScreenManager.Screen.Hud));
      this.barComponents.add(new BarComponent(new ResourceLocation("futurex:console.png"), new WindowScreen(), ScreenManager.Screen.Console));
   }

   public static void createHUDFrames() {
      frames.add(new HUDFrame(HUDElement.Category.COMBAT.getName(), 18, 52, HUDElement.Category.COMBAT));
      frames.add(new HUDFrame(HUDElement.Category.INFO.getName(), 133, 52, HUDElement.Category.INFO));
      frames.add(new HUDFrame(HUDElement.Category.MISC.getName(), 248, 52, HUDElement.Category.MISC));
   }

   public void renderHUDFrame() {
      GlStateManager.func_179098_w();
      this.mouseListen();
      if (ClickGUI.navigation.getValue()) {
         this.drawBar();
         this.barOffset = 1.0;

         for (BarComponent barComponent : this.barComponents) {
            barComponent.drawBarImage((int)(new ScaledResolution(mc).func_78326_a() - this.barOffset * 28.0), 1);
            this.barOffset++;
         }
      }

      this.drawHUDFrame();
      this.offset = 0.0;
      if (this.animationManager.getAnimationFactor() != 0.0) {
         for (HUDComponent component : this.components) {
            component.drawComponent(this.x, this.y, this.height, this.width);
            this.offset = this.offset + MathUtil.clamp((float)this.animationManager.getAnimationFactor(), 0.0F, 1.0F);
         }
      }

      if (ClickGUI.outline.getValue()) {
         this.drawOutline();
      }

      this.animationManager.tick();
      this.resetMouse();
      if (!HUD.allowOverflow.getValue()) {
         this.resetOverflow();
      }
   }

   public void drawHUDFrame() {
      Render2DUtil.drawRect(
         this.x - 2,
         (double)this.y,
         this.x + this.width + 2,
         (double)(this.y + this.height),
         1,
         ThemeColor.COLOR,
         ThemeColor.BRIGHT,
         false,
         ClickGUI.outline.getValue() ? Render2DBuilder.Render2DMode.Both : Render2DBuilder.Render2DMode.Normal
      );
      FontUtil.drawString(this.name, this.x + (this.x + this.width - this.x) / 2 - FontUtil.getStringWidth(this.name) / 2.0F, this.y + 3, -1);
   }

   public void drawOutline() {
      Render2DUtil.drawRect(
         this.x,
         (double)(this.y - 1 + this.height),
         this.x + this.width,
         (double)((int)(this.y + this.height + this.offset * this.height)),
         1,
         -1,
         ThemeColor.BRIGHT,
         false,
         Render2DBuilder.Render2DMode.Border
      );
   }

   public void drawBar() {
      Render2DUtil.drawRect(
         0, 0.0, new ScaledResolution(mc).func_78326_a(), 30.0, 1, new Color(18, 18, 18, 40).getRGB(), -1, false, Render2DBuilder.Render2DMode.Normal
      );
      Render2DBuilder.prepareScale(2.25F, 2.25F);
      FontUtil.drawString(FutureX.NAME + " " + "1.0.0", 3.0F, 2.0F, -1);
      Render2DBuilder.restoreScale();
   }

   public void resetOverflow() {
      int screenWidth = new ScaledResolution(mc).func_78326_a();
      int screenHeight = new ScaledResolution(mc).func_78328_b();
      if (this.width < 0) {
         if (this.x > screenWidth) {
            this.x = screenWidth;
         }

         if (this.x + this.width < 0) {
            this.x = -this.width;
         }
      } else {
         if (this.x < 0) {
            this.x = 0;
         }

         if (this.x + this.width > screenWidth) {
            this.x = screenWidth - this.width;
         }
      }

      if (this.y < 0) {
         this.y = 0;
      }

      if (this.y + this.height > screenHeight) {
         this.y = screenHeight - this.height;
      }
   }

   void mouseListen() {
      if (this.dragging) {
         this.x = GUIUtil.mX - (this.lastmX - this.x);
         this.y = GUIUtil.mY - (this.lastmY - this.y);
      }

      this.lastmX = GUIUtil.mX;
      this.lastmY = GUIUtil.mY;
   }

   void resetMouse() {
      this.ldown = false;
      this.rdown = false;
   }

   public void lclickListen() {
      if (GUIUtil.mouseOver(this.x, this.y, this.x + this.width, this.y + this.height)) {
         this.dragging = true;
      }
   }

   public void rclickListen() {
      if (GUIUtil.mouseOver(this.x, this.y, this.x + this.width, this.y + this.height)) {
         this.animationManager.toggle();
      }
   }

   public void mouseWheelListen() {
      int scrollWheel = Mouse.getDWheel();

      for (HUDFrame frames : HUDFrame.frames) {
         if (scrollWheel < 0) {
            frames.setY((int)(frames.getY() - ClickGUI.scrollSpeed.getValue()));
         } else if (scrollWheel > 0) {
            frames.setY((int)(frames.getY() + ClickGUI.scrollSpeed.getValue()));
         }
      }
   }

   public void releaseListen() {
      this.ldown = false;
      this.dragging = false;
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
