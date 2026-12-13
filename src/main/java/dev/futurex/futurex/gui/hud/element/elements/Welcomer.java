package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.module.modules.client.HUD;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;

public class Welcomer extends HUDElement {
   public static Mode mode = new Mode("Mode", "Dynamic", "Static");

   public Welcomer() {
      super("Welcomer", 200, 2, HUDElement.Category.MISC, AnchorPoint.None);
   }

   @Override
   public void setup() {
      this.addSetting(mode);
   }

   @Override
   public void renderElement() {
      FontUtil.drawString("Welcome " + mc.field_71439_g.func_70005_c_() + "! :^)", this.x, this.y, HUD.colorSync.getValue() ? ThemeColor.BRIGHT : -1);
      this.width = FutureX.fontManager.getCustomFont().func_78256_a("Welcome " + mc.field_71439_g.func_70005_c_() + "! :^)") + 2;
   }
}
