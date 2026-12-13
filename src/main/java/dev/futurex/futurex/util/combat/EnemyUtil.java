package dev.futurex.futurex.util.combat;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.util.player.InventoryUtil;
import dev.futurex.futurex.util.world.BlockUtil;
import dev.futurex.futurex.util.world.EntityUtil;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;

public class EnemyUtil implements MixinInterface {
   public static float getHealth(EntityPlayer entityPlayer) {
      return entityPlayer.func_110143_aJ() + entityPlayer.func_110139_bj();
   }

   public static float getArmor(EntityPlayer target) {
      float armorDurability = 0.0F;

      for (ItemStack stack : target.func_184193_aE()) {
         if (stack != null && stack.func_77973_b() != Items.field_190931_a) {
            armorDurability += (float)(stack.func_77958_k() - stack.func_77952_i()) / stack.func_77958_k() * 100.0F;
         }
      }

      return armorDurability;
   }

   public static boolean getArmor(EntityPlayer target, boolean melt, double durability) {
      for (ItemStack stack : target.func_184193_aE()) {
         if (stack == null || stack.func_77973_b() == Items.field_190931_a) {
            return true;
         }

         if (melt && durability >= (float)(stack.func_77958_k() - stack.func_77952_i()) / stack.func_77958_k() * 100.0F) {
            return true;
         }
      }

      return false;
   }

   public static boolean getGearPlay(EntityPlayer target, double stacks) {
      return InventoryUtil.getItemCount(target, Items.field_151161_ac) < 1 && InventoryUtil.getItemCount(target, Items.field_151062_by) / 64 < stacks;
   }

   public static List<BlockPos> getCityBlocks(EntityPlayer player, boolean crystal) {
      BlockPos playerPos = new BlockPos(player.field_70165_t, player.field_70163_u, player.field_70161_v);
      List<BlockPos> cityBlocks = new ArrayList<>();
      if (BlockUtil.getBlockResistance(playerPos.func_177978_c()) == BlockUtil.BlockResistance.Resistant) {
         if (crystal) {
            cityBlocks.add(playerPos.func_177978_c());
         } else if (BlockUtil.getBlockResistance(playerPos.func_177978_c().func_177978_c()) == BlockUtil.BlockResistance.Blank) {
            cityBlocks.add(playerPos.func_177978_c());
         }
      }

      if (BlockUtil.getBlockResistance(playerPos.func_177974_f()) == BlockUtil.BlockResistance.Resistant) {
         if (crystal) {
            cityBlocks.add(playerPos.func_177974_f());
         } else if (BlockUtil.getBlockResistance(playerPos.func_177974_f().func_177974_f()) == BlockUtil.BlockResistance.Blank) {
            cityBlocks.add(playerPos.func_177974_f());
         }
      }

      if (BlockUtil.getBlockResistance(playerPos.func_177968_d()) == BlockUtil.BlockResistance.Resistant) {
         if (crystal) {
            cityBlocks.add(playerPos.func_177968_d());
         } else if (BlockUtil.getBlockResistance(playerPos.func_177968_d().func_177968_d()) == BlockUtil.BlockResistance.Blank) {
            cityBlocks.add(playerPos.func_177968_d());
         }
      }

      if (BlockUtil.getBlockResistance(playerPos.func_177976_e()) == BlockUtil.BlockResistance.Resistant) {
         if (crystal) {
            cityBlocks.add(playerPos.func_177976_e());
         } else if (BlockUtil.getBlockResistance(playerPos.func_177976_e().func_177976_e()) == BlockUtil.BlockResistance.Blank) {
            cityBlocks.add(playerPos.func_177976_e());
         }
      }

      return cityBlocks;
   }

   public static boolean attackCheck(Entity entity, boolean players, boolean animals, boolean mobs) {
      if (players && entity instanceof EntityPlayer && ((EntityPlayer)entity).func_110143_aJ() > 0.0F) {
         return true;
      } else {
         return !animals || !EntityUtil.isPassive(entity) && !EntityUtil.isNeutralMob(entity) ? mobs && EntityUtil.isHostileMob(entity) : true;
      }
   }
}
