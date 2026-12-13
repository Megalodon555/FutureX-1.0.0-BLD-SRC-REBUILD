package dev.futurex.futurex.module.modules.combat;

import com.mojang.realmsclient.gui.ChatFormatting;
import dev.futurex.futurex.managers.notification.Notification;
import dev.futurex.futurex.managers.notification.NotificationManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.player.InventoryUtil;
import dev.futurex.futurex.util.render.RenderUtil;
import dev.futurex.futurex.util.render.builder.RenderBuilder;
import dev.futurex.futurex.util.world.Timer;
import java.awt.Color;
import java.util.Comparator;
import java.util.Objects;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class AntiCrystal extends Module {
   public static Slider placeRange = new Slider("Place Range", 0.0, 5.5, 10.0, 1);
   public static Slider placeDelay = new Slider("Place Delay", 0.0, 2.0, 20.0, 1);
   public static Checkbox renderPlacement = new Checkbox("Render Placement", true);
   public static ColorPicker colorPicker = new ColorPicker(renderPlacement, "Color Picker", new Color(250, 0, 250, 50));
   int woodenPressurePlateSlot;
   int heavyWeightedPressurePlateSlot;
   int lightWeightedPressurePlateSlot;
   int stonePressurePlateSlot;
   Timer placeTimer = new Timer();
   BlockPos renderBlock;

   public AntiCrystal() {
      super("AntiCrystal", Module.Category.COMBAT, "Minimises crystal damage with pressure plates");
   }

   @Override
   public void setup() {
      this.addSetting(placeRange);
      this.addSetting(placeDelay);
      this.addSetting(renderPlacement);
   }

   @Override
   public void onEnable() {
      if (!this.nullCheck()) {
         this.handlePressurePlates(true);
      }
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         EntityEnderCrystal entityEnderCrystal = mc.field_71441_e
            .field_72996_f
            .stream()
            .filter(Objects::nonNull)
             .filter(entity -> entity instanceof EntityEnderCrystal)
             .map(EntityEnderCrystal.class::cast)
            .filter(entity -> mc.field_71439_g.func_70032_d(entity) <= placeRange.getValue())
            .filter(entity -> !mc.field_71441_e.func_180495_p(entity.func_180425_c()).func_177230_c().equals(Blocks.field_150452_aw))
            .min(Comparator.comparing(entity -> mc.field_71439_g.func_70032_d(entity)))
            .orElse(null);
         if (entityEnderCrystal != null) {
            this.handlePressurePlates(false);
            if (this.placeTimer.passed((long)(placeDelay.getValue() * 100.0), Timer.Format.System)) {
               if (InventoryUtil.getHeldItem(Item.func_150898_a(Blocks.field_150452_aw))
                  || InventoryUtil.getHeldItem(Item.func_150898_a(Blocks.field_150443_bT))
                  || InventoryUtil.getHeldItem(Item.func_150898_a(Blocks.field_150445_bS))
                  || InventoryUtil.getHeldItem(Item.func_150898_a(Blocks.field_150456_au))) {
                  mc.field_71439_g
                     .field_71174_a
                     .func_147297_a(new CPacketPlayerTryUseItemOnBlock(entityEnderCrystal.func_180425_c(), EnumFacing.UP, EnumHand.MAIN_HAND, 0.0F, 0.0F, 0.0F));
                  this.renderBlock = entityEnderCrystal.func_180425_c();
               }

               this.placeTimer.reset();
            }
         }
      }
   }

   void handlePressurePlates(boolean search) {
      if (search) {
         this.woodenPressurePlateSlot = InventoryUtil.getBlockInHotbar(Blocks.field_150452_aw);
         this.heavyWeightedPressurePlateSlot = InventoryUtil.getBlockInHotbar(Blocks.field_150443_bT);
         this.lightWeightedPressurePlateSlot = InventoryUtil.getBlockInHotbar(Blocks.field_150445_bS);
         this.stonePressurePlateSlot = InventoryUtil.getBlockInHotbar(Blocks.field_150456_au);
         if (this.woodenPressurePlateSlot == -1
            && this.heavyWeightedPressurePlateSlot == -1
            && this.lightWeightedPressurePlateSlot == -1
            && this.stonePressurePlateSlot == -1) {
            NotificationManager.addNotification(new Notification("No Pressure Plate, " + ChatFormatting.RED + "Disabling!", Notification.Type.Info));
            this.disable();
         }
      } else if (this.woodenPressurePlateSlot != -1) {
         InventoryUtil.switchToSlot(Blocks.field_150452_aw);
      } else if (this.heavyWeightedPressurePlateSlot != -1) {
         InventoryUtil.switchToSlot(Blocks.field_150443_bT);
      } else if (this.lightWeightedPressurePlateSlot != -1) {
         InventoryUtil.switchToSlot(Blocks.field_150445_bS);
      } else if (this.stonePressurePlateSlot != -1) {
         InventoryUtil.switchToSlot(Blocks.field_150456_au);
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent eventRender) {
      if (this.renderBlock != null && renderPlacement.getValue()) {
         RenderUtil.drawBoxBlockPos(this.renderBlock, -0.9, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Fill);
      }
   }
}
