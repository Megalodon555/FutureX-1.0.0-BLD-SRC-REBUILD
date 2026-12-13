package dev.futurex.futurex.module.modules.combat;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.util.client.MessageUtil;
import dev.futurex.futurex.util.player.InventoryUtil;
import dev.futurex.futurex.util.player.PlayerUtil;
import dev.futurex.futurex.util.world.BlockUtil;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;

public class Web extends Module {
   public static Mode mode = new Mode("Mode", "Self", "Aura");
   public static Checkbox autoSwitch = new Checkbox("AutoSwitch", true);
   public static Checkbox rotate = new Checkbox("Rotate", true);
   public static Checkbox disable = new Checkbox("Disables", true);

   public Web() {
      super("Web", Module.Category.COMBAT, "Places webs to trap enemies");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(autoSwitch);
      this.addSetting(rotate);
      this.addSetting(disable);
   }

   @Override
   public void onEnable() {
      if (!this.nullCheck()) {
         MessageUtil.sendClientMessage("Placing Web!");
      }
   }

   @Override
   public void onUpdate() {
      if (autoSwitch.getValue()) {
         InventoryUtil.switchToSlot(InventoryUtil.getBlockInHotbar(Blocks.field_150321_G));
      }

      if (BlockUtil.getBlockResistance(
            new BlockPos(PlayerUtil.getCenter(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u, mc.field_71439_g.field_70161_v))
         )
         .equals(BlockUtil.BlockResistance.Blank)) {
         mc.field_71439_g
            .field_71174_a
            .func_147297_a(
               new CPacketPlayerTryUseItemOnBlock(
                  new BlockPos(PlayerUtil.getCenter(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u, mc.field_71439_g.field_70161_v)),
                  EnumFacing.UP,
                  EnumHand.MAIN_HAND,
                  0.0F,
                  0.0F,
                  0.0F
               )
            );
      }

      if (disable.getValue()) {
         this.disable();
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
