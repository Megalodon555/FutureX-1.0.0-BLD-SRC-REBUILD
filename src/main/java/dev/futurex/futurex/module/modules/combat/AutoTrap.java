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
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class AutoTrap extends Module {
   public static Mode mode = new Mode("Mode", "Full", "City", "Bed");
   public static Slider delay = new Slider("Delay", 0.0, 3.0, 6.0, 0);
   public static Slider range = new Slider("Range", 0.0, 7.0, 10.0, 0);
   public static Slider blocksPerTick = new Slider("Blocks Per Tick", 0.0, 1.0, 6.0, 0);
   public static Mode autoSwitch = new Mode("Switch", "SwitchBack", "Normal", "Packet", "None");
   public static Checkbox raytrace = new Checkbox("Raytrace", true);
   public static Checkbox packet = new Checkbox("Packet", false);
   public static Checkbox swingArm = new Checkbox("Swing Arm", true);
   public static Checkbox antiGlitch = new Checkbox("Anti-Glitch", false);
   public static Checkbox rotate = new Checkbox("Rotate", false);
   public static SubCheckbox strict = new SubCheckbox(rotate, "Strict", false);
   public static Checkbox disable = new Checkbox("Disables", true);
   public static Checkbox color = new Checkbox("Color", true);
   public static ColorPicker colorPicker = new ColorPicker(color, "Color Picker", new Color(250, 0, 250, 50));
   int obsidianSlot;
   BlockPos placeBlock;
   public static boolean hasPlaced;
   List<Vec3d> fullTrap = new ArrayList<>(
      Arrays.asList(
         new Vec3d(0.0, -1.0, -1.0),
         new Vec3d(1.0, -1.0, 0.0),
         new Vec3d(0.0, -1.0, 1.0),
         new Vec3d(-1.0, -1.0, 0.0),
         new Vec3d(0.0, 0.0, -1.0),
         new Vec3d(1.0, 0.0, 0.0),
         new Vec3d(0.0, 0.0, 1.0),
         new Vec3d(-1.0, 0.0, 0.0),
         new Vec3d(0.0, 1.0, -1.0),
         new Vec3d(1.0, 1.0, 0.0),
         new Vec3d(0.0, 1.0, 1.0),
         new Vec3d(-1.0, 1.0, 0.0),
         new Vec3d(0.0, 2.0, -1.0),
         new Vec3d(0.0, 2.0, 1.0),
         new Vec3d(0.0, 2.0, 0.0)
      )
   );
   List<Vec3d> cityTrap = new ArrayList<>(
      Arrays.asList(
         new Vec3d(0.0, -1.0, -1.0),
         new Vec3d(1.0, -1.0, 0.0),
         new Vec3d(0.0, -1.0, 1.0),
         new Vec3d(-1.0, -1.0, 0.0),
         new Vec3d(0.0, 0.0, -1.0),
         new Vec3d(1.0, 0.0, 0.0),
         new Vec3d(0.0, 0.0, 1.0),
         new Vec3d(-1.0, 0.0, 0.0),
         new Vec3d(0.0, 1.0, -1.0),
         new Vec3d(1.0, 1.0, 0.0),
         new Vec3d(0.0, 1.0, 1.0),
         new Vec3d(-1.0, 1.0, 0.0),
         new Vec3d(0.0, 2.0, -1.0),
         new Vec3d(0.0, 2.0, 1.0),
         new Vec3d(0.0, 2.0, 0.0)
      )
   );
   List<Vec3d> bedTrap = new ArrayList<>(
      Arrays.asList(
         new Vec3d(0.0, 0.0, -1.0),
         new Vec3d(1.0, 0.0, 0.0),
         new Vec3d(0.0, 0.0, 1.0),
         new Vec3d(-1.0, 0.0, 0.0),
         new Vec3d(0.0, 1.0, -1.0),
         new Vec3d(0.0, 2.0, -1.0),
         new Vec3d(0.0, 2.0, 1.0),
         new Vec3d(0.0, 2.0, 0.0)
      )
   );

   public AutoTrap() {
      super("AutoTrap", Module.Category.COMBAT, "Automatically traps nearby players");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(delay);
      this.addSetting(range);
      this.addSetting(autoSwitch);
      this.addSetting(blocksPerTick);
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
            this.toggle();
         } else {
            hasPlaced = false;
         }
      }
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (hasPlaced && disable.getValue()) {
            this.disable();
         }

         int blocksPlaced = 0;
         int previousSlot = mc.field_71439_g.field_71071_by.field_70461_c;
         switch (autoSwitch.getValue()) {
            case 0:
            case 1:
               InventoryUtil.switchToSlot(InventoryUtil.getBlockInHotbar(Blocks.field_150343_Z));
               break;
            case 2:
               InventoryUtil.switchToSlotGhost(InventoryUtil.getBlockInHotbar(Blocks.field_150343_Z));
         }

         for (Vec3d autoTrapBox : this.getTrap()) {
            EntityPlayer target = WorldUtil.getClosestPlayer(range.getValue());
            if (target != null
               && BlockUtil.getBlockResistance(new BlockPos(autoTrapBox.func_178787_e(target.func_174791_d()))).equals(BlockUtil.BlockResistance.Blank)) {
               if (this.obsidianSlot != -1) {
                  BlockUtil.placeBlock(
                     new BlockPos(autoTrapBox.func_178787_e(target.func_174791_d())),
                     rotate.getValue(),
                     strict.getValue(),
                     raytrace.getValue(),
                     packet.getValue(),
                     swingArm.getValue(),
                     antiGlitch.getValue()
                  );
               }

               this.placeBlock = new BlockPos(autoTrapBox.func_178787_e(target.func_174791_d()));
               NotificationManager.addNotification(new Notification("Trapping: " + target.func_70005_c_() + "!", Notification.Type.Info));
               if (++blocksPlaced == blocksPerTick.getValue()) {
                  return;
               }
            }
         }

         if (autoSwitch.getValue() == 0) {
            InventoryUtil.switchToSlot(previousSlot);
         }

         if (blocksPlaced == 0) {
            hasPlaced = true;
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent eventRender) {
      if (this.placeBlock != null) {
         RenderUtil.drawBoxBlockPos(this.placeBlock, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Fill);
      }
   }

   public List<Vec3d> getTrap() {
      switch (mode.getValue()) {
         case 0:
            return this.fullTrap;
         case 1:
            return this.cityTrap;
         case 2:
            return this.bedTrap;
         default:
            return this.fullTrap;
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
