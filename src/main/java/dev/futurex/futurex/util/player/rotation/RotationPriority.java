package dev.futurex.futurex.util.player.rotation;

public enum RotationPriority {
   Highest(200),
   High(100),
   Normal(0),
   Low(-100),
   Lowest(-200);

   int priority;

   private RotationPriority(int priority) {
      this.priority = priority;
   }

   public int getPriority() {
      return this.priority;
   }
}
