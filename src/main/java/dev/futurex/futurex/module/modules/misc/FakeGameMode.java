package dev.futurex.futurex.module.modules.misc;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.util.client.MessageUtil;
import net.minecraft.world.GameType;

public class FakeGameMode extends Module {
   public static Mode mode = new Mode("Mode", "Creative", "Spectator", "Adventure", "Survival");
   public static Checkbox noHandshake = new Checkbox("No Handshake", true);

   public FakeGameMode() {
      super("FakeGameMode", Module.Category.MISC, "Changes gamemode to creative client-side");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(noHandshake);
   }

   @Override
   public void onEnable() {
      if (!this.nullCheck()) {
         MessageUtil.sendClientMessage("Changing gamemode to " + mode.getMode(mode.getValue()) + "!");
      }
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         switch (mode.getValue()) {
            case 0:
               mc.field_71442_b.func_78746_a(GameType.CREATIVE);
               break;
            case 1:
               mc.field_71442_b.func_78746_a(GameType.SPECTATOR);
               break;
            case 2:
               mc.field_71442_b.func_78746_a(GameType.ADVENTURE);
               break;
            case 3:
               mc.field_71439_g.func_71033_a(GameType.SURVIVAL);
         }
      }
   }

   @Override
   public void onDisable() {
      mc.field_71442_b.func_78746_a(GameType.SURVIVAL);
   }
}
