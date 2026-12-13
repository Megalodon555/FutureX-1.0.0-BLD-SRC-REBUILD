package dev.futurex.futurex.module.modules.misc;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.keybind.Keybind;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.player.InventoryUtil;
import dev.futurex.futurex.util.world.WorldUtil;
import net.minecraft.init.Items;
import org.lwjgl.input.Keyboard;

public class AutoDisconnect extends Module {
   public static Slider health = new Slider("Health", 0.0, 7.0, 36.0, 0);
   public static Checkbox noTotems = new Checkbox("No Totems", false);
   public static Checkbox visualRange = new Checkbox("Player in Range", false);
   public static Keybind disconnectKey = new Keybind("Disconnect Key", -2);

   public AutoDisconnect() {
      super("AutoDisconnect", Module.Category.MISC, "Automatically logs you out when you're low on health");
   }

   @Override
   public void setup() {
      this.addSetting(health);
      this.addSetting(noTotems);
      this.addSetting(visualRange);
      this.addSetting(disconnectKey);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (mc.field_71439_g.func_110143_aJ() <= health.getValue()) {
            WorldUtil.disconnectFromWorld(this);
         }

         if (InventoryUtil.getItemCount(Items.field_190929_cY) == 0 && noTotems.getValue()) {
            WorldUtil.disconnectFromWorld(this);
         }

         if (WorldUtil.getNearbyPlayers(20.0).size() > 0 && visualRange.getValue()) {
            WorldUtil.disconnectFromWorld(this);
         }

         if (Keyboard.isKeyDown(disconnectKey.getKey())) {
            WorldUtil.disconnectFromWorld(this);
         }
      }
   }

   @Override
   public String getHUDData() {
      return String.valueOf(health.getValue());
   }
}
