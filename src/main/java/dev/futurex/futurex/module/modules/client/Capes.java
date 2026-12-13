package dev.futurex.futurex.module.modules.client;

import dev.futurex.futurex.module.Module;

public class Capes extends Module {
   public Capes() {
      super("Capes", Module.Category.CLIENT, "Adds a custom cape to the player");
      this.setDrawn(false);
   }
}
