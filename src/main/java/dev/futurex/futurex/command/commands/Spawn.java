package dev.futurex.futurex.command.commands;

import dev.futurex.futurex.command.Command;
import dev.futurex.futurex.util.client.MessageUtil;
import dev.futurex.futurex.util.world.WorldUtil;

public class Spawn extends Command {
   int offset = 6641;

   public Spawn() {
      super("spawn", "[name]", "Spawns a fakeplayer");
   }

   @Override
   public void onCommand(String[] args) {
      this.offset++;
      if (args.length >= 1) {
         WorldUtil.createFakePlayer(args[1], true, true, true, false, this.offset);
         MessageUtil.addOutput("Spawned fakeplayer with name " + args[1] + "!");
      } else {
         MessageUtil.usageException(this.getUsage(), this.getUsageException());
      }
   }
}
