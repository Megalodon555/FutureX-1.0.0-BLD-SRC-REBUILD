package dev.futurex.futurex.managers;

import com.google.common.collect.Lists;
import dev.futurex.futurex.command.Command;
import dev.futurex.futurex.command.commands.Cancel;
import dev.futurex.futurex.command.commands.Client;
import dev.futurex.futurex.command.commands.Commands;
import dev.futurex.futurex.command.commands.Config;
import dev.futurex.futurex.command.commands.Drawn;
import dev.futurex.futurex.command.commands.Dupe;
import dev.futurex.futurex.command.commands.Enemy;
import dev.futurex.futurex.command.commands.Friend;
import dev.futurex.futurex.command.commands.GoTo;
import dev.futurex.futurex.command.commands.HClip;
import dev.futurex.futurex.command.commands.Modules;
import dev.futurex.futurex.command.commands.Panic;
import dev.futurex.futurex.command.commands.Peek;
import dev.futurex.futurex.command.commands.Spawn;
import dev.futurex.futurex.command.commands.Toggle;
import dev.futurex.futurex.command.commands.VClip;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraftforge.common.MinecraftForge;

public class CommandManager {
   static List<Command> commands = Lists.newArrayList(
      new Command[]{
         new Toggle(),
         new Dupe(),
         new Friend(),
         new HClip(),
         new VClip(),
         new GoTo(),
         new Panic(),
         new Config(),
         new Cancel(),
         new Peek(),
         new Drawn(),
         new Client(),
         new Enemy(),
         new Commands(),
         new Modules(),
         new Spawn()
      }
   );

   public CommandManager() {
      MinecraftForge.EVENT_BUS.register(this);
   }

   public static List<Command> getCommands() {
      return commands;
   }

   public static Command getCommandByUsage(String name) {
      return commands.stream().filter(command -> command.getUsage().equalsIgnoreCase(name)).findFirst().orElse(null);
   }

   public static Command getCommandByClass(Class<?> clazz) {
      return commands.stream().filter(command -> command.getClass().equals(clazz)).findFirst().orElse(null);
   }

   public static List<Command> predictCommands(String command) {
      return commands.stream().filter(predictCommand -> predictCommand.getUsage().startsWith(command)).collect(Collectors.toList());
   }
}
