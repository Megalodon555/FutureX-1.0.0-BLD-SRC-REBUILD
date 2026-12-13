package dev.futurex.futurex.module.modules.misc;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.util.client.MessageUtil;
import dev.futurex.futurex.util.world.WorldUtil;

public class FakePlayer extends Module {
   public static Mode mode = new Mode("Mode", "Single", "Multi");
   public static Mode name = new Mode("Name", "SirNotMeme", "popbob", "Fit", "xcc2", "S8N", "Joe");
   public static Checkbox inventory = new Checkbox("Copy Inventory", true);
   public static Checkbox angles = new Checkbox("Copy Angles", true);

   public FakePlayer() {
      super("FakePlayer", Module.Category.MISC, "Creates a fake motionless player");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(name);
      this.addSetting(inventory);
      this.addSetting(angles);
   }

   @Override
   public void onUpdate() {
      if (mc.field_71441_e == null) {
         this.disable();
      }
   }

   @Override
   public void onEnable() {
      if (!this.nullCheck()) {
         if (mode.getValue() == 0) {
            WorldUtil.createFakePlayer(name.getMode(name.getValue()), inventory.getValue(), angles.getValue(), true, false, -6640);
         }

         MessageUtil.sendClientMessage("Spawning fake player!");
      }
   }

   @Override
   public void onDisable() {
      mc.field_71441_e.func_73028_b(-6640);
   }
}
