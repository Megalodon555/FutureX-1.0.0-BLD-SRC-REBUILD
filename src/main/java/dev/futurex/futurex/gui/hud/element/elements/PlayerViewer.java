package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.render.Render2DUtil;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;

public class PlayerViewer extends HUDElement {
   public static Slider scale = new Slider("Scale", 0.0, 30.0, 100.0, 0);

   public PlayerViewer() {
      super("PlayerViewer", 400, 70, HUDElement.Category.MISC, AnchorPoint.None);
      this.height = 80;
      this.width = 50;
   }

   @Override
   public void setup() {
      this.addSetting(scale);
   }

   @Override
   public void renderElement() {
      if (mc.field_71439_g != null && mc.field_71441_e != null) {
         GlStateManager.func_179101_C();
         GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
         GlStateManager.func_179090_x();
         GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
         Render2DUtil.drawEntityOnScreen(this.x + 28, this.y + 67, (int)scale.getValue(), this.y + 13, mc.field_71439_g);
         GlStateManager.func_179091_B();
         GlStateManager.func_179098_w();
         GlStateManager.func_179147_l();
         GlStateManager.func_179120_a(770, 771, 1, 0);
      }
   }
}
