package dev.futurex.futurex.util.world.hole;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.util.world.BlockUtil;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;

public class HoleUtil implements MixinInterface {
   public static boolean isInHole(EntityPlayer entityPlayer) {
      return isHole(new BlockPos(entityPlayer.field_70165_t, entityPlayer.field_70163_u, entityPlayer.field_70161_v));
   }

   public static boolean isVoidHole(BlockPos blockPos) {
      return mc.field_71439_g.field_71093_bK == -1
         ? (blockPos.func_177956_o() == 0 || blockPos.func_177956_o() == 127) && BlockUtil.getBlockResistance(blockPos) == BlockUtil.BlockResistance.Blank
         : blockPos.func_177956_o() == 0 && BlockUtil.getBlockResistance(blockPos) == BlockUtil.BlockResistance.Blank;
   }

   public static List<Hole> getHoles(double range) {
      List<Hole> holes = new ArrayList<>();

      for (BlockPos pos : BlockUtil.getNearbyBlocks(mc.field_71439_g, range, false)) {
         if (isObsidianHole(pos)) {
            holes.add(new Hole(Hole.Type.Obsidian, Hole.Facing.None, pos));
         }

         if (isBedRockHole(pos)) {
            holes.add(new Hole(Hole.Type.Bedrock, Hole.Facing.None, pos));
         }
      }

      return holes;
   }

   public static boolean isDoubleBedrockHoleX(BlockPos blockPos) {
      if (mc.field_71441_e.func_180495_p(blockPos).func_177230_c().equals(Blocks.field_150350_a)
         && mc.field_71441_e.func_180495_p(blockPos.func_177982_a(1, 0, 0)).func_177230_c().equals(Blocks.field_150350_a)
         && (
            mc.field_71441_e.func_180495_p(blockPos.func_177982_a(0, 1, 0)).func_177230_c().equals(Blocks.field_150350_a)
               || mc.field_71441_e.func_180495_p(blockPos.func_177982_a(1, 1, 0)).func_177230_c().equals(Blocks.field_150350_a)
         )
         && (
            mc.field_71441_e.func_180495_p(blockPos.func_177982_a(0, 2, 0)).func_177230_c().equals(Blocks.field_150350_a)
               || mc.field_71441_e.func_180495_p(blockPos.func_177982_a(1, 2, 0)).func_177230_c().equals(Blocks.field_150350_a)
         )) {
         for (BlockPos blockPos2 : new BlockPos[]{
            blockPos.func_177982_a(2, 0, 0),
            blockPos.func_177982_a(1, 0, 1),
            blockPos.func_177982_a(1, 0, -1),
            blockPos.func_177982_a(-1, 0, 0),
            blockPos.func_177982_a(0, 0, 1),
            blockPos.func_177982_a(0, 0, -1),
            blockPos.func_177982_a(0, -1, 0),
            blockPos.func_177982_a(1, -1, 0)
         }) {
            IBlockState iBlockState = mc.field_71441_e.func_180495_p(blockPos2);
            if (iBlockState.func_177230_c() == Blocks.field_150350_a || iBlockState.func_177230_c() != Blocks.field_150357_h) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean isDoubleBedrockHoleZ(BlockPos blockPos) {
      if (mc.field_71441_e.func_180495_p(blockPos).func_177230_c().equals(Blocks.field_150350_a)
         && mc.field_71441_e.func_180495_p(blockPos.func_177982_a(0, 0, 1)).func_177230_c().equals(Blocks.field_150350_a)
         && (
            mc.field_71441_e.func_180495_p(blockPos.func_177982_a(0, 1, 0)).func_177230_c().equals(Blocks.field_150350_a)
               || mc.field_71441_e.func_180495_p(blockPos.func_177982_a(0, 1, 1)).func_177230_c().equals(Blocks.field_150350_a)
         )
         && (
            mc.field_71441_e.func_180495_p(blockPos.func_177982_a(0, 2, 0)).func_177230_c().equals(Blocks.field_150350_a)
               || mc.field_71441_e.func_180495_p(blockPos.func_177982_a(0, 2, 1)).func_177230_c().equals(Blocks.field_150350_a)
         )) {
         for (BlockPos blockPos2 : new BlockPos[]{
            blockPos.func_177982_a(0, 0, 2),
            blockPos.func_177982_a(1, 0, 1),
            blockPos.func_177982_a(-1, 0, 1),
            blockPos.func_177982_a(0, 0, -1),
            blockPos.func_177982_a(1, 0, 0),
            blockPos.func_177982_a(-1, 0, 0),
            blockPos.func_177982_a(0, -1, 0),
            blockPos.func_177982_a(0, -1, 1)
         }) {
            IBlockState iBlockState = mc.field_71441_e.func_180495_p(blockPos2);
            if (iBlockState.func_177230_c() == Blocks.field_150350_a || iBlockState.func_177230_c() != Blocks.field_150357_h) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean isDoubleObsidianHoleX(BlockPos blockPos) {
      if (mc.field_71441_e.func_180495_p(blockPos).func_177230_c().equals(Blocks.field_150350_a)
         && mc.field_71441_e.func_180495_p(blockPos.func_177982_a(1, 0, 0)).func_177230_c().equals(Blocks.field_150350_a)
         && (
            mc.field_71441_e.func_180495_p(blockPos.func_177982_a(0, 1, 0)).func_177230_c().equals(Blocks.field_150350_a)
               || mc.field_71441_e.func_180495_p(blockPos.func_177982_a(1, 1, 0)).func_177230_c().equals(Blocks.field_150350_a)
         )
         && (
            mc.field_71441_e.func_180495_p(blockPos.func_177982_a(0, 2, 0)).func_177230_c().equals(Blocks.field_150350_a)
               || mc.field_71441_e.func_180495_p(blockPos.func_177982_a(1, 2, 0)).func_177230_c().equals(Blocks.field_150350_a)
         )) {
         for (BlockPos blockPos2 : new BlockPos[]{
            blockPos.func_177982_a(2, 0, 0),
            blockPos.func_177982_a(1, 0, 1),
            blockPos.func_177982_a(1, 0, -1),
            blockPos.func_177982_a(-1, 0, 0),
            blockPos.func_177982_a(0, 0, 1),
            blockPos.func_177982_a(0, 0, -1),
            blockPos.func_177982_a(0, -1, 0),
            blockPos.func_177982_a(1, -1, 0)
         }) {
            IBlockState iBlockState = mc.field_71441_e.func_180495_p(blockPos2);
            if (iBlockState.func_177230_c() == Blocks.field_150350_a || iBlockState.func_177230_c() != Blocks.field_150343_Z) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean isDoubleObsidianHoleZ(BlockPos blockPos) {
      if (mc.field_71441_e.func_180495_p(blockPos).func_177230_c().equals(Blocks.field_150350_a)
         && mc.field_71441_e.func_180495_p(blockPos.func_177982_a(0, 0, 1)).func_177230_c().equals(Blocks.field_150350_a)
         && (
            mc.field_71441_e.func_180495_p(blockPos.func_177982_a(0, 1, 0)).func_177230_c().equals(Blocks.field_150350_a)
               || mc.field_71441_e.func_180495_p(blockPos.func_177982_a(0, 1, 1)).func_177230_c().equals(Blocks.field_150350_a)
         )
         && (
            mc.field_71441_e.func_180495_p(blockPos.func_177982_a(0, 2, 0)).func_177230_c().equals(Blocks.field_150350_a)
               || mc.field_71441_e.func_180495_p(blockPos.func_177982_a(0, 2, 1)).func_177230_c().equals(Blocks.field_150350_a)
         )) {
         for (BlockPos blockPos2 : new BlockPos[]{
            blockPos.func_177982_a(0, 0, 2),
            blockPos.func_177982_a(1, 0, 1),
            blockPos.func_177982_a(-1, 0, 1),
            blockPos.func_177982_a(0, 0, -1),
            blockPos.func_177982_a(1, 0, 0),
            blockPos.func_177982_a(-1, 0, 0),
            blockPos.func_177982_a(0, -1, 0),
            blockPos.func_177982_a(0, -1, 1)
         }) {
            IBlockState iBlockState = mc.field_71441_e.func_180495_p(blockPos2);
            if (iBlockState.func_177230_c() == Blocks.field_150350_a || iBlockState.func_177230_c() != Blocks.field_150343_Z) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean isObsidianHole(BlockPos blockPos) {
      return BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 1, 0)) == BlockUtil.BlockResistance.Blank
         && !isBedRockHole(blockPos)
         && BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 0, 0)) == BlockUtil.BlockResistance.Blank
         && BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 2, 0)) == BlockUtil.BlockResistance.Blank
         && (
            BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 0, -1)) == BlockUtil.BlockResistance.Resistant
               || BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 0, -1)) == BlockUtil.BlockResistance.Unbreakable
         )
         && (
            BlockUtil.getBlockResistance(blockPos.func_177982_a(1, 0, 0)) == BlockUtil.BlockResistance.Resistant
               || BlockUtil.getBlockResistance(blockPos.func_177982_a(1, 0, 0)) == BlockUtil.BlockResistance.Unbreakable
         )
         && (
            BlockUtil.getBlockResistance(blockPos.func_177982_a(-1, 0, 0)) == BlockUtil.BlockResistance.Resistant
               || BlockUtil.getBlockResistance(blockPos.func_177982_a(-1, 0, 0)) == BlockUtil.BlockResistance.Unbreakable
         )
         && (
            BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 0, 1)) == BlockUtil.BlockResistance.Resistant
               || BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 0, 1)) == BlockUtil.BlockResistance.Unbreakable
         )
         && BlockUtil.getBlockResistance(blockPos.func_177963_a(0.5, 0.5, 0.5)) == BlockUtil.BlockResistance.Blank
         && (
            BlockUtil.getBlockResistance(blockPos.func_177982_a(0, -1, 0)) == BlockUtil.BlockResistance.Resistant
               || BlockUtil.getBlockResistance(blockPos.func_177982_a(0, -1, 0)) == BlockUtil.BlockResistance.Unbreakable
         );
   }

   public static boolean isBedRockHole(BlockPos blockPos) {
      return BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 1, 0)) == BlockUtil.BlockResistance.Blank
         && BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 0, 0)) == BlockUtil.BlockResistance.Blank
         && BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 2, 0)) == BlockUtil.BlockResistance.Blank
         && BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 0, -1)) == BlockUtil.BlockResistance.Unbreakable
         && BlockUtil.getBlockResistance(blockPos.func_177982_a(1, 0, 0)) == BlockUtil.BlockResistance.Unbreakable
         && BlockUtil.getBlockResistance(blockPos.func_177982_a(-1, 0, 0)) == BlockUtil.BlockResistance.Unbreakable
         && BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 0, 1)) == BlockUtil.BlockResistance.Unbreakable
         && BlockUtil.getBlockResistance(blockPos.func_177963_a(0.5, 0.5, 0.5)) == BlockUtil.BlockResistance.Blank
         && BlockUtil.getBlockResistance(blockPos.func_177982_a(0, -1, 0)) == BlockUtil.BlockResistance.Unbreakable;
   }

   public static boolean isHole(BlockPos blockPos) {
      return BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 1, 0)) == BlockUtil.BlockResistance.Blank
         && BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 0, 0)) == BlockUtil.BlockResistance.Blank
         && BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 2, 0)) == BlockUtil.BlockResistance.Blank
         && (
            BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 0, -1)) == BlockUtil.BlockResistance.Resistant
               || BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 0, -1)) == BlockUtil.BlockResistance.Unbreakable
         )
         && (
            BlockUtil.getBlockResistance(blockPos.func_177982_a(1, 0, 0)) == BlockUtil.BlockResistance.Resistant
               || BlockUtil.getBlockResistance(blockPos.func_177982_a(1, 0, 0)) == BlockUtil.BlockResistance.Unbreakable
         )
         && (
            BlockUtil.getBlockResistance(blockPos.func_177982_a(-1, 0, 0)) == BlockUtil.BlockResistance.Resistant
               || BlockUtil.getBlockResistance(blockPos.func_177982_a(-1, 0, 0)) == BlockUtil.BlockResistance.Unbreakable
         )
         && (
            BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 0, 1)) == BlockUtil.BlockResistance.Resistant
               || BlockUtil.getBlockResistance(blockPos.func_177982_a(0, 0, 1)) == BlockUtil.BlockResistance.Unbreakable
         )
         && BlockUtil.getBlockResistance(blockPos.func_177963_a(0.5, 0.5, 0.5)) == BlockUtil.BlockResistance.Blank
         && (
            BlockUtil.getBlockResistance(blockPos.func_177982_a(0, -1, 0)) == BlockUtil.BlockResistance.Resistant
               || BlockUtil.getBlockResistance(blockPos.func_177982_a(0, -1, 0)) == BlockUtil.BlockResistance.Unbreakable
         );
   }
}
