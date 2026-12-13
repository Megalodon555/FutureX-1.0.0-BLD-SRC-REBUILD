package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.module.modules.client.HUD;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.player.InventoryUtil;
import dev.futurex.futurex.util.render.FontUtil;
import net.minecraft.init.Items;
import net.minecraft.util.text.TextFormatting;

public class Crystal extends HUDElement {
   public Crystal() {
      super("Crystal", 2, 57, HUDElement.Category.COMBAT, AnchorPoint.None);
   }

   @Override
   public void renderElement() {
      FontUtil.drawString(
         "Crystals: " + TextFormatting.WHITE + InventoryUtil.getItemCount(Items.field_185158_cP),
         this.x,
         this.y,
         HUD.colorSync.getValue() ? ThemeColor.BRIGHT : ThemeColor.GRAY
      );
      this.width = FutureX.fontManager.getCustomFont().func_78256_a("Crystals: " + InventoryUtil.getItemCount(Items.field_185158_cP)) + 2;
   }
}
