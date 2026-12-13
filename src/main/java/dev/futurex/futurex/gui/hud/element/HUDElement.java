package dev.futurex.futurex.gui.hud.element;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.modules.client.HUD;
import dev.futurex.futurex.setting.Setting;
import dev.futurex.futurex.util.render.FontUtil;
import dev.futurex.futurex.util.render.GUIUtil;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.common.MinecraftForge;

public class HUDElement implements MixinInterface {
   public int x;
   public int y;
   public int width;
   public int height;
   public boolean ldown;
   public boolean rdown;
   public boolean dragging;
   public boolean drawn;
   public boolean opened;
   public boolean background;
   public int color;
   public int lastmX;
   public int lastmY;
   public String name;
   public HUDElement.Category category;
   public AnchorPoint anchorPoint;
   public List<Setting> settingList = new ArrayList<>();

   public HUDElement(String name, int x, int y, HUDElement.Category category, AnchorPoint anchorPoint) {
      this.name = name;
      this.x = x;
      this.y = y;
      this.category = category;
      this.anchorPoint = anchorPoint;
      this.width = (int)FontUtil.getStringWidth(name);
      this.height = (int)FontUtil.getFontHeight() + 1;
      this.drawn = false;
      this.background = true;
      this.setup();
   }

   public void renderElementOverlay() {
      this.mouseListen();
      GlStateManager.func_179098_w();
      this.color = GUIUtil.mouseOver(this.x - 1, this.y - 1, this.x + this.width, this.y + this.height)
         ? new Color(82, 81, 77, 125).getRGB()
         : new Color(117, 116, 110, 125).getRGB();
      if (GUIUtil.mouseOver(this.x - 1, this.y - 1, this.x + this.width, this.y + this.height) && GUIUtil.rdown) {
         this.drawn = false;
      }

      if (this.drawn) {
         if (this.background) {
            GuiScreen.func_73734_a(this.x - 1, this.y - 1, this.x + this.width, this.y + this.height, this.color);
         }

         this.renderElement();
      }

      this.resetMouse();
      if (!HUD.allowOverflow.getValue()) {
         this.resetOverflow();
      }
   }

   public void renderElement() {
   }

   public void setup() {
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

   public void addSetting(Setting setting) {
      this.settingList.add(setting);
   }

   public void mouseListen() {
      if (this.dragging) {
         this.x = this.lastmX + GUIUtil.mX;
         this.y = this.lastmY + GUIUtil.mY;
      }
   }

   public void resetMouse() {
      this.ldown = false;
      this.rdown = false;
   }

   public void lclickListen(int button) {
      if (this.width < 0) {
         if (button == 0 && GUIUtil.mX < this.x && GUIUtil.mX > this.x + this.width && GUIUtil.mY > this.y && GUIUtil.mY < this.y + this.height) {
            this.lastmX = this.x - GUIUtil.mX;
            this.lastmY = this.y - GUIUtil.mY;
            this.dragging = true;
         }

         if (button == 2) {
            this.drawn = false;
         }
      } else if (button == 0 && GUIUtil.mX > this.x && GUIUtil.mX < this.x + this.width && GUIUtil.mY > this.y && GUIUtil.mY < this.y + this.height) {
         this.lastmX = this.x - GUIUtil.mX;
         this.lastmY = this.y - GUIUtil.mY;
         this.dragging = true;
      }
   }

   public void rclickListen() {
      if (GUIUtil.mouseOver(this.x, this.y, this.x + this.width, this.y + this.height)) {
         this.toggleElement();
      }
   }

   public void releaseListen() {
      this.ldown = false;
      this.dragging = false;
   }

   public void toggleElement() {
      this.drawn = !this.drawn;
   }

   public void toggleState() {
      if (this.opened) {
         MinecraftForge.EVENT_BUS.unregister(this);
      } else {
         MinecraftForge.EVENT_BUS.register(this);
      }

      this.opened = !this.opened;
   }

   public boolean isOpened() {
      return this.opened;
   }

   public void removeBackground() {
      this.background = false;
   }

   public String getName() {
      return this.name;
   }

   public boolean isDrawn() {
      return this.drawn;
   }

   public boolean hasSettings() {
      return this.settingList.size() > 0;
   }

   public List<Setting> getSettings() {
      return this.settingList;
   }

   public static enum Category {
      COMBAT("Combat"),
      INFO("Information"),
      MISC("Miscellaneous");

      String name;

      private Category(String name) {
         this.name = name;
      }

      public String getName() {
         return this.name;
      }
   }
}
