package dev.futurex.futurex.command;

public class Command {
   String usage;
   String specialUsage;
   String description;

   public Command(String usage, String specialUsage, String description) {
      this.usage = usage;
      this.specialUsage = specialUsage;
      this.description = description;
   }

   public void onCommand(String[] args) {
   }

   public String getUsage() {
      return this.usage;
   }

   public String getDescription() {
      return this.description;
   }

   public String getUsageException() {
      return this.specialUsage;
   }
}
