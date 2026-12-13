package dev.futurex.futurex.gui.main;

import dev.futurex.futurex.gui.window.Window;
import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.module.modules.client.ClickGUI;
import dev.futurex.futurex.util.client.MathUtil;
import dev.futurex.futurex.util.render.GUIUtil;
import java.io.IOException;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;

public class WindowScreen extends GuiScreen {
   public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
      super.func_73863_a(mouseX, mouseY, partialTicks);
      Window.drawSideBar();

      for (Window window : Window.windows) {
         GlStateManager.func_179094_E();
         GlStateManager.func_179098_w();
         GlStateManager.func_179152_a(
            MathUtil.clamp((float)window.animationManager.getAnimationFactor(), 0.0F, 1.0F),
            MathUtil.clamp((float)window.animationManager.getAnimationFactor(), 0.0F, 1.0F),
            1.0F
         );
         if (window.animationManager.getAnimationFactor() > 0.05) {
            window.mouseListen();
            window.mouseWheelListen();
            window.drawWindowTitle();
            window.drawWindowBase();
            window.drawWindow();
            window.reset();
         }

         GlStateManager.func_179121_F();
      }

      GUIUtil.mouseListen(mouseX, mouseY);
   }

   public void func_73864_a(int mouseX, int mouseY, int mouseButton) throws IOException {
      super.func_73864_a(mouseX, mouseY, mouseButton);
      if (mouseButton == 0) {
         for (Window window : Window.windows) {
            window.lclickListen(mouseX, mouseY, mouseButton);
         }

         GUIUtil.lclickListen();
      }

      if (mouseButton == 1) {
         for (Window window : Window.windows) {
            window.rclickListen(mouseX, mouseY, mouseButton);
         }

         GUIUtil.rclickListen();
      }
   }

   public void func_146286_b(int mouseX, int mouseY, int state) {
      super.func_146286_b(mouseX, mouseY, state);
      if (state == 0) {
         for (Window window : Window.windows) {
            window.releaseListen(mouseX, mouseY, state);
         }

         GUIUtil.releaseListen();
      }
   }

   public void func_73869_a(char typedChar, int keyCode) throws IOException {
      super.func_73869_a(typedChar, keyCode);

      for (Window window : Window.windows) {
         window.keyListen(typedChar, keyCode);
      }

      GUIUtil.keyListen(keyCode);
   }

   public void func_146281_b() {
      try {
         super.func_146281_b();
         ModuleManager.getModuleByName("Console").disable();
         this.field_146297_k.field_71460_t.func_147706_e().func_148021_a();
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public boolean func_73868_f() {
      return ClickGUI.pauseGame.getValue();
   }
}
