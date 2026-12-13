package dev.futurex.futurex.util.client;

import dev.futurex.futurex.gui.window.windows.ConsoleWindow;
import dev.futurex.futurex.mixin.MixinInterface;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;

public class MessageUtil implements MixinInterface {
   public static void sendClientMessage(String message) {
      mc.field_71456_v.func_146158_b().func_146234_a(new TextComponentString(TextFormatting.DARK_PURPLE + "[FutureX] " + TextFormatting.RESET + message), 69);
   }

   public static void sendRawClientMessage(String message) {
      mc.field_71456_v.func_146158_b().func_146234_a(new TextComponentString(message), 69);
   }

   public static void sendPublicMessage(String message) {
      mc.field_71439_g.func_71165_d(message);
   }

   public static void addOutput(String message) {
      ConsoleWindow.outputs.add("[FutureX] " + TextFormatting.WHITE + message);
   }

   public static void usageException(String usage, String specialUsage) {
      ConsoleWindow.outputs.add("[FutureX] " + TextFormatting.WHITE + "Usage: " + usage + " " + specialUsage);
   }

   public static String toUnicode(String s) {
      return s.toLowerCase()
         .replace("a", "ᴀ")
         .replace("b", "ʙ")
         .replace("c", "ᴄ")
         .replace("d", "ᴅ")
         .replace("e", "ᴇ")
         .replace("f", "ꜰ")
         .replace("g", "ɢ")
         .replace("h", "ʜ")
         .replace("i", "ɪ")
         .replace("j", "ᴊ")
         .replace("k", "ᴋ")
         .replace("l", "ʟ")
         .replace("m", "ᴍ")
         .replace("n", "ɴ")
         .replace("o", "ᴏ")
         .replace("p", "ᴘ")
         .replace("q", "ǫ")
         .replace("r", "ʀ")
         .replace("s", "ꜱ")
         .replace("t", "ᴛ")
         .replace("u", "ᴜ")
         .replace("v", "ᴠ")
         .replace("w", "ᴡ")
         .replace("x", "ˣ")
         .replace("y", "ʏ")
         .replace("z", "ᴢ");
   }
}
