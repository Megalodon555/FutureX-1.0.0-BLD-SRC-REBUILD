package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.util.render.FontUtil;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;

public class Armor extends HUDElement {
   public static Checkbox durability = new Checkbox("Durability", false);

   public Armor() {
      super("Armor", 200, 200, HUDElement.Category.COMBAT, AnchorPoint.None);
   }

   @Override
   public void setup() {
      this.addSetting(durability);
   }

   @Override
   public void renderElement() {
      GlStateManager.func_179098_w();
      int offset = 0;

      for (ItemStack itemStack : mc.field_71439_g.field_71071_by.field_70460_b) {
         offset++;
         if (!itemStack.func_190926_b()) {
            int x = (9 - offset) * 14;
            float durabilityScaled = (float)(itemStack.func_77958_k() - itemStack.func_77952_i()) / itemStack.func_77958_k() * 100.0F;
            int color = 2096896;
            if (durabilityScaled > 30.0F && durabilityScaled < 70.0F) {
               color = 16776960;
            } else if (durabilityScaled <= 30.0F) {
               color = 16711680;
            }

            if (durability.getValue()) {
               FontUtil.drawString(new StringBuilder().insert(0, (int)durabilityScaled).append('%').toString(), this.x - 70 + x, this.y - 16, color);
            }

            mc.func_175599_af().field_77023_b = 200.0F;
            mc.func_175599_af().func_180450_b(itemStack, this.x - 70 + x, this.y);
            mc.func_175599_af().func_180453_a(mc.field_71466_p, itemStack, this.x - 70 + x, this.y, "");
            mc.func_175599_af().field_77023_b = 0.0F;
            this.width = x - 8;
            this.height = 17;
         }
      }

      GlStateManager.func_179126_j();
      GlStateManager.func_179140_f();
   }
}
