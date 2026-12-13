package dev.futurex.futurex.command.commands;

import dev.futurex.futurex.command.Command;
import dev.futurex.futurex.util.client.MessageUtil;

public class Follow extends Command {
   public Follow() {
      super("follow", "[add/remove] [player name]", "Follows a specified player");
   }

   @Override
   public void onCommand(String[] args) {
      if (args.length <= 2) {
         MessageUtil.usageException(this.getUsage(), this.getUsageException());
      }
   }
}
