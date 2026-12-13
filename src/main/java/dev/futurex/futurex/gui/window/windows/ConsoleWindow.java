package dev.futurex.futurex.gui.window.windows;

import com.mojang.realmsclient.gui.ChatFormatting;
import dev.futurex.futurex.gui.window.Window;
import dev.futurex.futurex.managers.CommandManager;
import dev.futurex.futurex.module.modules.client.Colors;
import dev.futurex.futurex.util.client.MathUtil;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;
import dev.futurex.futurex.util.render.GUIUtil;
import dev.futurex.futurex.util.render.Render2DUtil;
import dev.futurex.futurex.util.render.builder.Render2DBuilder;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextFormatting;
import org.lwjgl.input.Mouse;

public class ConsoleWindow extends Window {
   public static String typedCharacters = "";
   public static List<String> outputs = new ArrayList<>();
   public int scrollbar = 0;

   public ConsoleWindow() {
      super("Console", 100, 100, 305, 200, new ResourceLocation("futurex:console.png"));
   }

   @Override
   public void drawWindowBase() {
      Render2DUtil.drawRect(
         this.x - 2,
         (double)(this.y + 14),
         this.x + this.width + 2,
         (double)(this.y + 30 + this.height),
         1,
         new Color(36, 36, 36, 60).getRGB(),
         ThemeColor.COLOR,
         false,
         Render2DBuilder.Render2DMode.Both
      );
      Render2DUtil.drawRect(
         this.x,
         (double)(this.y + 14 + this.height),
         this.x + this.width - 28,
         (double)(this.y + 28 + this.height),
         1,
         new Color(18, 18, 18, 90).getRGB(),
         new Color(0, 0, 0, 90).getRGB(),
         false,
         Render2DBuilder.Render2DMode.Both
      );
   }

   @Override
   public void drawWindow() {
      int enterColor = ThemeColor.COLOR;
      if (GUIUtil.mouseOver(this.x + this.width - 27, this.y + 14 + this.height, this.x + this.width - 1, this.y + 28 + this.height)) {
         enterColor = new Color(
               Colors.clientPicker.getColor().getRed(),
               Colors.clientPicker.getColor().getGreen(),
               Colors.clientPicker.getColor().getBlue(),
               Colors.clientPicker.getColor().getAlpha() + 15
            )
            .getRGB();
         if (GUIUtil.ldown) {
            resetText();
         }
      }

      Render2DUtil.drawRect(
         this.x - 2,
         (double)(this.y + 14),
         this.x + this.width + 2,
         (double)(this.y + 30 + this.height),
         1,
         new Color(36, 36, 36, 60).getRGB(),
         ThemeColor.COLOR,
         false,
         Render2DBuilder.Render2DMode.Both
      );
      Render2DUtil.drawRect(
         this.x,
         (double)(this.y + 14 + this.height),
         this.x + this.width - 28,
         (double)(this.y + 28 + this.height),
         1,
         new Color(18, 18, 18, 90).getRGB(),
         new Color(0, 0, 0, 90).getRGB(),
         false,
         Render2DBuilder.Render2DMode.Both
      );
      Render2DUtil.drawRect(
         this.x + this.width - 9,
         (double)(this.y + 14 + 2),
         this.x + this.width - 1,
         (double)(this.y + 12 + this.height),
         1,
         new Color(36, 36, 36, 70).getRGB(),
         new Color(0, 0, 0, 70).getRGB(),
         false,
         Render2DBuilder.Render2DMode.Both
      );
      Render2DUtil.drawRect(
         this.x + this.width - 27,
         (double)(this.y + 14 + this.height),
         this.x + this.width - 1,
         (double)(this.y + 28 + this.height),
         1,
         enterColor,
         -1,
         false,
         Render2DBuilder.Render2DMode.Normal
      );
      FontUtil.drawString("Enter", this.x + this.width - 25, this.y + 17 + this.height, -1);
      Render2DUtil.drawRect(
         this.x + this.width - 9,
         (double)((int)MathUtil.clamp(this.y + this.height - 3 + MathUtil.clamp(this.scrollbar, -180.0F, 0.0F), this.y + 14, this.y + 28 + this.height)),
         this.x + this.width - 1,
         (double)((int)MathUtil.clamp(this.y + 12 + this.height + MathUtil.clamp(this.scrollbar, -180.0F, 0.0F), this.y + 14, this.y + 28 + this.height)),
         1,
         ThemeColor.COLOR,
         -1,
         false,
         Render2DBuilder.Render2DMode.Normal
      );
      int outputLength = 0;
      String[] command = this.getConsoleLine().split(" ");
      String predictionString = "";
      Collections.reverse(outputs);

      for (String output : outputs) {
         outputLength++;
         Render2DBuilder.prepareScissor(this.x, this.y + 14, this.x + this.width - 9, this.y + 14 + this.height);
         Render2DBuilder.translate(0, (int)(-MathUtil.clamp(this.scrollbar, -(16 * outputLength), 0.0F)));
         FontUtil.drawString(output, this.x + 3, this.y + 14 + this.height - 12 * outputLength, ThemeColor.BRIGHT);
         Render2DBuilder.translate(0, (int)MathUtil.clamp(this.scrollbar, -(16 * outputLength), 0.0F));
         Render2DBuilder.restoreScissor();
      }

      Collections.reverse(outputs);

      try {
         if ((!CommandManager.predictCommands(command[0]).isEmpty() || CommandManager.predictCommands(command[0]).size() != 0) && typedCharacters.length() > 0) {
            predictionString = CommandManager.predictCommands(command[0]).get(0).getUsage()
               + " "
               + (command.length < 2 ? CommandManager.predictCommands(command[0]).get(0).getUsageException() : "");
         }
      } catch (ArrayIndexOutOfBoundsException var7) {
      }

      FontUtil.drawString(predictionString, this.x + 3, this.y + 17 + this.height, ThemeColor.COLOR);
      String consoleLine = this.getConsoleLine();
      FontUtil.drawString(consoleLine, this.x + 3, this.y + 17 + this.height, -1);
      if (this.isTyping) {
         FontUtil.drawInsertionPoint(this.x + 3 + FontUtil.getTextWidth(consoleLine), this.y + 17 + this.height, -1);
      }
   }

   private static void executeCommand(String[] command) {
      try {
         outputs.add(TextFormatting.WHITE + "> " + CommandManager.getCommandByUsage(command[0]).getUsage());

         try {
            CommandManager.getCommandByUsage(command[0]).onCommand(command);
         } catch (Exception var2) {
            outputs.add(TextFormatting.RED + "Usage Incorrect!");
         }
      } catch (Exception var3) {
         outputs.add(TextFormatting.RED + "Invalid Command!");
      }
   }

   @Override
   public void keyListen(char typedChar, int keyCode) {
      if (this.isTyping) {
         if (keyCode == 28) {
            resetText();
         } else {
            String tempText = "";
            if (ChatAllowedCharacters.func_71566_a(typedChar)) {
               tempText = typedChar + "";
            } else if (keyCode == 14 && typedCharacters.length() >= 1) {
               typedCharacters = typedCharacters.substring(0, typedCharacters.length() - 1);
            }

            typedCharacters = typedCharacters + tempText;
         }
      }
   }

   @Override
   public void mouseWheelListen() {
      int scrollWheel = Mouse.getDWheel();
      if (GUIUtil.mouseOver(this.x, this.y, this.x + this.width, this.y + this.height)) {
         if (scrollWheel < 0) {
            this.scrollbar += 11;
         } else if (scrollWheel > 0) {
            this.scrollbar -= 11;
         }
      }
   }

   public static void resetText() {
      executeCommand(typedCharacters.split(" "));
      typedCharacters = "";
   }

   public String getConsoleLine() {
      if (!this.isTyping) {
         return ChatFormatting.WHITE + "Please enter a command ...";
      } else if (FontUtil.getStringWidth(ChatFormatting.WHITE + typedCharacters) < this.width) {
         return typedCharacters;
      } else {
         resetText();
         return "";
      }
   }
}
