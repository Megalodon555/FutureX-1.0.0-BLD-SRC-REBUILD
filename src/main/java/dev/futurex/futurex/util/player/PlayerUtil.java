package dev.futurex.futurex.util.player;

import dev.futurex.futurex.managers.TickManager;
import dev.futurex.futurex.mixin.MixinInterface;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.network.play.client.CPacketUseEntity;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class PlayerUtil implements MixinInterface {
   public static double getHealth() {
      return mc.field_71439_g.func_110143_aJ() + mc.field_71439_g.func_110139_bj();
   }

   public static boolean isEating() {
      return InventoryUtil.getHeldItem(Items.field_151153_ao) && mc.field_71439_g.func_184587_cr();
   }

   public static boolean isMining() {
      return InventoryUtil.getHeldItem(Items.field_151046_w) && mc.field_71442_b.field_78778_j;
   }

   public static void attackEntity(Entity entity, boolean packet, boolean cooldown, boolean sync) {
      if (!cooldown || mc.field_71439_g.func_184825_o(sync ? 20.0F - TickManager.getTPS() : 0.0F) >= 1.0F) {
         if (packet) {
            mc.field_71439_g.field_71174_a.func_147297_a(new CPacketUseEntity(entity));
         } else {
            mc.field_71442_b.func_78764_a(mc.field_71439_g, entity);
         }

         mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
         mc.field_71439_g.func_184821_cY();
      }
   }

   public static boolean isTrapped() {
      BlockPos playerPos = new BlockPos(
         Math.floor(mc.field_71439_g.field_70165_t), Math.floor(mc.field_71439_g.field_70163_u), Math.floor(mc.field_71439_g.field_70161_v)
      );
      BlockPos[] trapPos = new BlockPos[]{
         playerPos.func_177977_b(),
         playerPos.func_177984_a().func_177984_a(),
         playerPos.func_177978_c(),
         playerPos.func_177968_d(),
         playerPos.func_177974_f(),
         playerPos.func_177976_e(),
         playerPos.func_177978_c().func_177984_a(),
         playerPos.func_177968_d().func_177984_a(),
         playerPos.func_177974_f().func_177984_a(),
         playerPos.func_177976_e().func_177984_a()
      };

      for (BlockPos pos : trapPos) {
         IBlockState state = mc.field_71441_e.func_180495_p(pos);
         if (state.func_177230_c() != Blocks.field_150343_Z && mc.field_71441_e.func_180495_p(pos).func_177230_c() != Blocks.field_150357_h) {
            return false;
         }
      }

      return true;
   }

   public static Vec3d getCenter(double posX, double posY, double posZ) {
      return new Vec3d(Math.floor(posX) + 0.5, Math.floor(posY), Math.floor(posZ) + 0.5);
   }

   public static boolean isInLiquid() {
      if (mc.field_71439_g.field_70143_R >= 3.0F) {
         return false;
      } else {
         boolean inLiquid = false;
         AxisAlignedBB bb = mc.field_71439_g.func_184187_bx() != null ? mc.field_71439_g.func_184187_bx().func_174813_aQ() : mc.field_71439_g.func_174813_aQ();
         int y = (int)bb.field_72338_b;

         for (int x = MathHelper.func_76128_c(bb.field_72340_a); x < MathHelper.func_76128_c(bb.field_72336_d) + 1; x++) {
            for (int z = MathHelper.func_76128_c(bb.field_72339_c); z < MathHelper.func_76128_c(bb.field_72334_f) + 1; z++) {
               Block block = mc.field_71441_e.func_180495_p(new BlockPos(x, y, z)).func_177230_c();
               if (!(block instanceof BlockAir)) {
                  if (!(block instanceof BlockLiquid)) {
                     return false;
                  }

                  inLiquid = true;
               }
            }
         }

         return inLiquid;
      }
   }
}
