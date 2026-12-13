package dev.futurex.futurex.module.modules.combat;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.keybind.Keybind;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.player.InventoryUtil;
import dev.futurex.futurex.util.world.Timer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.InventoryEffectRenderer;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.init.Items;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import org.lwjgl.input.Keyboard;

public class AutoArmor extends Module {
   public static Slider delay = new Slider("Delay", 0.0, 200.0, 1000.0, 0);
   public static Checkbox curse = new Checkbox("Ignore Curse", true);
   public static Checkbox elytra = new Checkbox("Prefer Elytra", false);
   public static Keybind elytraKey = new Keybind("Elytra Key", 0);
   Timer delayTimer = new Timer();
   boolean elytraPressed = false;

   public AutoArmor() {
      super("AutoArmor", Module.Category.COMBAT, "Automatically replaces armor");
   }

   @Override
   public void setup() {
      this.addSetting(delay);
      this.addSetting(curse);
      this.addSetting(elytra);
      this.addSetting(elytraKey);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (Keyboard.isKeyDown(elytraKey.getKey())) {
            this.elytraPressed = !this.elytraPressed;
         }

         if (((ItemStack)mc.field_71439_g.field_71069_bz.func_75138_a().get(6)).func_77973_b().equals(Items.field_185160_cR)) {
            this.elytraPressed = false;
         }

         this.switchArmor(5, this.findBestArmor(EntityEquipmentSlot.HEAD));
         this.switchArmor(6, this.findBestArmor(EntityEquipmentSlot.CHEST));
         this.switchArmor(7, this.findBestArmor(EntityEquipmentSlot.LEGS));
         this.switchArmor(8, this.findBestArmor(EntityEquipmentSlot.FEET));
      }
   }

   public void switchArmor(int outgoing, int incoming) {
      if (this.delayTimer.passed((long)delay.getValue(), Timer.Format.System)) {
         this.delayTimer.reset();
      } else if (!(mc.field_71462_r instanceof GuiContainer) || mc.field_71462_r instanceof InventoryEffectRenderer) {
         if (((ItemStack)mc.field_71439_g.field_71069_bz.func_75138_a().get(outgoing)).func_77973_b().equals(Items.field_190931_a) || this.elytraPressed) {
            if (incoming != -1 && outgoing != -1) {
               if (incoming <= 4) {
                  mc.field_71442_b.func_187098_a(mc.field_71439_g.field_71069_bz.field_75152_c, incoming, 0, ClickType.PICKUP, mc.field_71439_g);
                  mc.field_71442_b.func_187098_a(mc.field_71439_g.field_71069_bz.field_75152_c, outgoing, 0, ClickType.PICKUP, mc.field_71439_g);
               } else {
                  mc.field_71442_b.func_187098_a(mc.field_71439_g.field_71069_bz.field_75152_c, incoming, 0, ClickType.QUICK_MOVE, mc.field_71439_g);
               }
            }
         }
      }
   }

   public int findBestArmor(EntityEquipmentSlot armorType) {
      int slot = -1;
      List<AutoArmor.Armor> armorList = new ArrayList<>();

      for (int i = 0; i < mc.field_71439_g.field_71069_bz.func_75138_a().size(); i++) {
         if (i != 0
            && i != 5
            && i != 6
            && i != 7
            && i != 8
            && (!curse.getValue() || !EnchantmentHelper.func_190938_b((ItemStack)mc.field_71439_g.field_71069_bz.func_75138_a().get(i)))
            && ((ItemStack)mc.field_71439_g.field_71069_bz.func_75138_a().get(i)).func_77973_b() instanceof ItemArmor) {
            ItemArmor armor = (ItemArmor)((ItemStack)mc.field_71439_g.field_71069_bz.func_75138_a().get(i)).func_77973_b();
            if (armorType.equals(armor.field_77881_a)) {
               armorList.add(
                  new AutoArmor.Armor(
                     i,
                     armor.field_77879_b
                        + EnchantmentHelper.func_77506_a(Enchantments.field_180310_c, (ItemStack)mc.field_71439_g.field_71069_bz.func_75138_a().get(i))
                  )
               );
            }
         }
      }

      return (!armorType.equals(EntityEquipmentSlot.CHEST) || !elytra.getValue()) && !this.elytraPressed
         ? armorList.stream().max(Comparator.comparing(armorx -> armorx.getDurability())).orElse(null).getSlot()
         : InventoryUtil.getInventoryItemSlot(Items.field_185160_cR, true);
   }

   public class Armor {
      int slot;
      int durability;

      public Armor(int slot, int durability) {
         this.slot = slot;
         this.durability = durability;
      }

      public int getSlot() {
         return this.slot;
      }

      public int getDurability() {
         return this.durability;
      }
   }
}
