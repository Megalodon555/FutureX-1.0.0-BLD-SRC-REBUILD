package dev.futurex.futurex.module.modules.combat;

import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.player.InventoryUtil;
import dev.futurex.futurex.util.player.PlayerUtil;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import org.lwjgl.input.Mouse;

public class Offhand extends Module {
   public static Mode mode = new Mode("Mode", "Crystal", "Gapple", "Bed", "Chorus", "Totem");
   public static Mode fallbackMode = new Mode("Fallback", "Crystal", "Gapple", "Bed", "Chorus", "Totem");
   public static Slider health = new Slider("Health", 0.1, 16.0, 36.0, 1);
   public static Checkbox checks = new Checkbox("Checks", true);
   public static SubCheckbox caFunction = new SubCheckbox(checks, "AutoCrystal", false);
   public static SubCheckbox elytraCheck = new SubCheckbox(checks, "Elytra", false);
   public static SubCheckbox fallCheck = new SubCheckbox(checks, "Falling", false);
   public static Checkbox swordGap = new Checkbox("Sword Gapple", true);
   public static Checkbox forceGap = new Checkbox("Force Gapple", false);
   public static Checkbox hotbar = new Checkbox("Search Hotbar", false);

   public Offhand() {
      super("Offhand", Module.Category.COMBAT, "Switches items in the offhand to a totem when low on health");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(fallbackMode);
      this.addSetting(health);
      this.addSetting(checks);
      this.addSetting(swordGap);
      this.addSetting(forceGap);
      this.addSetting(hotbar);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         Item searching = Items.field_190929_cY;
         if (!(mc.field_71439_g.func_184613_cA() & elytraCheck.getValue())) {
            if (!(mc.field_71439_g.field_70143_R > 5.0F) || !fallCheck.getValue()) {
               if (ModuleManager.getModuleByName("AutoCrystal").isEnabled() || !caFunction.getValue()) {
                  switch (mode.getValue()) {
                     case 0:
                        searching = Items.field_185158_cP;
                        break;
                     case 1:
                        searching = Items.field_151153_ao;
                        break;
                     case 2:
                        searching = Items.field_151104_aV;
                        break;
                     case 3:
                        searching = Items.field_185161_cS;
                  }

                  if (health.getValue() > PlayerUtil.getHealth()) {
                     searching = Items.field_190929_cY;
                  } else if (InventoryUtil.getHeldItem(Items.field_151048_u) && swordGap.getValue()) {
                     searching = Items.field_151153_ao;
                  } else if (forceGap.getValue() && Mouse.isButtonDown(1)) {
                     searching = Items.field_151153_ao;
                  }

                  if (mc.field_71439_g.func_184592_cb().func_77973_b() != searching) {
                     if (mc.field_71462_r == null) {
                        if (InventoryUtil.getInventoryItemSlot(searching, !hotbar.getValue()) != -1) {
                           InventoryUtil.moveItemToOffhand(InventoryUtil.getInventoryItemSlot(searching, hotbar.getValue()));
                        } else {
                           switch (fallbackMode.getValue()) {
                              case 0:
                                 searching = Items.field_185158_cP;
                                 break;
                              case 1:
                                 searching = Items.field_151153_ao;
                                 break;
                              case 2:
                                 searching = Items.field_151104_aV;
                                 break;
                              case 3:
                                 searching = Items.field_185161_cS;
                                 break;
                              case 4:
                                 searching = Items.field_190929_cY;
                           }

                           if (mc.field_71439_g.func_184592_cb().func_77973_b() != searching) {
                              if (InventoryUtil.getInventoryItemSlot(searching, !hotbar.getValue()) != -1) {
                                 InventoryUtil.moveItemToOffhand(InventoryUtil.getInventoryItemSlot(searching, hotbar.getValue()));
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
