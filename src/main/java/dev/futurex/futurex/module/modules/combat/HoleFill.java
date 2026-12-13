package dev.futurex.futurex.module.modules.combat;

import com.mojang.realmsclient.gui.ChatFormatting;
import dev.futurex.futurex.managers.notification.Notification;
import dev.futurex.futurex.managers.notification.NotificationManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.player.InventoryUtil;
import dev.futurex.futurex.util.render.RenderUtil;
import dev.futurex.futurex.util.render.builder.RenderBuilder;
import dev.futurex.futurex.util.world.BlockUtil;
import dev.futurex.futurex.util.world.WorldUtil;
import dev.futurex.futurex.util.world.hole.HoleUtil;
import java.awt.Color;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class HoleFill extends Module {
   public static Mode mode = new Mode("Mode", "Smart", "All");
   public static Mode block = new Mode("Block", "Obsidian", "EnderChest", "Web", "Pressure Plate");
   public static Slider range = new Slider("Range", 0.0, 5.0, 10.0, 0);
   public static Slider smartRange = new Slider("Smart Range", 0.0, 2.0, 10.0, 0);
   public static Mode autoSwitch = new Mode("Switch", "SwitchBack", "Normal", "Packet", "None");
   public static Checkbox raytrace = new Checkbox("Raytrace", true);
   public static Checkbox packet = new Checkbox("Packet", false);
   public static Checkbox swingArm = new Checkbox("Swing Arm", true);
   public static Checkbox antiGlitch = new Checkbox("Anti-Glitch", false);
   public static Checkbox rotate = new Checkbox("Rotate", false);
   public static SubCheckbox strict = new SubCheckbox(rotate, "Strict", false);
   public static Checkbox disable = new Checkbox("Disables", true);
   public static SubCheckbox completion = new SubCheckbox(disable, "Completion", true);
   public static Checkbox color = new Checkbox("Color", true);
   public static ColorPicker colorPicker = new ColorPicker(color, "Color Picker", new Color(250, 0, 250, 50));
   int obsidianSlot;
   public static boolean processing = false;
   BlockPos fillBlock;
   EntityPlayer fillTarget;

   public HoleFill() {
      super("HoleFill", Module.Category.COMBAT, "Automatically fills in nearby holes");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(block);
      this.addSetting(range);
      this.addSetting(autoSwitch);
      this.addSetting(raytrace);
      this.addSetting(packet);
      this.addSetting(swingArm);
      this.addSetting(antiGlitch);
      this.addSetting(rotate);
      this.addSetting(disable);
      this.addSetting(color);
   }

   @Override
   public void onEnable() {
      if (!this.nullCheck()) {
         super.onEnable();
         this.obsidianSlot = InventoryUtil.getBlockInHotbar(Blocks.field_150343_Z);
         if (this.obsidianSlot == -1) {
            NotificationManager.addNotification(new Notification("No Obsidian, " + ChatFormatting.RED + "Disabling!", Notification.Type.Info));
            this.disable();
         }
      }
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         this.fillTarget = WorldUtil.getClosestPlayer(15.0);
         List<BlockPos> fillHoles = this.getHoles();
         BlockPos currentFill = null;
         processing = !fillHoles.isEmpty();
         if (fillHoles.isEmpty() && completion.getValue()) {
            this.disable();
         }

         for (BlockPos hole : fillHoles) {
            if (mc.field_71441_e.func_72872_a(Entity.class, new AxisAlignedBB(hole)).isEmpty()) {
               currentFill = hole;
            }
         }

         this.fillBlock = currentFill;
         int previousSlot = mc.field_71439_g.field_71071_by.field_70461_c;
         switch (autoSwitch.getValue()) {
            case 0:
            case 1:
               InventoryUtil.switchToSlot(InventoryUtil.getBlockInHotbar(Blocks.field_150343_Z));
               break;
            case 2:
               InventoryUtil.switchToSlotGhost(InventoryUtil.getBlockInHotbar(Blocks.field_150343_Z));
         }

         if (this.obsidianSlot != -1) {
            BlockUtil.placeBlock(
               this.fillBlock, rotate.getValue(), strict.getValue(), raytrace.getValue(), packet.getValue(), swingArm.getValue(), antiGlitch.getValue()
            );
         }

         if (autoSwitch.getValue() == 0) {
            InventoryUtil.switchToSlot(previousSlot);
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent eventRender) {
      if (this.fillBlock != null) {
         RenderUtil.drawBoxBlockPos(this.fillBlock, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Fill);
      }
   }

   public Block getItem() {
      switch (mode.getValue()) {
         case 0:
            return Blocks.field_150343_Z;
         case 1:
            return Blocks.field_150477_bB;
         case 2:
         default:
            return Blocks.field_150343_Z;
         case 3:
            return Blocks.field_150321_G;
         case 4:
            return Blocks.field_150452_aw;
      }
   }

   public List<BlockPos> getHoles() {
      switch (mode.getValue()) {
         case 0:
            return BlockUtil.getNearbyBlocks(this.fillTarget, smartRange.getValue(), false)
               .stream()
               .filter(HoleUtil::isHole)
               .filter(blockPos -> mc.field_71439_g.func_174818_b(blockPos) < Math.pow(range.getValue(), 2.0))
               .collect(Collectors.toList());
         case 1:
            return BlockUtil.getNearbyBlocks(mc.field_71439_g, range.getValue(), false).stream().filter(HoleUtil::isHole).collect(Collectors.toList());
         default:
            return null;
      }
   }
}
