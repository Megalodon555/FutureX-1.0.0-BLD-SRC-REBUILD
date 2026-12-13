package dev.futurex.futurex.module.modules.player;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.util.player.InventoryUtil;
import net.minecraft.block.Block;
import net.minecraft.init.Items;

public class FastPlace extends Module {
   public static Checkbox blocks = new Checkbox("Blocks", false);
   public static Checkbox crystal = new Checkbox("Crystals", true);
   public static Checkbox fireworks = new Checkbox("Fireworks", false);
   public static Checkbox spawnEggs = new Checkbox("Spawn Eggs", false);

   public FastPlace() {
      super("FastPlace", Module.Category.PLAYER, "Allows you to place blocks & crystals faster");
   }

   @Override
   public void setup() {
      this.addSetting(blocks);
      this.addSetting(crystal);
      this.addSetting(fireworks);
      this.addSetting(spawnEggs);
   }

   @Override
   public void onUpdate() {
      if (InventoryUtil.getHeldItem(Items.field_185158_cP) && crystal.getValue()
         || InventoryUtil.getHeldItem(Items.field_151152_bP) && fireworks.getValue()
         || InventoryUtil.getHeldItem(Items.field_151063_bx) && spawnEggs.getValue()) {
         mc.field_71467_ac = 0;
      }

      if (Block.func_149634_a(mc.field_71439_g.func_184614_ca().func_77973_b()).func_176223_P().func_185913_b() && blocks.getValue()) {
         mc.field_71467_ac = 0;
      }
   }
}
