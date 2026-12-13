package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.util.player.InventoryUtil;
import net.minecraft.block.BlockLiquid;
import net.minecraft.init.Items;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraft.network.play.client.CPacketPlayer.Position;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;

public class NoFall extends Module {
   public static Mode mode = new Mode("Mode", "NCP", "AAC", "Bucket");

   public NoFall() {
      super("NoFall", Module.Category.MOVEMENT, "Prevents fall damage");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (MixinInterface.mc.field_71439_g.field_70143_R > 4.0F) {
            switch (mode.getValue()) {
               case 0:
                  MixinInterface.mc.field_71439_g.field_70143_R = 0.0F;
                  MixinInterface.mc
                     .field_71439_g
                     .field_71174_a
                     .func_147297_a(
                        new Position(
                           MixinInterface.mc.field_71439_g.field_70165_t + 420420.0,
                           MixinInterface.mc.field_71439_g.field_70163_u,
                           MixinInterface.mc.field_71439_g.field_70161_v,
                           false
                        )
                     );
                  MixinInterface.mc
                     .field_71439_g
                     .field_71174_a
                     .func_147297_a(
                        new Position(
                           MixinInterface.mc.field_71439_g.field_70165_t,
                           MixinInterface.mc.field_71439_g.field_70163_u + 1.0,
                           MixinInterface.mc.field_71439_g.field_70161_v,
                           true
                        )
                     );
                  break;
               case 1:
                  MixinInterface.mc
                     .field_71439_g
                     .field_71174_a
                     .func_147297_a(
                        new Position(
                           MixinInterface.mc.field_71439_g.field_70165_t,
                           MixinInterface.mc.field_71439_g.field_70163_u + 1.0,
                           MixinInterface.mc.field_71439_g.field_70161_v,
                           true
                        )
                     );
                  break;
               case 2:
                  InventoryUtil.switchToSlot(Items.field_151131_as);
                  BlockPos bucketPos = null;

                  for (int i = 0; i < MixinInterface.mc.field_71439_g.field_70163_u - 5.0; i++) {
                     BlockPos belowPos = new BlockPos(MixinInterface.mc.field_71439_g.field_70165_t, i, MixinInterface.mc.field_71439_g.field_70161_v);
                     if (!(MixinInterface.mc.field_71441_e.func_180495_p(belowPos).func_177230_c() instanceof BlockLiquid)
                        && !MixinInterface.mc.field_71441_e.func_175623_d(belowPos)) {
                        bucketPos = belowPos;
                     }
                  }

                  MixinInterface.mc.field_71439_g.field_70125_A = 90.0F;
                  MixinInterface.mc
                     .field_71439_g
                     .field_71174_a
                     .func_147297_a(new CPacketPlayerTryUseItemOnBlock(bucketPos, EnumFacing.UP, EnumHand.MAIN_HAND, 0.0F, 0.0F, 0.0F));
            }
         }
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
