package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.managers.ColorManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.render.RenderUtil;
import dev.futurex.futurex.util.render.builder.RenderBuilder;
import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.tileentity.TileEntityBed;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityDropper;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.tileentity.TileEntityHopper;
import net.minecraft.tileentity.TileEntityShulkerBox;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class StorageESP extends Module {
   public static Mode mode = new Mode("Mode", "Claw", "Outline", "Fill", "Both");
   public static Checkbox chests = new Checkbox("Chests", true);
   public static ColorPicker chestPicker = new ColorPicker(chests, "Chest Picker", new Color(46, 83, 215));
   public static Checkbox enderChests = new Checkbox("Ender Chests", true);
   public static ColorPicker enderPicker = new ColorPicker(enderChests, "Ender Chest Picker", new Color(156, 46, 215));
   public static Checkbox shulkers = new Checkbox("Shulkers", true);
   public static ColorPicker shulkerPicker = new ColorPicker(shulkers, "Shulker Picker", new Color(215, 46, 198));
   public static Checkbox hoppers = new Checkbox("Hoppers", true);
   public static ColorPicker hopperPicker = new ColorPicker(hoppers, "Hopper Picker", new Color(106, 106, 114));
   public static Checkbox droppers = new Checkbox("Droppers", true);
   public static ColorPicker dropperPicker = new ColorPicker(droppers, "Dropper Picker", new Color(106, 106, 114));
   public static Checkbox furnaces = new Checkbox("Furnaces", true);
   public static ColorPicker furnacePicker = new ColorPicker(furnaces, "Furnace Picker", new Color(106, 106, 114));
   public static Checkbox beds = new Checkbox("Beds", true);
   public static ColorPicker bedPicker = new ColorPicker(beds, "Bed Picker", new Color(208, 40, 60));
   public static Slider range = new Slider("Range", 0.0, 30.0, 100.0, 0);
   public static Slider lineWidth = new Slider("Line Width", 0.0, 2.5, 4.0, 1);
   ColorManager colorManager = new ColorManager();

   public StorageESP() {
      super("StorageESP", Module.Category.RENDER, "Highlights containers");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(chests);
      this.addSetting(enderChests);
      this.addSetting(shulkers);
      this.addSetting(hoppers);
      this.addSetting(droppers);
      this.addSetting(furnaces);
      this.addSetting(beds);
      this.addSetting(range);
      this.addSetting(lineWidth);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         this.colorManager.registerAbstractColor(TileEntityChest.class, chestPicker.getColor());
         this.colorManager.registerAbstractColor(TileEntityEnderChest.class, enderPicker.getColor());
         this.colorManager.registerAbstractColor(TileEntityShulkerBox.class, shulkerPicker.getColor());
         this.colorManager.registerAbstractColor(TileEntityHopper.class, hopperPicker.getColor());
         this.colorManager.registerAbstractColor(TileEntityDropper.class, dropperPicker.getColor());
         this.colorManager.registerAbstractColor(TileEntityFurnace.class, furnacePicker.getColor());
         this.colorManager.registerAbstractColor(TileEntityBed.class, bedPicker.getColor());
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent eventRender) {
      if (!this.nullCheck()) {
         this.renderTileEntities();
      }
   }

   public void renderTileEntities() {
      MixinInterface.mc
         .field_71441_e
         .field_147482_g
         .stream()
         .filter(tileEntity -> MixinInterface.mc.field_71439_g.func_174818_b(tileEntity.func_174877_v()) <= Math.pow(range.getValue(), 2.0))
         .forEach(
            tileEntity -> {
               if (this.colorManager.abstractColorRegistry.containsKey(tileEntity)) {
                  switch (mode.getValue()) {
                     case 0:
                        GlStateManager.func_187441_d((float)lineWidth.getValue());
                        RenderUtil.drawBoxBlockPos(
                           tileEntity.func_174877_v(), 0.0, 0.0, 0.0, this.colorManager.abstractColorRegistry.get(tileEntity), RenderBuilder.RenderMode.Claw
                        );
                        break;
                     case 1:
                        GlStateManager.func_187441_d((float)lineWidth.getValue());
                        RenderUtil.drawBoxBlockPos(
                           tileEntity.func_174877_v(), 0.0, 0.0, 0.0, this.colorManager.abstractColorRegistry.get(tileEntity), RenderBuilder.RenderMode.Outline
                        );
                        break;
                     case 2:
                        RenderUtil.drawBoxBlockPos(
                           tileEntity.func_174877_v(), 0.0, 0.0, 0.0, this.colorManager.abstractColorRegistry.get(tileEntity), RenderBuilder.RenderMode.Fill
                        );
                        break;
                     case 3:
                        GlStateManager.func_187441_d((float)lineWidth.getValue());
                        RenderUtil.drawBoxBlockPos(
                           tileEntity.func_174877_v(), 0.0, 0.0, 0.0, this.colorManager.abstractColorRegistry.get(tileEntity), RenderBuilder.RenderMode.Both
                        );
                  }
               }
            }
         );
   }
}
