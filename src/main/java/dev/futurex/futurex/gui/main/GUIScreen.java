package dev.futurex.futurex.gui.main;

import dev.futurex.futurex.gui.click.Frame;
import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.module.modules.client.ClickGUI;
import dev.futurex.futurex.util.render.FontUtil;
import dev.futurex.futurex.util.render.GUIUtil;
import java.io.IOException;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;

public class GUIScreen extends GuiScreen {
   public static String description = "";

   public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
      super.func_73863_a(mouseX, mouseY, partialTicks);

      for (Frame frame : Frame.frames) {
         frame.mouseWheelListen();
         frame.renderFrame();
      }

      if (ClickGUI.descriptions.getValue()) {
         FontUtil.drawString(
            description, new ScaledResolution(this.field_146297_k).func_78326_a() / 2 - FontUtil.getStringWidth(description) / 2.0F + 20.0F, 10.0F, -1
         );
      }

      GUIUtil.mouseListen(mouseX, mouseY);
   }

   public void func_73864_a(int mouseX, int mouseY, int mouseButton) throws IOException {
      super.func_73864_a(mouseX, mouseY, mouseButton);
      if (mouseButton == 0) {
         for (Frame frame : Frame.frames) {
            frame.lclickListen();
         }

         GUIUtil.lclickListen();
      }

      if (mouseButton == 1) {
         for (Frame frame : Frame.frames) {
            frame.rclickListen();
         }

         GUIUtil.rclickListen();
      }
   }

   public void func_146286_b(int mouseX, int mouseY, int state) {
      super.func_146286_b(mouseX, mouseY, state);
      if (state == 0) {
         for (Frame frame : Frame.frames) {
            frame.releaseListen();
         }

         GUIUtil.releaseListen();
      }
   }

   public void func_73869_a(char typedChar, int keyCode) throws IOException {
      super.func_73869_a(typedChar, keyCode);

      for (Frame frame : Frame.frames) {
         frame.keyListen(keyCode);
      }

      GUIUtil.keyListen(keyCode);
   }

   public void func_146281_b() {
      try {
         super.func_146281_b();
         ModuleManager.getModuleByName("ClickGUI").disable();
         this.field_146297_k.field_71460_t.func_147706_e().func_148021_a();
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public boolean func_73868_f() {
      return ClickGUI.pauseGame.getValue();
   }
}
