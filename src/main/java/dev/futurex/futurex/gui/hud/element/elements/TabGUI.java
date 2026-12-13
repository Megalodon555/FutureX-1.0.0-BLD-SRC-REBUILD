package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.module.modules.client.Colors;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;
import java.awt.Color;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent.KeyInputEvent;
import org.lwjgl.input.Keyboard;

public class TabGUI extends HUDElement {
   int currentHovered = 0;
   int currentModuleHovered = 0;
   boolean hoveringModules = false;
   Module.Category[] categories = new Module.Category[]{
      Module.Category.CLIENT,
      Module.Category.COMBAT,
      Module.Category.MOVEMENT,
      Module.Category.MISC,
      Module.Category.PLAYER,
      Module.Category.RENDER,
      Module.Category.BOT
   };

   public TabGUI() {
      super("TabGUI", 2, 6, HUDElement.Category.MISC, AnchorPoint.None);
      MinecraftForge.EVENT_BUS.register(this);
      this.removeBackground();
   }

   @Override
   public void renderElement() {
      int count = 0;
      int moduleCount = 0;
      GuiScreen.func_73734_a(this.x, this.y, this.x + 85, this.y + 111, new Color(0, 0, 0, 90).getRGB());
      this.resetHover();
      if (this.hoveringModules) {
         GuiScreen.func_73734_a(
            this.x + 87,
            this.y + moduleCount * 15,
            this.x + 167,
            this.y + 2 + count * 15 + ModuleManager.getModulesInCategory(this.categories[this.currentHovered]).size() * 15,
            new Color(0, 0, 0, 90).getRGB()
         );
         GuiScreen.func_73734_a(
            this.x + 89, this.y + 2 + this.currentModuleHovered * 15, this.x + 163, this.y + 2 + (this.currentModuleHovered + 1) * 15, ThemeColor.COLOR
         );
      }

      GuiScreen.func_73734_a(
         this.x + 2,
         this.y + 2 + this.currentHovered * 15,
         this.x + 83,
         this.y + 2 + (this.currentHovered + 1) * 15,
         new Color(Colors.clientPicker.getColor().getRed(), Colors.clientPicker.getColor().getGreen(), Colors.clientPicker.getColor().getBlue(), 110).getRGB()
      );
      if (this.hoveringModules) {
         for (Module module : ModuleManager.getModulesInCategory(this.categories[this.currentHovered])) {
            FontUtil.drawString(module.getName(), this.x + 93, this.y + 6 + moduleCount * 15, module.isEnabled() ? ThemeColor.BRIGHT : -1);
            moduleCount++;
         }
      }

      for (Module.Category category : this.categories) {
         FontUtil.drawString(category.getName(), this.x + 5, this.y + 6 + count * 15, -1);
         count++;
      }

      this.width = 87;
      this.height = 107;
   }

   public void resetHover() {
      if (this.currentHovered < 0) {
         this.currentHovered = 0;
      }

      if (this.currentHovered > 6) {
         this.currentHovered = 6;
      }

      if (this.currentModuleHovered < 0) {
         this.currentModuleHovered = 0;
      }

      if (this.currentModuleHovered > ModuleManager.getModulesInCategory(this.categories[this.currentHovered]).size() - 1) {
         this.currentModuleHovered = ModuleManager.getModulesInCategory(this.categories[this.currentHovered]).size() - 1;
      }
   }

   @SubscribeEvent
   public void onKeyPress(KeyInputEvent event) {
      if (Keyboard.isKeyDown(200)) {
         if (this.hoveringModules) {
            this.currentModuleHovered--;
         } else {
            this.currentHovered--;
         }
      }

      if (Keyboard.isKeyDown(208)) {
         if (this.hoveringModules) {
            this.currentModuleHovered++;
         } else {
            this.currentHovered++;
         }
      }

      if (Keyboard.isKeyDown(205) && !this.hoveringModules) {
         this.hoveringModules = true;
      }

      if (Keyboard.isKeyDown(203)) {
         this.hoveringModules = false;
         this.currentModuleHovered = 0;
      }

      try {
         if ((Keyboard.isKeyDown(28) || Keyboard.isKeyDown(205)) && this.hoveringModules) {
            ModuleManager.getModulesInCategory(this.categories[this.currentHovered]).get(this.currentModuleHovered).toggle();
         }
      } catch (Exception var3) {
      }
   }
}
