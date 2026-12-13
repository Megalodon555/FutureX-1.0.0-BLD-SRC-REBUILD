package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.combat.EnemyUtil;
import dev.futurex.futurex.util.render.RenderUtil;
import dev.futurex.futurex.util.render.builder.RenderBuilder;
import dev.futurex.futurex.util.world.BlockUtil;
import dev.futurex.futurex.util.world.WorldUtil;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class CityESP extends Module {
   public static Mode mode = new Mode("Mode", "Fill", "Outline", "Both", "Claw");
   public static Slider range = new Slider("Range", 0.0, 12.0, 20.0, 0);
   public static Checkbox burrow = new Checkbox("Burrow", true);
   public static Checkbox color = new Checkbox("Color", true);
   public static ColorPicker colorPicker = new ColorPicker(color, "Color Picker", new Color(250, 0, 250, 50));
   List<BlockPos> cityBlocks = new ArrayList<>();
   List<BlockPos> burrowList = new ArrayList<>();

   public CityESP() {
      super("CityESP", Module.Category.RENDER, "Highlights blocks where nearby players can be citied");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(burrow);
      this.addSetting(range);
      this.addSetting(color);
   }

   @Override
   public void onUpdate() {
      this.cityBlocks.clear();
      this.burrowList.clear();
      WorldUtil.getNearbyPlayers(20.0)
         .forEach(
            entityPlayer -> EnemyUtil.getCityBlocks(entityPlayer, false)
               .stream()
               .filter(blockPos -> MixinInterface.mc.field_71439_g.func_174818_b(blockPos) <= range.getValue())
               .forEach(blockPos -> this.cityBlocks.add(blockPos))
         );
      if (burrow.getValue()) {
         WorldUtil.getNearbyPlayers(20.0)
            .forEach(
               entityPlayer -> {
                  if (BlockUtil.getBlockResistance(new BlockPos(entityPlayer.field_70165_t, entityPlayer.field_70163_u, entityPlayer.field_70161_v))
                     == BlockUtil.BlockResistance.Resistant) {
                     this.burrowList.add(new BlockPos(entityPlayer.field_70165_t, entityPlayer.field_70163_u, entityPlayer.field_70161_v));
                  }
               }
            );
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent eventRender) {
      if (!this.nullCheck()) {
         for (BlockPos cityPos : this.cityBlocks) {
            switch (mode.getValue()) {
               case 0:
                  RenderUtil.drawBoxBlockPos(cityPos, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Fill);
                  break;
               case 1:
                  RenderUtil.drawBoxBlockPos(cityPos, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Outline);
                  break;
               case 2:
                  RenderUtil.drawBoxBlockPos(cityPos, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Both);
                  break;
               case 3:
                  RenderUtil.drawBoxBlockPos(cityPos, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Claw);
            }
         }

         for (BlockPos burrowPos : this.burrowList) {
            switch (mode.getValue()) {
               case 0:
                  RenderUtil.drawBoxBlockPos(burrowPos, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Fill);
                  break;
               case 1:
                  RenderUtil.drawBoxBlockPos(burrowPos, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Outline);
                  break;
               case 2:
                  RenderUtil.drawBoxBlockPos(burrowPos, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Both);
                  break;
               case 3:
                  RenderUtil.drawBoxBlockPos(burrowPos, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Claw);
            }
         }
      }
   }
}
