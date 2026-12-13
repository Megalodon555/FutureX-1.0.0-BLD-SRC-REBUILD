package dev.futurex.futurex.util.player;

import dev.futurex.futurex.mixin.MixinInterface;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.CPacketHeldItemChange;

public class InventoryUtil implements MixinInterface {
   public static boolean getHeldItem(Item item) {
      return mc.field_71439_g.func_184614_ca().func_77973_b().equals(item) || mc.field_71439_g.func_184592_cb().func_77973_b().equals(item);
   }

   public static void switchToSlot(int slot) {
      if (slot != -1 && mc.field_71439_g.field_71071_by.field_70461_c != slot) {
         mc.field_71439_g.field_71071_by.field_70461_c = slot;
      }
   }

   public static void switchToSlot(Block block) {
      if (getBlockInHotbar(block) != -1 && mc.field_71439_g.field_71071_by.field_70461_c != getBlockInHotbar(block)) {
         mc.field_71439_g.field_71071_by.field_70461_c = getBlockInHotbar(block);
      }
   }

   public static void switchToSlot(Item item) {
      if (getHotbarItemSlot(item) != -1 && mc.field_71439_g.field_71071_by.field_70461_c != getHotbarItemSlot(item)) {
         mc.field_71439_g.field_71071_by.field_70461_c = getHotbarItemSlot(item);
      }
   }

   public static void switchToSlotGhost(int slot) {
      if (slot != -1 && mc.field_71439_g.field_71071_by.field_70461_c != slot) {
         mc.field_71439_g.field_71174_a.func_147297_a(new CPacketHeldItemChange(slot));
      }
   }

   public static void switchToSlotGhost(Block block) {
      if (getBlockInHotbar(block) != -1 && mc.field_71439_g.field_71071_by.field_70461_c != getBlockInHotbar(block)) {
         mc.field_71439_g.field_71174_a.func_147297_a(new CPacketHeldItemChange(getBlockInHotbar(block)));
      }
   }

   public static void switchToSlotGhost(Item item) {
      if (getHotbarItemSlot(item) != -1 && mc.field_71439_g.field_71071_by.field_70461_c != getHotbarItemSlot(item)) {
         switchToSlotGhost(getHotbarItemSlot(item));
      }
   }

   public static void moveItemToOffhand(int slot) {
      int returnSlot = -1;
      if (slot != -1) {
         mc.field_71442_b.func_187098_a(0, slot < 9 ? slot + 36 : slot, 0, ClickType.PICKUP, mc.field_71439_g);
         mc.field_71442_b.func_187098_a(0, 45, 0, ClickType.PICKUP, mc.field_71439_g);

         for (int i = 0; i < 45; i++) {
            if (mc.field_71439_g.field_71071_by.func_70301_a(i).func_190926_b()) {
               returnSlot = i;
               break;
            }
         }

         if (returnSlot != -1) {
            mc.field_71442_b.func_187098_a(0, returnSlot < 9 ? returnSlot + 36 : returnSlot, 0, ClickType.PICKUP, mc.field_71439_g);
         }
      }
   }

   public static int getHotbarItemSlot(Item item) {
      for (int i = 0; i < 9; i++) {
         if (mc.field_71439_g.field_71071_by.func_70301_a(i).func_77973_b() == item) {
            return i;
         }
      }

      return -1;
   }

   public static int getInventoryItemSlot(Item item, boolean hotbar) {
      for (int i = hotbar ? 9 : 0; i < 45; i++) {
         if (mc.field_71439_g.field_71071_by.func_70301_a(i).func_77973_b() == item) {
            return i;
         }
      }

      return -1;
   }

   public static int getBlockInHotbar(Block block) {
      for (int i = 0; i < 9; i++) {
         Item item = mc.field_71439_g.field_71071_by.func_70301_a(i).func_77973_b();
         if (item instanceof ItemBlock && ((ItemBlock)item).func_179223_d().equals(block)) {
            return i;
         }
      }

      return -1;
   }

   public static int getAnyBlockInHotbar() {
      for (int i = 0; i < 9; i++) {
         Item item = mc.field_71439_g.field_71071_by.func_70301_a(i).func_77973_b();
         if (item instanceof ItemBlock) {
            return i;
         }
      }

      return -1;
   }

   public static int getItemCount(Item item) {
      return mc.field_71439_g
         .field_71071_by
         .field_70462_a
         .stream()
         .filter(itemStack -> itemStack.func_77973_b() == item)
         .mapToInt(ItemStack::func_190916_E)
         .sum();
   }

   public static int getItemCount(EntityPlayer entityPlayer, Item item) {
      return entityPlayer.field_71071_by.field_70462_a.stream().filter(itemStack -> itemStack.func_77973_b() == item).mapToInt(ItemStack::func_190916_E).sum();
   }

   public static boolean Is32k(ItemStack stack) {
      stack.func_77986_q();

      for (int i = 0; i < stack.func_77986_q().func_74745_c(); i++) {
         stack.func_77986_q().func_150305_b(i);
         if (Enchantment.func_185262_c(stack.func_77986_q().func_150305_b(i).func_74771_c("id")) != null
            && Enchantment.func_185262_c(stack.func_77986_q().func_150305_b(i).func_74765_d("id")) != null
            && !Enchantment.func_185262_c(stack.func_77986_q().func_150305_b(i).func_74765_d("id")).func_190936_d()
            && stack.func_77986_q().func_150305_b(i).func_74765_d("lvl") >= 1000) {
            return true;
         }
      }

      return false;
   }
}
