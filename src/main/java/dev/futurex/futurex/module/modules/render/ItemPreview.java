package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.module.modules.client.Colors;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.util.render.FontUtil;
import dev.futurex.futurex.util.render.RenderUtil;
import java.awt.Color;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.world.storage.MapData;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class ItemPreview extends Module {
   public static Checkbox shulkers = new Checkbox("Shulkers", true);
   public static Checkbox maps = new Checkbox("Maps", true);

   public ItemPreview() {
      super("ItemPreview", Module.Category.RENDER, "Renders better tooltips");
   }

   @Override
   public void setup() {
      this.addSetting(shulkers);
      this.addSetting(maps);
   }

   public static void tooltipShulker(ItemStack itemStack, int x, int y, CallbackInfo callbackInfo) {
      if (itemStack.func_77978_p() != null
         && itemStack.func_77978_p().func_150297_b("BlockEntityTag", 10)
         && itemStack.func_77978_p().func_74775_l("BlockEntityTag").func_150297_b("Items", 9)) {
         callbackInfo.cancel();
         NonNullList<ItemStack> nonnulllist = NonNullList.func_191197_a(27, ItemStack.field_190927_a);
         ItemStackHelper.func_191283_b(itemStack.func_77978_p().func_74775_l("BlockEntityTag"), nonnulllist);
         GlStateManager.func_179147_l();
         GlStateManager.func_179101_C();
         RenderHelper.func_74518_a();
         GlStateManager.func_179140_f();
         GlStateManager.func_179097_i();
         int x1 = x + 12;
         int y1 = y - 12;
         int height = 57;
         int width = (int)Math.max(144.0F, FontUtil.getStringWidth(itemStack.func_82833_r()) + 3.0F);
         MixinInterface.mc.func_175599_af().field_77023_b = 300.0F;
         GuiScreen.func_73734_a(
            x1 - 4,
            y1 - 9,
            x1 + width + 1,
            y1 + 5,
            new Color(Colors.clientPicker.getColor().getRed(), Colors.clientPicker.getColor().getGreen(), Colors.clientPicker.getColor().getBlue(), 164)
               .getRGB()
         );
         GuiScreen.func_73734_a(x1 - 4, y1 + 5, x1 + width + 1, y1 + height + 3, new Color(0, 0, 0, 144).getRGB());
         FontUtil.drawString(itemStack.func_82833_r(), x1 - 2, y1 - 6, new Color(255, 255, 255).getRGB());
         GlStateManager.func_179147_l();
         GlStateManager.func_179141_d();
         GlStateManager.func_179098_w();
         GlStateManager.func_179145_e();
         GlStateManager.func_179126_j();
         RenderHelper.func_74520_c();

         for (int i = 0; i < nonnulllist.size(); i++) {
            int iX = x + i % 9 * 16 + 11;
            int iY = y + i / 9 * 16 - 11 + 8;
            ItemStack stack = (ItemStack)nonnulllist.get(i);
            MixinInterface.mc.func_175599_af().func_180450_b(stack, iX, iY);
            MixinInterface.mc.func_175599_af().func_180453_a(MixinInterface.mc.field_71466_p, stack, iX, iY, null);
         }

         RenderHelper.func_74518_a();
         MixinInterface.mc.func_175599_af().field_77023_b = 0.0F;
         GlStateManager.func_179145_e();
         GlStateManager.func_179126_j();
         RenderHelper.func_74519_b();
         GlStateManager.func_179091_B();
      }
   }

   public static void tooltipMap(ItemStack itemStack, int x, int y, CallbackInfo info) {
      if (!itemStack.field_190928_g && itemStack.func_77973_b() instanceof ItemMap) {
         MapData mapData = ((ItemMap)itemStack.func_77973_b()).func_77873_a(itemStack, MixinInterface.mc.field_71441_e);
         if (mapData != null) {
            info.cancel();
            GlStateManager.func_179094_E();
            GlStateManager.func_179124_c(1.0F, 1.0F, 1.0F);
            GlStateManager.func_179137_b(x + 6, y + 6, 0.0);
            GlStateManager.func_179152_a(1.0F, 1.0F, 0.0F);
            MixinInterface.mc.func_110434_K().func_110577_a(ItemRenderer.field_110931_c);
            RenderHelper.func_74518_a();
            GL11.glDepthRange(0.0, 0.01);
            RenderUtil.bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            RenderUtil.bufferbuilder.func_181662_b(-7.0, 135.0, 0.0).func_187315_a(0.0, 1.0).func_181675_d();
            RenderUtil.bufferbuilder.func_181662_b(135.0, 135.0, 0.0).func_187315_a(1.0, 1.0).func_181675_d();
            RenderUtil.bufferbuilder.func_181662_b(135.0, -7.0, 0.0).func_187315_a(1.0, 0.0).func_181675_d();
            RenderUtil.bufferbuilder.func_181662_b(-7.0, -7.0, 0.0).func_187315_a(0.0, 0.0).func_181675_d();
            RenderUtil.tessellator.func_78381_a();
            GL11.glDepthRange(0.0, 1.0);
            RenderHelper.func_74519_b();
            GlStateManager.func_179097_i();
            GL11.glDepthRange(0.0, 0.01);
            MixinInterface.mc.field_71460_t.func_147701_i().func_148250_a(mapData, false);
            GL11.glDepthRange(0.0, 1.0);
            GlStateManager.func_179126_j();
            GlStateManager.func_179121_F();
         }
      }
   }
}
