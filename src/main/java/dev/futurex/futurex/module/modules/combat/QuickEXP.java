package dev.futurex.futurex.module.modules.combat;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.keybind.Keybind;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.combat.EnemyUtil;
import dev.futurex.futurex.util.player.InventoryUtil;
import net.minecraft.init.Items;
import net.minecraft.network.play.client.CPacketPlayer.Rotation;
import org.lwjgl.input.Keyboard;

public class QuickEXP extends Module {
   public static Mode mode = new Mode("Mode", "Packet", "AutoMend", "Throw");
   public static Slider delay = new Slider("Throw Delay", 0.0, 0.0, 4.0, 0);
   public static Checkbox stopEXP = new Checkbox("Stop EXP", false);
   public static Checkbox footEXP = new Checkbox("FootEXP", false);
   public static Keybind mendKey = new Keybind("Mend Key", 0);

   public QuickEXP() {
      super("QuickEXP", Module.Category.COMBAT, "Throws EXP much faster");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(delay);
      this.addSetting(stopEXP);
      this.addSetting(footEXP);
      this.addSetting(mendKey);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (stopEXP.getValue() && EnemyUtil.getArmor(mc.field_71439_g) == 100.0F) {
            mc.field_71439_g.func_184597_cx();
         } else {
            if (InventoryUtil.getHeldItem(Items.field_151062_by)) {
               mc.field_71467_ac = (int)delay.getValue();
            }

            if (Keyboard.isKeyDown(mendKey.getKey()) && mode.getValue() != 2) {
               switch (mode.getValue()) {
                  case 0:
                     InventoryUtil.switchToSlotGhost(Items.field_151062_by);
                     break;
                  case 1:
                     InventoryUtil.switchToSlot(Items.field_151062_by);
               }

               if (footEXP.getValue()) {
                  mc.field_71439_g.field_71174_a.func_147297_a(new Rotation(0.0F, 90.0F, true));
               }

               mc.func_147121_ag();
            }
         }
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
