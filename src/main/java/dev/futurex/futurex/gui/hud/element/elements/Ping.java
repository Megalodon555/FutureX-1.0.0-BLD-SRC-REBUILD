package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.module.modules.client.HUD;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;
import net.minecraft.util.text.TextFormatting;

public class Ping extends HUDElement {
   public Ping() {
      super("Ping", 2, 24, HUDElement.Category.INFO, AnchorPoint.BottomRight);
   }

   @Override
   public void renderElement() {
      FontUtil.drawString(
         "Ping "
            + TextFormatting.WHITE
            + (!mc.func_71356_B() ? mc.func_147114_u().func_175102_a(mc.field_71439_g.func_110124_au()).func_178853_c() : -1)
            + " ms",
         this.x,
         this.y,
         HUD.colorSync.getValue() ? ThemeColor.BRIGHT : ThemeColor.GRAY
      );
      this.width = FutureX.fontManager
            .getCustomFont()
            .func_78256_a("Ping " + (!mc.func_71356_B() ? mc.func_147114_u().func_175102_a(mc.field_71439_g.func_110124_au()).func_178853_c() : -1) + " ms")
         + 2;
   }
}
