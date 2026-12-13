package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.module.modules.client.HUD;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.player.MotionUtil;
import dev.futurex.futurex.util.render.FontUtil;
import net.minecraft.util.text.TextFormatting;

public class Speed extends HUDElement {
   public Speed() {
      super("Speed", 2, 46, HUDElement.Category.INFO, AnchorPoint.BottomRight);
   }

   @Override
   public void renderElement() {
      FontUtil.drawString(
         "Speed " + TextFormatting.WHITE + MotionUtil.getSpeed(), this.x, this.y, HUD.colorSync.getValue() ? ThemeColor.BRIGHT : ThemeColor.GRAY
      );
      this.width = FutureX.fontManager.getCustomFont().func_78256_a("Speed " + TextFormatting.WHITE + MotionUtil.getSpeed()) + 2;
   }
}
