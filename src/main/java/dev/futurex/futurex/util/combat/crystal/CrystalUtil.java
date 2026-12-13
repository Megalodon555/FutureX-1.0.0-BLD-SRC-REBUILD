package dev.futurex.futurex.util.combat.crystal;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.modules.combat.AutoCrystal;
import dev.futurex.futurex.util.world.BlockUtil;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraft.network.play.client.CPacketUseEntity;
import net.minecraft.network.play.client.CPacketUseEntity.Action;
import net.minecraft.util.CombatRules;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;

public class CrystalUtil implements MixinInterface {
   public static List<Entity> crystalEntities() {
      return mc.field_71441_e.field_72996_f.stream().filter(entity -> entity instanceof EntityEnderCrystal).collect(Collectors.toList());
   }

   public static void attackCrystal(EntityEnderCrystal crystal, boolean packet) {
      if (packet) {
         mc.field_71439_g.field_71174_a.func_147297_a(new CPacketUseEntity(crystal));
      } else {
         mc.field_71442_b.func_78764_a(mc.field_71439_g, crystal);
      }
   }

   public static void attackCrystal(int entityId) {
      CPacketUseEntity sequentialCrystal = new CPacketUseEntity();
      sequentialCrystal.field_149567_a = entityId;
      sequentialCrystal.field_149566_b = Action.ATTACK;
      mc.field_71439_g.field_71174_a.func_147297_a(sequentialCrystal);
   }

   public static boolean attackCheck(Entity crystal) {
      return !(crystal instanceof EntityEnderCrystal) ? false : AutoCrystal.breakMode.getValue() == 0;
   }

   public static void swingArm(int mode) {
      switch (mode) {
         case 0:
            mc.field_71439_g.func_184609_a(EnumHand.OFF_HAND);
            break;
         case 1:
            mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            break;
         case 2:
            mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            mc.field_71439_g.func_184609_a(EnumHand.OFF_HAND);
            break;
         case 3:
            mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
      }
   }

   public static void placeCrystal(BlockPos placePos, EnumFacing enumFacing, boolean packet) {
      if (packet) {
         mc.field_71439_g
            .field_71174_a
            .func_147297_a(
               new CPacketPlayerTryUseItemOnBlock(
                  placePos,
                  enumFacing,
                  mc.field_71439_g.func_184592_cb().func_77973_b().equals(Items.field_185158_cP) ? EnumHand.OFF_HAND : EnumHand.MAIN_HAND,
                  0.0F,
                  0.0F,
                  0.0F
               )
            );
      } else {
         mc.field_71442_b
            .func_187099_a(
               mc.field_71439_g,
               mc.field_71441_e,
               placePos,
               enumFacing,
               new Vec3d(0.0, 0.0, 0.0),
               mc.field_71439_g.func_184592_cb().func_77973_b().equals(Items.field_185158_cP) ? EnumHand.OFF_HAND : EnumHand.MAIN_HAND
            );
      }
   }

   public static EnumFacing getEnumFacing(boolean rayTrace, BlockPos placePosition) {
      RayTraceResult result = mc.field_71441_e
         .func_72933_a(
            new Vec3d(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + mc.field_71439_g.func_70047_e(), mc.field_71439_g.field_70161_v),
            new Vec3d(placePosition.func_177958_n() + 0.5, placePosition.func_177956_o() - 0.5, placePosition.func_177952_p() + 0.5)
         );
      if (placePosition.func_177956_o() == 255) {
         return EnumFacing.DOWN;
      } else if (!rayTrace) {
         return EnumFacing.UP;
      } else {
         return result != null && result.field_178784_b != null ? result.field_178784_b : EnumFacing.UP;
      }
   }

   public static List<BlockPos> crystalBlocks(EntityPlayer entityPlayer, double placeRange, boolean prediction, boolean antiSurround, int blockCalc) {
      return BlockUtil.getNearbyBlocks(entityPlayer, placeRange - 1.0, prediction)
         .stream()
         .filter(blockPos -> canPlaceCrystal(blockPos, antiSurround, blockCalc == 1))
         .collect(Collectors.toList());
   }

   public static boolean canPlaceCrystal(BlockPos blockPos, boolean antiSurround, boolean thirteen) {
      try {
         if (BlockUtil.getBlockResistance(blockPos) != BlockUtil.BlockResistance.Unbreakable
            && mc.field_71441_e.func_180495_p(blockPos).func_177230_c() != Blocks.field_150343_Z) {
            return false;
         } else if ((thirteen || BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 2, 0)) == BlockUtil.BlockResistance.Blank)
            && BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 1, 0)) == BlockUtil.BlockResistance.Blank) {
            for (Entity entity : mc.field_71441_e.func_72872_a(Entity.class, new AxisAlignedBB(blockPos.func_177982_a(0, 1, 0)))) {
               if (!entity.field_70128_L && (!antiSurround || !(entity instanceof EntityEnderCrystal))) {
                  return false;
               }
            }

            if (!thirteen) {
               for (Entity entityx : mc.field_71441_e.func_72872_a(Entity.class, new AxisAlignedBB(blockPos.func_177982_a(0, 2, 0)))) {
                  if (!entityx.field_70128_L && (!antiSurround || !(entityx instanceof EntityEnderCrystal))) {
                     return false;
                  }
               }
            }

            return true;
         } else {
            return false;
         }
      } catch (Exception var5) {
         return false;
      }
   }

   public static float calculateDamage(double posX, double posY, double posZ, Entity entity) {
      try {
         double factor = (1.0 - entity.func_70011_f(posX, posY, posZ) / 12.0)
            * entity.field_70170_p.func_72842_a(new Vec3d(posX, posY, posZ), entity.func_174813_aQ());
         float calculatedDamage = (int)((factor * factor + factor) / 2.0 * 7.0 * 12.0 + 1.0);
         double damage = 1.0;
         if (entity instanceof EntityLivingBase) {
            damage = getBlastReduction(
               (EntityLivingBase)entity,
               calculatedDamage
                  * (
                     mc.field_71441_e.func_175659_aa().func_151525_a() == 0
                        ? 0.0F
                        : (
                           mc.field_71441_e.func_175659_aa().func_151525_a() == 2
                              ? 1.0F
                              : (mc.field_71441_e.func_175659_aa().func_151525_a() == 1 ? 0.5F : 1.5F)
                        )
                  ),
               new Explosion(mc.field_71441_e, null, posX, posY, posZ, 6.0F, false, true)
            );
         }

         return (float)damage;
      } catch (Exception var12) {
         return 0.0F;
      }
   }

   public static float getBlastReduction(EntityLivingBase entity, float damage, Explosion explosion) {
      if (entity instanceof EntityPlayer) {
         damage = CombatRules.func_189427_a(damage, entity.func_70658_aO(), (float)entity.func_110148_a(SharedMonsterAttributes.field_189429_h).func_111126_e());
         damage *= 1.0F
            - MathHelper.func_76131_a(EnchantmentHelper.func_77508_a(entity.func_184193_aE(), DamageSource.func_94539_a(explosion)), 0.0F, 20.0F) / 25.0F;
         if (entity.func_70644_a(MobEffects.field_76429_m)) {
            damage -= damage / 4.0F;
         }

         return damage;
      } else {
         return CombatRules.func_189427_a(damage, entity.func_70658_aO(), (float)entity.func_110148_a(SharedMonsterAttributes.field_189429_h).func_111126_e());
      }
   }

   public static double getHeuristic(CrystalPosition crystalPosition, int mode) {
      switch (mode) {
         case 0:
            return crystalPosition.getTargetDamage();
         case 1:
            return crystalPosition.getTargetDamage() - crystalPosition.getSelfDamage();
         case 2:
            return crystalPosition.getTargetDamage()
               - (
                  crystalPosition.getSelfDamage()
                     + mc.field_71439_g
                        .func_70011_f(
                           crystalPosition.getCrystalPosition().field_177962_a,
                           crystalPosition.getCrystalPosition().field_177960_b,
                           crystalPosition.getCrystalPosition().field_177961_c
                        )
               );
         default:
            return 0.0;
      }
   }
}
