package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.render.RenderUtil;
import dev.futurex.futurex.util.render.builder.RenderBuilder;
import dev.futurex.futurex.util.world.BlockUtil;
import dev.futurex.futurex.util.world.hole.HoleUtil;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class VoidESP extends Module {
   public static Mode mode = new Mode("Mode", "Fill", "Outline", "Both", "Claw");
   public static Slider range = new Slider("Range", 0.0, 12.0, 20.0, 0);
   public static Checkbox portals = new Checkbox("Portals", false);
   public static Checkbox color = new Checkbox("Color", true);
   public static ColorPicker colorPicker = new ColorPicker(color, "Color Picker", new Color(177, 50, 236, 121));
   List<BlockPos> voidBlocks = new ArrayList<>();
   List<BlockPos> portalBlocks = new ArrayList<>();

   public VoidESP() {
      super("VoidESP", Module.Category.RENDER, "Highlights void holes");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(range);
      this.addSetting(portals);
      this.addSetting(color);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         this.voidBlocks.clear();
         BlockUtil.getNearbyBlocks(MixinInterface.mc.field_71439_g, range.getValue(), false)
            .stream()
            .filter(HoleUtil::isVoidHole)
            .forEach(blockPos -> this.voidBlocks.add(blockPos));
         BlockUtil.getNearbyBlocks(MixinInterface.mc.field_71439_g, range.getValue(), false)
            .stream()
            .filter(blockPos -> MixinInterface.mc.field_71441_e.func_180495_p(blockPos).func_177230_c().equals(Blocks.field_150427_aO))
            .forEach(blockPos -> this.portalBlocks.add(blockPos));
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent eventRender) {
      if (!this.nullCheck()) {
         for (BlockPos voidPos : this.voidBlocks) {
            switch (mode.getValue()) {
               case 0:
                  RenderUtil.drawBoxBlockPos(voidPos, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Fill);
                  break;
               case 1:
                  RenderUtil.drawBoxBlockPos(voidPos, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Outline);
                  break;
               case 2:
                  RenderUtil.drawBoxBlockPos(voidPos, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Both);
                  break;
               case 3:
                  RenderUtil.drawBoxBlockPos(voidPos, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Claw);
            }
         }

         for (BlockPos portalPos : this.portalBlocks) {
            switch (mode.getValue()) {
               case 0:
                  RenderUtil.drawBoxBlockPos(portalPos, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Fill);
                  break;
               case 1:
                  RenderUtil.drawBoxBlockPos(portalPos, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Outline);
                  break;
               case 2:
                  RenderUtil.drawBoxBlockPos(portalPos, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Both);
                  break;
               case 3:
                  RenderUtil.drawBoxBlockPos(portalPos, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Claw);
            }
         }
      }
   }
}
