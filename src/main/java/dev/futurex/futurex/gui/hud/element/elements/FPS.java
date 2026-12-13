package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.module.modules.client.HUD;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.TextFormatting;

public class FPS extends HUDElement {
   public static Checkbox average = new Checkbox("Average", false);

   public FPS() {
      super("FPS", 2, 13, HUDElement.Category.INFO, AnchorPoint.BottomRight);
   }

   @Override
   public void setup() {
      this.addSetting(average);
   }

   @Override
   public void renderElement() {
      FontUtil.drawString(
         "FPS" + TextFormatting.WHITE + " " + Minecraft.func_175610_ah(), this.x, this.y, HUD.colorSync.getValue() ? ThemeColor.BRIGHT : ThemeColor.GRAY
      );
      this.width = FutureX.fontManager.getCustomFont().func_78256_a(Minecraft.func_175610_ah() + " FPS") + 2;
   }
}
