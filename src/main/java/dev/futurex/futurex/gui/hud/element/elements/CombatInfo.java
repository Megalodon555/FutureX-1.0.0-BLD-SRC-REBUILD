package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.module.modules.client.HUD;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;
import net.minecraft.util.text.TextFormatting;

public class CombatInfo extends HUDElement {
   public CombatInfo() {
      super("CombatInfo", 2, 70, HUDElement.Category.COMBAT, AnchorPoint.None);
   }

   @Override
   public void renderElement() {
      FontUtil.drawString(
         "AC:" + this.getEnabled(ModuleManager.getModuleByName("AutoCrystal")), this.x, this.y, HUD.colorSync.getValue() ? ThemeColor.BRIGHT : ThemeColor.GRAY
      );
      FontUtil.drawString(
         "AB:" + this.getEnabled(ModuleManager.getModuleByName("AutoBed")), this.x, this.y + 11, HUD.colorSync.getValue() ? ThemeColor.BRIGHT : ThemeColor.GRAY
      );
      FontUtil.drawString(
         "KA:" + this.getEnabled(ModuleManager.getModuleByName("Aura")), this.x, this.y + 22, HUD.colorSync.getValue() ? ThemeColor.BRIGHT : ThemeColor.GRAY
      );
      FontUtil.drawString(
         "AT:" + this.getEnabled(ModuleManager.getModuleByName("AutoTrap")),
         this.x,
         this.y + 33,
         HUD.colorSync.getValue() ? ThemeColor.BRIGHT : ThemeColor.GRAY
      );
      FontUtil.drawString(
         "SP:" + this.getEnabled(ModuleManager.getModuleByName("Speed")), this.x, this.y + 44, HUD.colorSync.getValue() ? ThemeColor.BRIGHT : ThemeColor.GRAY
      );
      this.width = FutureX.fontManager.getCustomFont().func_78256_a("AC: OFF") + 2;
      this.height = 70;
   }

   public String getEnabled(Module module) {
      return module.isEnabled() ? TextFormatting.GREEN + " ON" : TextFormatting.RED + " OFF";
   }
}
