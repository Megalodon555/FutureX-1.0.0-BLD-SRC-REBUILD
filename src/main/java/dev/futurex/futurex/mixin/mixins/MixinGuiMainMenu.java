package dev.futurex.futurex.mixin.mixins;

import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.text.TextFormatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({GuiMainMenu.class})
public class MixinGuiMainMenu extends GuiScreen {
   @Inject(
      method = {"drawScreen"},
      at = {@At("TAIL")},
      cancellable = true
   )
   public void drawText(int mouseX, int mouseY, float partialTicks, CallbackInfo info) {
      FontUtil.drawString(FutureX.NAME + TextFormatting.WHITE + " " + "1.0.0", 2.0F, 2.0F, ThemeColor.BRIGHT);
   }
}
