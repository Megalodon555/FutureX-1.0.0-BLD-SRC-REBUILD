package dev.futurex.futurex.command.commands;

import dev.futurex.futurex.command.Command;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.util.client.MessageUtil;
import net.minecraft.item.ItemShulkerBox;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityShulkerBox;

public class Peek extends Command implements MixinInterface {
   public static TileEntityShulkerBox shulkerBox;

   public Peek() {
      super("peek", "", "Allows you to preview shulker contents");
   }

   @Override
   public void onCommand(String[] args) {
      ItemStack shulker = mc.field_71439_g.func_184614_ca();
      if (!(mc.field_71439_g.func_184614_ca().func_77973_b() instanceof ItemShulkerBox)) {
         MessageUtil.addOutput("You are not holding a shulker box!");
      } else {
         TileEntityShulkerBox entityShulkerBox = new TileEntityShulkerBox();
         entityShulkerBox.field_145854_h = ((ItemShulkerBox)shulker.func_77973_b()).func_179223_d();
         entityShulkerBox.func_145834_a(mc.field_71441_e);
         entityShulkerBox.func_145839_a(shulker.func_77978_p().func_74775_l("BlockEntityTag"));
         shulkerBox = entityShulkerBox;
      }
   }
}
