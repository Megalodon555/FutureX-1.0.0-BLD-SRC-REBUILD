package dev.futurex.futurex.module.modules.combat;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.client.MessageUtil;
import dev.futurex.futurex.util.combat.EnemyUtil;
import dev.futurex.futurex.util.player.InventoryUtil;
import dev.futurex.futurex.util.render.RenderUtil;
import dev.futurex.futurex.util.render.builder.RenderBuilder;
import dev.futurex.futurex.util.world.WorldUtil;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketPlayerDigging.Action;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class AutoCity extends Module {
   public static Slider range = new Slider("Range", 0.0, 7.0, 10.0, 0);
   public static Slider enemyRange = new Slider("Enemy Range", 0.0, 7.0, 10.0, 0);
   public static Mode autoSwitch = new Mode("Switch", "SwitchBack", "Normal", "Packet", "None");
   public static Checkbox packet = new Checkbox("Packet Mine", false);
   public static Checkbox disable = new Checkbox("Disable", true);
   public static Checkbox color = new Checkbox("Color", true);
   public static ColorPicker colorPicker = new ColorPicker(color, "Color Picker", new Color(250, 0, 250, 50));
   EntityPlayer currentTarget;
   BlockPos breakTarget;
   List<BlockPos> cityBlocks = new ArrayList<>();

   public AutoCity() {
      super("AutoCity", Module.Category.COMBAT, "Automatically breaks blocks at the enemies' feet");
   }

   @Override
   public void setup() {
      this.addSetting(range);
      this.addSetting(enemyRange);
      this.addSetting(autoSwitch);
      this.addSetting(packet);
      this.addSetting(disable);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (this.currentTarget == null) {
            this.disable();
            MessageUtil.sendClientMessage("There is nobody to city!");
         }

         this.cityBlocks.clear();
         this.currentTarget = WorldUtil.getClosestPlayer(enemyRange.getValue());

         for (BlockPos cityBlock : EnemyUtil.getCityBlocks(this.currentTarget, false)) {
            this.cityBlocks.add(cityBlock);
         }

         this.breakTarget = this.cityBlocks
            .stream()
            .filter(blockPos -> mc.field_71439_g.func_174818_b(blockPos) > range.getValue())
            .min(Comparator.comparing(blockPos -> mc.field_71439_g.func_174818_b(blockPos)))
            .orElse(null);
         int previousSlot = mc.field_71439_g.field_71071_by.field_70461_c;
         switch (autoSwitch.getValue()) {
            case 0:
            case 1:
               InventoryUtil.switchToSlot(Items.field_151046_w);
               break;
            case 2:
               InventoryUtil.switchToSlotGhost(Items.field_151046_w);
         }

         mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
         mc.field_71439_g.field_71174_a.func_147297_a(new CPacketPlayerDigging(Action.START_DESTROY_BLOCK, this.breakTarget, EnumFacing.DOWN));
         mc.field_71439_g.field_71174_a.func_147297_a(new CPacketPlayerDigging(Action.STOP_DESTROY_BLOCK, this.breakTarget, EnumFacing.DOWN));
         if (autoSwitch.getValue() == 0) {
            InventoryUtil.switchToSlot(previousSlot);
         }

         if (packet.getValue()) {
            this.disable();
         }

         if (mc.field_71441_e.func_180495_p(this.breakTarget).func_177230_c() == Blocks.field_150350_a && disable.getValue()) {
            this.disable();
            MessageUtil.sendClientMessage("Finished citying!");
         }
      }
   }

   @SubscribeEvent
   public void onWorldRender(RenderWorldLastEvent eventRender) {
      if (this.breakTarget != null) {
         RenderUtil.drawBoxBlockPos(this.breakTarget, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Fill);
      }
   }

   @Override
   public String getHUDData() {
      return this.currentTarget != null ? " " + this.currentTarget.func_70005_c_() : " None";
   }
}
