package dev.futurex.futurex.module.modules.combat;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.player.InventoryUtil;
import dev.futurex.futurex.util.player.PlayerUtil;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import org.lwjgl.input.Mouse;

public class AutoTotem extends Module {
   public static Slider health = new Slider("Health", 0.1, 24.0, 36.0, 1);
   public static Checkbox swordGap = new Checkbox("Sword Gapple", true);
   public static Checkbox forceGap = new Checkbox("Force Gapple", false);
   public static Checkbox hotbar = new Checkbox("Search Hotbar", false);

   public AutoTotem() {
      super("AutoTotem", Module.Category.COMBAT, "Automatically replaces totems");
   }

   @Override
   public void setup() {
      this.addSetting(health);
      this.addSetting(swordGap);
      this.addSetting(forceGap);
      this.addSetting(hotbar);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         Item searching = Items.field_190931_a;
         if (health.getValue() > PlayerUtil.getHealth()) {
            searching = Items.field_190929_cY;
         } else if (InventoryUtil.getHeldItem(Items.field_151048_u) && swordGap.getValue()) {
            searching = Items.field_151153_ao;
         } else if (forceGap.getValue() && Mouse.isButtonDown(1)) {
            searching = Items.field_151153_ao;
         }

         if (mc.field_71439_g.func_184592_cb().func_77973_b() != searching) {
            if (mc.field_71462_r == null) {
               if (InventoryUtil.getInventoryItemSlot(searching, hotbar.getValue()) != -1) {
                  InventoryUtil.moveItemToOffhand(InventoryUtil.getInventoryItemSlot(searching, hotbar.getValue()));
               } else {
                  if (InventoryUtil.getInventoryItemSlot(searching, hotbar.getValue()) != -1) {
                     InventoryUtil.moveItemToOffhand(InventoryUtil.getInventoryItemSlot(searching, hotbar.getValue()));
                  }
               }
            }
         }
      }
   }

   @Override
   public String getHUDData() {
      return " " + InventoryUtil.getItemCount(Items.field_190929_cY);
   }
}
