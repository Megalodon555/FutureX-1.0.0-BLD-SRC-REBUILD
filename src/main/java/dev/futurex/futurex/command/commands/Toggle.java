package dev.futurex.futurex.command.commands;

import dev.futurex.futurex.command.Command;
import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.util.client.MessageUtil;
import net.minecraft.util.text.TextFormatting;

public class Toggle extends Command {
   public Toggle() {
      super("toggle", "[module name]", "Toggles the specified module");
   }

   @Override
   public void onCommand(String[] args) {
      if (args.length >= 1) {
         for (Module m : ModuleManager.getModules()) {
            if (m.getName().equalsIgnoreCase(args[1])) {
               m.toggle();
               if (m.isEnabled()) {
                  MessageUtil.addOutput(m.getName() + " is now " + TextFormatting.GREEN + "ENABLED");
               } else {
                  MessageUtil.addOutput(m.getName() + " is now " + TextFormatting.RED + "DISABLED");
               }
            }
         }
      } else {
         MessageUtil.usageException(this.getUsage(), this.getUsageException());
      }
   }
}
