package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import java.awt.Color;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.item.ItemStack;

public class Inventory extends HUDElement {
   public Inventory() {
      super("Inventory", 400, 2, HUDElement.Category.MISC, AnchorPoint.None);
      this.width = 146;
      this.height = 50;
   }

   @Override
   public void renderElement() {
      GlStateManager.func_179141_d();
      GuiScreen.func_73734_a(this.x, this.y, this.x + 145, this.y + 48, new Color(0, 0, 0, 125).getRGB());
      GlStateManager.func_179118_c();
      int slotX = 0;
      int slotY = 0;
      RenderHelper.func_74520_c();

      for (ItemStack stack : mc.field_71439_g.field_71071_by.field_70462_a) {
         if (mc.field_71439_g.field_71071_by.field_70462_a.indexOf(stack) >= 9) {
            mc.func_175599_af().func_180450_b(stack, this.x + slotX, this.y + slotY);
            mc.func_175599_af().func_175030_a(mc.field_71466_p, stack, this.x + slotX, this.y + slotY);
            if (slotX < 128) {
               slotX += 16;
            } else {
               slotX = 0;
               slotY += 16;
            }
         }
      }

      RenderHelper.func_74518_a();
   }
}
