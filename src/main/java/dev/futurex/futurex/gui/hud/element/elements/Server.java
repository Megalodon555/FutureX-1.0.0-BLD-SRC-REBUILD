package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.module.modules.client.HUD;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;

public class Server extends HUDElement {
   public Server() {
      super("Server", 2, 46, HUDElement.Category.INFO, AnchorPoint.None);
   }

   @Override
   public void renderElement() {
      String server;
      if (!mc.func_71356_B()) {
         server = mc.func_147104_D().field_78845_b;
      } else {
         server = "SinglePlayer";
      }

      FontUtil.drawString(server, this.x, this.y, HUD.colorSync.getValue() ? ThemeColor.BRIGHT : ThemeColor.GRAY);
      this.width = FutureX.fontManager.getCustomFont().func_78256_a(server) + 2;
   }
}
