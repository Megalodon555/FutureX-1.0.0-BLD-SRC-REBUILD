package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.managers.TickManager;
import dev.futurex.futurex.module.modules.client.HUD;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;
import net.minecraft.util.text.TextFormatting;

public class TPS extends HUDElement {
   public TPS() {
      super("TPS", 2, 57, HUDElement.Category.INFO, AnchorPoint.BottomRight);
   }

   @Override
   public void renderElement() {
      FontUtil.drawString("TPS " + TextFormatting.WHITE + TickManager.getTPS(), this.x, this.y, HUD.colorSync.getValue() ? ThemeColor.BRIGHT : ThemeColor.GRAY);
      this.width = FutureX.fontManager.getCustomFont().func_78256_a(TickManager.getTPS() + " TPS") + 2;
   }
}
