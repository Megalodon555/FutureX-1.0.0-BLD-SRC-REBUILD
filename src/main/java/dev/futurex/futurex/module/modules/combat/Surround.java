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
import dev.futurex.futurex.setting.slider.SubSlider;
import dev.futurex.futurex.util.player.InventoryUtil;
import dev.futurex.futurex.util.player.PlayerUtil;
import dev.futurex.futurex.util.render.RenderUtil;
import dev.futurex.futurex.util.render.builder.RenderBuilder;
import dev.futurex.futurex.util.world.BlockUtil;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.CPacketPlayer.Position;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Surround extends Module {
   public static Mode mode = new Mode("Mode", "Standard", "Full", "Anti-City");
   public static Mode disable = new Mode("Disable", "Off-Ground", "Completion", "Never");
   public static Mode centerPlayer = new Mode("Center", "Teleport", "NCP", "None");
   public static Slider blocksPerTick = new Slider("Blocks Per Tick", 0.0, 1.0, 6.0, 0);
   public static Mode autoSwitch = new Mode("Switch", "SwitchBack", "Normal", "Packet", "None");
   public static Checkbox timeout = new Checkbox("Timeout", true);
   public static SubSlider timeoutTick = new SubSlider(timeout, "Timeout Ticks", 1.0, 15.0, 20.0, 1);
   public static Checkbox raytrace = new Checkbox("Raytrace", true);
   public static Checkbox packet = new Checkbox("Packet", false);
   public static Checkbox swingArm = new Checkbox("Swing Arm", true);
   public static Checkbox antiGlitch = new Checkbox("Anti-Glitch", false);
   public static Checkbox rotate = new Checkbox("Rotate", false);
   public static SubCheckbox strict = new SubCheckbox(rotate, "Strict", true);
   public static Checkbox onlyObsidian = new Checkbox("Only Obsidian", true);
   public static Checkbox antiChainPop = new Checkbox("Anti-ChainPop", true);
   public static Checkbox chorusSave = new Checkbox("Chorus Save", false);
   public static Checkbox renderSurround = new Checkbox("Render", true);
   public static ColorPicker colorPicker = new ColorPicker(renderSurround, "Color Picker", new Color(0, 255, 0, 55));
   int obsidianSlot;
   public static boolean hasPlaced;
   Vec3d center = Vec3d.field_186680_a;
   int blocksPlaced = 0;
   BlockPos renderBlock;
   List<Vec3d> standardSurround = new ArrayList<>(
      Arrays.asList(new Vec3d(0.0, -1.0, 0.0), new Vec3d(1.0, 0.0, 0.0), new Vec3d(-1.0, 0.0, 0.0), new Vec3d(0.0, 0.0, 1.0), new Vec3d(0.0, 0.0, -1.0))
   );
   List<Vec3d> fullSurround = new ArrayList<>(
      Arrays.asList(
         new Vec3d(0.0, -1.0, 0.0),
         new Vec3d(1.0, -1.0, 0.0),
         new Vec3d(0.0, -1.0, 1.0),
         new Vec3d(-1.0, -1.0, 0.0),
         new Vec3d(0.0, -1.0, -1.0),
         new Vec3d(1.0, 0.0, 0.0),
         new Vec3d(0.0, 0.0, 1.0),
         new Vec3d(-1.0, 0.0, 0.0),
         new Vec3d(0.0, 0.0, -1.0)
      )
   );
   List<Vec3d> antiCitySurround = new ArrayList<>(
      Arrays.asList(
         new Vec3d(0.0, -1.0, 0.0),
         new Vec3d(1.0, 0.0, 0.0),
         new Vec3d(-1.0, 0.0, 0.0),
         new Vec3d(0.0, 0.0, 1.0),
         new Vec3d(0.0, 0.0, -1.0),
         new Vec3d(2.0, 0.0, 0.0),
         new Vec3d(-2.0, 0.0, 0.0),
         new Vec3d(0.0, 0.0, 2.0),
         new Vec3d(0.0, 0.0, -2.0),
         new Vec3d(3.0, 0.0, 0.0),
         new Vec3d(-3.0, 0.0, 0.0),
         new Vec3d(0.0, 0.0, 3.0),
         new Vec3d(0.0, 0.0, -3.0)
      )
   );

   public Surround() {
      super("Surround", Module.Category.COMBAT, "Surrounds your feet with obsidian");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(disable);
      this.addSetting(blocksPerTick);
      this.addSetting(timeout);
      this.addSetting(raytrace);
      this.addSetting(packet);
      this.addSetting(swingArm);
      this.addSetting(antiGlitch);
      this.addSetting(rotate);
      this.addSetting(centerPlayer);
      this.addSetting(onlyObsidian);
      this.addSetting(antiChainPop);
      this.addSetting(chorusSave);
      this.addSetting(renderSurround);
   }

   @Override
   public void onEnable() {
      if (!this.nullCheck()) {
         super.onEnable();
         this.obsidianSlot = InventoryUtil.getBlockInHotbar(Blocks.field_150343_Z);
         if (this.obsidianSlot == -1) {
            NotificationManager.addNotification(new Notification("No Obsidian, " + ChatFormatting.RED + "Disabling!", Notification.Type.Info));
            this.disable();
         } else {
            hasPlaced = false;
            this.center = PlayerUtil.getCenter(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u, mc.field_71439_g.field_70161_v);
            switch (centerPlayer.getValue()) {
               case 0:
                  mc.field_71439_g.field_70159_w = 0.0;
                  mc.field_71439_g.field_70179_y = 0.0;
                  mc.field_71439_g
                     .field_71174_a
                     .func_147297_a(new Position(this.center.field_72450_a, this.center.field_72448_b, this.center.field_72449_c, true));
                  mc.field_71439_g.func_70107_b(this.center.field_72450_a, this.center.field_72448_b, this.center.field_72449_c);
                  break;
               case 1:
                  mc.field_71439_g.field_70159_w = (this.center.field_72450_a - mc.field_71439_g.field_70165_t) / 2.0;
                  mc.field_71439_g.field_70179_y = (this.center.field_72449_c - mc.field_71439_g.field_70161_v) / 2.0;
            }
         }
      }
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         switch (disable.getValue()) {
            case 0:
               if (!mc.field_71439_g.field_70122_E) {
                  this.disable();
               }
               break;
            case 1:
               if (hasPlaced) {
                  this.disable();
               }
               break;
            case 2:
               if (timeout.getValue() && mode.getValue() != 2 && mc.field_71439_g.field_70173_aa % timeoutTick.getValue() == 0.0) {
                  this.disable();
               }
         }

         this.surroundPlayer();
         if (this.blocksPlaced == 0) {
            hasPlaced = true;
         }
      }
   }

   public void surroundPlayer() {
      int previousSlot = mc.field_71439_g.field_71071_by.field_70461_c;
      switch (autoSwitch.getValue()) {
         case 0:
         case 1:
            InventoryUtil.switchToSlot(onlyObsidian.getValue() ? InventoryUtil.getBlockInHotbar(Blocks.field_150343_Z) : InventoryUtil.getAnyBlockInHotbar());
            break;
         case 2:
            InventoryUtil.switchToSlotGhost(
               onlyObsidian.getValue() ? InventoryUtil.getBlockInHotbar(Blocks.field_150343_Z) : InventoryUtil.getAnyBlockInHotbar()
            );
      }

      for (Vec3d placePositions : this.getSurround()) {
         if (BlockUtil.getBlockResistance(new BlockPos(placePositions.func_178787_e(mc.field_71439_g.func_174791_d()))).equals(BlockUtil.BlockResistance.Blank)
            )
          {
            if (this.obsidianSlot != -1) {
               BlockUtil.placeBlock(
                  new BlockPos(placePositions.func_178787_e(mc.field_71439_g.func_174791_d())),
                  rotate.getValue(),
                  strict.getValue(),
                  raytrace.getValue(),
                  packet.getValue(),
                  swingArm.getValue(),
                  antiGlitch.getValue()
               );
            }

            this.renderBlock = new BlockPos(placePositions.func_178787_e(mc.field_71439_g.func_174791_d()));
            this.blocksPlaced++;
            if (this.blocksPlaced == blocksPerTick.getValue() && disable.getValue() != 2) {
               return;
            }
         }
      }

      if (autoSwitch.getValue() == 0) {
         InventoryUtil.switchToSlot(previousSlot);
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent eventRender) {
      if (renderSurround.getValue() && this.renderBlock != null) {
         RenderUtil.drawBoxBlockPos(this.renderBlock, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Fill);
      }
   }

   List<Vec3d> getSurround() {
      switch (mode.getValue()) {
         case 0:
            return this.standardSurround;
         case 1:
            return this.fullSurround;
         case 2:
            return this.antiCitySurround;
         default:
            return this.standardSurround;
      }
   }

   @Override
   public String getHUDData() {
      return " " + centerPlayer.getMode(centerPlayer.getValue());
   }
}
