package dev.futurex.futurex.util.world;

import dev.futurex.futurex.managers.RotationManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.util.client.MathUtil;
import dev.futurex.futurex.util.player.rotation.Rotation;
import dev.futurex.futurex.util.player.rotation.RotationPriority;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.CPacketEntityAction;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraft.network.play.client.CPacketEntityAction.Action;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;

public class BlockUtil implements MixinInterface {
   public static void placeBlock(BlockPos pos, boolean rotate, boolean strict, boolean raytrace, boolean packet, boolean swingArm, boolean antiGlitch) {
      for (EnumFacing enumFacing : EnumFacing.values()) {
         if (getBlockResistance(pos.func_177972_a(enumFacing)) != BlockUtil.BlockResistance.Blank && !EntityUtil.isIntercepted(pos)) {
            Vec3d vec = new Vec3d(
               pos.func_177958_n() + 0.5 + enumFacing.func_82601_c() * 0.5,
               pos.func_177956_o() + 0.5 + enumFacing.func_96559_d() * 0.5,
               pos.func_177952_p() + 0.5 + enumFacing.func_82599_e() * 0.5
            );
            float[] old = new float[]{mc.field_71439_g.field_70177_z, mc.field_71439_g.field_70125_A};
            if (strict) {
               RotationManager.rotationQueue
                  .add(
                     new Rotation(
                        (float)Math.toDegrees(
                              Math.atan2(vec.field_72449_c - mc.field_71439_g.field_70161_v, vec.field_72450_a - mc.field_71439_g.field_70165_t)
                           )
                           - 90.0F,
                        (float)(
                           -Math.toDegrees(
                              Math.atan2(
                                 vec.field_72448_b - (mc.field_71439_g.field_70163_u + mc.field_71439_g.func_70047_e()),
                                 Math.sqrt(
                                    (vec.field_72450_a - mc.field_71439_g.field_70165_t) * (vec.field_72450_a - mc.field_71439_g.field_70165_t)
                                       + (vec.field_72449_c - mc.field_71439_g.field_70161_v) * (vec.field_72449_c - mc.field_71439_g.field_70161_v)
                                 )
                              )
                           )
                        ),
                        Rotation.RotationMode.Packet,
                        RotationPriority.High
                     )
                  );
            }

            if (rotate) {
               mc.field_71439_g
                  .field_71174_a
                  .func_147297_a(
                     new net.minecraft.network.play.client.CPacketPlayer.Rotation(
                        (float)Math.toDegrees(
                              Math.atan2(vec.field_72449_c - mc.field_71439_g.field_70161_v, vec.field_72450_a - mc.field_71439_g.field_70165_t)
                           )
                           - 90.0F,
                        (float)(
                           -Math.toDegrees(
                              Math.atan2(
                                 vec.field_72448_b - (mc.field_71439_g.field_70163_u + mc.field_71439_g.func_70047_e()),
                                 Math.sqrt(
                                    (vec.field_72450_a - mc.field_71439_g.field_70165_t) * (vec.field_72450_a - mc.field_71439_g.field_70165_t)
                                       + (vec.field_72449_c - mc.field_71439_g.field_70161_v) * (vec.field_72449_c - mc.field_71439_g.field_70161_v)
                                 )
                              )
                           )
                        ),
                        mc.field_71439_g.field_70122_E
                     )
                  );
            }

            mc.field_71439_g.field_71174_a.func_147297_a(new CPacketEntityAction(mc.field_71439_g, Action.START_SNEAKING));
            if (packet) {
               mc.field_71439_g
                  .field_71174_a
                  .func_147297_a(new CPacketPlayerTryUseItemOnBlock(pos, raytrace ? enumFacing : EnumFacing.UP, EnumHand.MAIN_HAND, 0.0F, 0.0F, 0.0F));
            } else {
               mc.field_71442_b
                  .func_187099_a(
                     mc.field_71439_g,
                     mc.field_71441_e,
                     pos.func_177972_a(enumFacing),
                     raytrace ? enumFacing.func_176734_d() : EnumFacing.UP,
                     new Vec3d(pos),
                     EnumHand.MAIN_HAND
                  );
            }

            if (swingArm) {
               mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            }

            mc.field_71439_g.field_71174_a.func_147297_a(new CPacketEntityAction(mc.field_71439_g, Action.STOP_SNEAKING));
            if (rotate) {
               mc.field_71439_g
                  .field_71174_a
                  .func_147297_a(new net.minecraft.network.play.client.CPacketPlayer.Rotation(old[0], old[1], mc.field_71439_g.field_70122_E));
            }

            if (antiGlitch) {
               mc.field_71439_g
                  .field_71174_a
                  .func_147297_a(
                     new CPacketPlayerDigging(
                        net.minecraft.network.play.client.CPacketPlayerDigging.Action.START_DESTROY_BLOCK,
                        pos.func_177972_a(enumFacing),
                        enumFacing.func_176734_d()
                     )
                  );
            }

            return;
         }
      }
   }

   public static List<BlockPos> getNearbyBlocks(EntityPlayer player, double blockRange, boolean motion) {
      List<BlockPos> nearbyBlocks = new ArrayList<>();
      int range = (int)MathUtil.roundDouble(blockRange, 0);
      if (motion) {
         player.func_180425_c().func_177971_a(new Vec3i(player.field_70159_w, player.field_70181_x, player.field_70179_y));
      }

      for (int x = -range; x <= range; x++) {
         for (int y = -range; y <= range - range / 2; y++) {
            for (int z = -range; z <= range; z++) {
               nearbyBlocks.add(player.func_180425_c().func_177982_a(x, y, z));
            }
         }
      }

      return nearbyBlocks;
   }

   public static BlockUtil.BlockResistance getBlockResistance(BlockPos block) {
      if (mc.field_71441_e.func_175623_d(block)) {
         return BlockUtil.BlockResistance.Blank;
      } else if (mc.field_71441_e.func_180495_p(block).func_177230_c().func_176195_g(mc.field_71441_e.func_180495_p(block), mc.field_71441_e, block) != -1.0F
         && !mc.field_71441_e.func_180495_p(block).func_177230_c().equals(Blocks.field_150343_Z)
         && !mc.field_71441_e.func_180495_p(block).func_177230_c().equals(Blocks.field_150467_bQ)
         && !mc.field_71441_e.func_180495_p(block).func_177230_c().equals(Blocks.field_150381_bn)
         && !mc.field_71441_e.func_180495_p(block).func_177230_c().equals(Blocks.field_150477_bB)) {
         return BlockUtil.BlockResistance.Breakable;
      } else if (mc.field_71441_e.func_180495_p(block).func_177230_c().equals(Blocks.field_150343_Z)
         || mc.field_71441_e.func_180495_p(block).func_177230_c().equals(Blocks.field_150467_bQ)
         || mc.field_71441_e.func_180495_p(block).func_177230_c().equals(Blocks.field_150381_bn)
         || mc.field_71441_e.func_180495_p(block).func_177230_c().equals(Blocks.field_150477_bB)) {
         return BlockUtil.BlockResistance.Resistant;
      } else {
         return mc.field_71441_e.func_180495_p(block).func_177230_c().equals(Blocks.field_150357_h) ? BlockUtil.BlockResistance.Unbreakable : null;
      }
   }

   public static enum BlockResistance {
      Blank,
      Breakable,
      Resistant,
      Unbreakable;
   }
}
