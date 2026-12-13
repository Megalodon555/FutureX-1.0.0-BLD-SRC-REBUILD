package dev.futurex.futurex.util.combat;

import dev.futurex.futurex.mixin.MixinInterface;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.CPacketEntityAction;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraft.network.play.client.CPacketEntityAction.Action;
import net.minecraft.network.play.client.CPacketPlayer.Rotation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class BedUtil implements MixinInterface {
   public static void attackBed(BlockPos pos) {
      mc.field_71439_g.field_71174_a.func_147297_a(new CPacketPlayerTryUseItemOnBlock(pos, EnumFacing.UP, EnumHand.OFF_HAND, 0.0F, 0.0F, 0.0F));
   }

   public static BlockPos getBedPosition(EntityPlayer currentTarget) {
      BlockPos placeTarget = null;
      if (currentTarget != null) {
         placeTarget = new BlockPos(currentTarget.func_174791_d().func_72441_c(1.0, 1.0, 0.0));
         boolean nowTop = false;
         if (!canPlaceBed(placeTarget)) {
            placeTarget = new BlockPos(currentTarget.func_174791_d().func_72441_c(-1.0, 1.0, 0.0));
            nowTop = false;
         }

         if (!canPlaceBed(placeTarget)) {
            placeTarget = new BlockPos(currentTarget.func_174791_d().func_72441_c(0.0, 1.0, 1.0));
            nowTop = false;
         }

         if (!canPlaceBed(placeTarget)) {
            placeTarget = new BlockPos(currentTarget.func_174791_d().func_72441_c(0.0, 1.0, -1.0));
            nowTop = false;
         }

         if (!canPlaceBed(placeTarget)) {
            placeTarget = new BlockPos(currentTarget.func_174791_d().func_72441_c(0.0, 2.0, -1.0));
            nowTop = true;
         }

         if (nowTop && !canPlaceBed(placeTarget)) {
            placeTarget = new BlockPos(currentTarget.func_174791_d().func_72441_c(-1.0, 2.0, 0.0));
         }

         if (nowTop && !canPlaceBed(placeTarget)) {
            placeTarget = new BlockPos(currentTarget.func_174791_d().func_72441_c(0.0, 2.0, 1.0));
         }

         if (nowTop && !canPlaceBed(placeTarget)) {
            placeTarget = new BlockPos(currentTarget.func_174791_d().func_72441_c(1.0, 2.0, 0.0));
         }
      }

      return placeTarget;
   }

   public static void placeBed(BlockPos pos, EnumFacing side, float rotVar, boolean rotate) {
      mc.field_71439_g.field_71174_a.func_147297_a(new CPacketEntityAction(mc.field_71439_g, Action.START_SNEAKING));
      if (rotate) {
         mc.field_71439_g.field_71174_a.func_147297_a(new Rotation(rotVar, 0.0F, mc.field_71439_g.field_70122_E));
      }

      BlockPos neighbour = pos.func_177972_a(side);
      EnumFacing opposite = side.func_176734_d();
      Vec3d hitVec = new Vec3d(neighbour).func_72441_c(0.5, 0.5, 0.5).func_178787_e(new Vec3d(opposite.func_176730_m()).func_186678_a(0.5));
      mc.field_71442_b.func_187099_a(mc.field_71439_g, mc.field_71441_e, neighbour, opposite, hitVec, EnumHand.MAIN_HAND);
      mc.field_71439_g.field_71174_a.func_147297_a(new CPacketEntityAction(mc.field_71439_g, Action.STOP_SNEAKING));
   }

   public static boolean canPlaceBed(BlockPos pos) {
      return (
            mc.field_71441_e.func_180495_p(pos).func_177230_c() == Blocks.field_150350_a
               || mc.field_71441_e.func_180495_p(pos).func_177230_c() == Blocks.field_150324_C
         )
         && mc.field_71441_e.func_72872_a(Entity.class, new AxisAlignedBB(pos)).isEmpty();
   }
}
