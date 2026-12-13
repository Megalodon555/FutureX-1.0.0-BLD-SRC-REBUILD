package dev.futurex.futurex.module.modules.misc;

import dev.futurex.futurex.managers.config.ConfigManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class ChatLogger extends Module {
   public static Checkbox numbers = new Checkbox("Only Numbers", false);
   File txt;
   File folder;
   BufferedWriter out;

   public ChatLogger() {
      super("ChatLogger", Module.Category.MISC, "Logs chat to a file");
   }

   @Override
   public void setup() {
      this.addSetting(numbers);
   }

   @Override
   public void onEnable() {
      try {
         SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy-HH-mm");
         Date date = new Date();
         this.folder = new File(ConfigManager.config + File.separator + "logs");
         if (!this.folder.exists()) {
            this.folder.mkdirs();
         }

         String fileName = formatter.format(date) + "-chatlogs.txt";
         this.txt = new File(this.folder + File.separator + fileName);
         this.txt.createNewFile();
         this.out = new BufferedWriter(new FileWriter(this.txt));
      } catch (Exception var4) {
         var4.printStackTrace();
      }
   }

   @Override
   public void onDisable() {
      if (this.out != null) {
         try {
            this.out.close();
         } catch (Exception var2) {
            var2.printStackTrace();
         }
      }
   }

   @SubscribeEvent
   public void onChatRecieved(ClientChatReceivedEvent event) {
      try {
         String message = event.getMessage().func_150260_c();
         if (numbers.getValue()) {
            if (message.matches(".*\\d.*")) {
               this.out.write(message);
               this.out.write(endLine());
               this.out.flush();
            }
         } else {
            this.out.write(message);
            this.out.write(endLine());
            this.out.flush();
         }
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   public static String endLine() {
      return "\r\n";
   }
}
