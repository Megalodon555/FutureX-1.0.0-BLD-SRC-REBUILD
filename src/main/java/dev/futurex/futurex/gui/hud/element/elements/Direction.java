package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.module.modules.client.HUD;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.player.rotation.RotationUtil;
import dev.futurex.futurex.util.render.FontUtil;
import net.minecraft.util.text.TextFormatting;

public class Direction extends HUDElement {
   public Direction() {
      super("Direction", 2, 68, HUDElement.Category.INFO, AnchorPoint.BottomLeft);
   }

   @Override
   public void renderElement() {
      FontUtil.drawString(
         RotationUtil.getFacing() + " " + TextFormatting.WHITE + RotationUtil.getTowards(),
         this.x,
         this.y,
         HUD.colorSync.getValue() ? ThemeColor.BRIGHT : ThemeColor.GRAY
      );
      this.width = FutureX.fontManager.getCustomFont().func_78256_a(RotationUtil.getFacing() + " " + TextFormatting.WHITE + RotationUtil.getTowards()) + 2;
   }
}
