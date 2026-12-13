package dev.futurex.futurex.gui.main;

import dev.futurex.futurex.gui.hud.HUDFrame;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.managers.HUDElementManager;
import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.module.modules.client.ClickGUI;
import dev.futurex.futurex.util.render.GUIUtil;
import java.io.IOException;
import net.minecraft.client.gui.GuiScreen;

public class HUDScreen extends GuiScreen {
   public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
      super.func_73863_a(mouseX, mouseY, partialTicks);

      for (HUDFrame frame : HUDFrame.frames) {
         frame.mouseWheelListen();
         frame.renderHUDFrame();
      }

      for (HUDElement element : HUDElementManager.getComponents()) {
         element.renderElementOverlay();
      }

      GUIUtil.mouseListen(mouseX, mouseY);
   }

   public void func_73864_a(int mouseX, int mouseY, int mouseButton) throws IOException {
      super.func_73864_a(mouseX, mouseY, mouseButton);
      if (mouseButton == 0) {
         for (HUDFrame frame : HUDFrame.frames) {
            frame.lclickListen();
         }

         for (HUDElement element : HUDElementManager.getComponents()) {
            element.lclickListen(mouseButton);
         }

         GUIUtil.lclickListen();
      }

      if (mouseButton == 1) {
         for (HUDFrame frame : HUDFrame.frames) {
            frame.rclickListen();
         }

         for (HUDElement element : HUDElementManager.getComponents()) {
            element.rclickListen();
         }

         GUIUtil.rclickListen();
      }
   }

   public void func_146286_b(int mouseX, int mouseY, int state) {
      super.func_146286_b(mouseX, mouseY, state);
      if (state == 0) {
         for (HUDFrame frame : HUDFrame.frames) {
            frame.releaseListen();
         }

         for (HUDElement element : HUDElementManager.getComponents()) {
            element.releaseListen();
         }

         GUIUtil.releaseListen();
      }
   }

   public void func_73869_a(char typedChar, int keyCode) throws IOException {
      super.func_73869_a(typedChar, keyCode);
      GUIUtil.keyListen(keyCode);
   }

   public void func_146281_b() {
      try {
         super.func_146281_b();
         ModuleManager.getModuleByName("HUD").disable();
         this.field_146297_k.field_71460_t.func_147706_e().func_148021_a();
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public boolean func_73868_f() {
      return ClickGUI.pauseGame.getValue();
   }
}
