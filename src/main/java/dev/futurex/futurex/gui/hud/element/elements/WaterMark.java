package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.module.modules.client.HUD;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.text.TextFormatting;

public class WaterMark extends HUDElement {
   public static Slider scale = new Slider("Scale", 0.0, 1.0, 10.0, 1);

   public WaterMark() {
      super("WaterMark", 2, 2, HUDElement.Category.MISC, AnchorPoint.TopRight);
   }

   @Override
   public void setup() {
      this.addSetting(scale);
   }

   @Override
   public void renderElement() {
      GlStateManager.func_179094_E();
      GlStateManager.func_179139_a(scale.getValue(), scale.getValue(), scale.getValue());
      FontUtil.drawString("FutureX " + TextFormatting.WHITE + "1.0.0", this.x, this.y, HUD.colorSync.getValue() ? ThemeColor.BRIGHT : -1);
      GlStateManager.func_179121_F();
      this.width = (int)(scale.getValue() * FutureX.fontManager.getCustomFont().func_78256_a("FutureX " + TextFormatting.WHITE + "1.0.0") + 2.0);
      this.height = (int)(scale.getValue() * (mc.field_71466_p.field_78288_b + 3));
   }
}
