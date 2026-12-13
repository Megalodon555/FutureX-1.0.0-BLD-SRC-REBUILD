package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.setting.slider.SubSlider;
import dev.futurex.futurex.util.render.RenderUtil;
import dev.futurex.futurex.util.render.builder.RenderBuilder;
import dev.futurex.futurex.util.world.BlockUtil;
import dev.futurex.futurex.util.world.hole.HoleUtil;
import java.awt.Color;
import java.util.Objects;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class HoleESP extends Module {
   public static Mode main = new Mode("Main", "Glow", "Fill", "None");
   public static SubSlider mainHeight = new SubSlider(main, "Main Height", -1.0, 1.0, 3.0, 1);
   public static Mode outline = new Mode("Outline", "WireFrame", "Claw", "None");
   public static SubSlider outlineHeight = new SubSlider(outline, "Outline Height", -1.0, 0.0, 3.0, 1);
   public static Mode highlight = new Mode("Highlight", "None", "Hide", "Glow");
   public static Checkbox obsidianColor = new Checkbox("Obsidian Color", true);
   public static ColorPicker obsidianPicker = new ColorPicker(obsidianColor, "Obsidian Picker", new Color(144, 0, 255, 45));
   public static Checkbox bedrockColor = new Checkbox("Bedrock Color", true);
   public static ColorPicker bedrockPicker = new ColorPicker(bedrockColor, "Bedrock Picker", new Color(93, 235, 240, 45));
   public static Checkbox doubles = new Checkbox("Doubles", true);
   public static Checkbox viewFrustrum = new Checkbox("Only in View Frustrum", false);
   public static Slider updates = new Slider("Updates", 0.0, 10.0, 20.0, 0);
   public static Slider lineWidth = new Slider("Width", 0.0, 0.0, 3.0, 2);
   public static Slider range = new Slider("Range", 0.0, 5.0, 20.0, 0);
   int currentTick;
   boolean clearRender = false;

   public HoleESP() {
      super("HoleESP", Module.Category.RENDER, "Highlights safe holes to stand in while crystalling");
   }

   @Override
   public void setup() {
      this.addSetting(main);
      this.addSetting(outline);
      this.addSetting(highlight);
      this.addSetting(obsidianColor);
      this.addSetting(bedrockColor);
      this.addSetting(doubles);
      this.addSetting(viewFrustrum);
      this.addSetting(updates);
      this.addSetting(lineWidth);
      this.addSetting(range);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent renderEvent) {
      if (!this.nullCheck()) {
         this.currentTick++;
         if (!(this.currentTick < updates.getValue())) {
            if (!this.clearRender) {
               RenderUtil.camera
                  .func_78547_a(
                     Objects.requireNonNull(MixinInterface.mc.func_175606_aa()).field_70165_t,
                     MixinInterface.mc.func_175606_aa().field_70163_u,
                     MixinInterface.mc.func_175606_aa().field_70161_v
                  );

               for (BlockPos potentialHole : BlockUtil.getNearbyBlocks(MixinInterface.mc.field_71439_g, range.getValue(), false)) {
                  if (HoleUtil.isBedRockHole(potentialHole)) {
                     this.renderHole(potentialHole, HoleESP.Type.Bedrock, 0.0, 0.0);
                  } else if (HoleUtil.isObsidianHole(potentialHole)) {
                     this.renderHole(potentialHole, HoleESP.Type.Obsidian, 0.0, 0.0);
                  }

                  if (doubles.getValue()) {
                     if (HoleUtil.isDoubleObsidianHoleX(potentialHole.func_177976_e())) {
                        this.renderHole(potentialHole.func_177976_e(), HoleESP.Type.Obsidian, 1.0, 0.0);
                     } else if (HoleUtil.isDoubleObsidianHoleZ(potentialHole.func_177978_c())) {
                        this.renderHole(potentialHole.func_177978_c(), HoleESP.Type.Obsidian, 0.0, 1.0);
                     } else if (HoleUtil.isDoubleBedrockHoleX(potentialHole.func_177976_e())) {
                        this.renderHole(potentialHole.func_177976_e(), HoleESP.Type.Bedrock, 1.0, 0.0);
                     } else if (HoleUtil.isDoubleBedrockHoleZ(potentialHole.func_177978_c())) {
                        this.renderHole(potentialHole.func_177978_c(), HoleESP.Type.Bedrock, 0.0, 1.0);
                     }
                  }
               }
            }
         }
      }
   }

   public void renderHole(BlockPos hole, HoleESP.Type type, double length, double width) {
      this.renderMain(hole, type, length, width);
      this.renderOutline(hole, type, length, width);
   }

   public void renderMain(BlockPos hole, HoleESP.Type type, double length, double width) {
      switch (main.getValue()) {
         case 0:
            RenderUtil.drawBoxBlockPos(
               hole,
               mainHeight.getValue() - 1.0,
               length,
               width,
               type.equals(HoleESP.Type.Obsidian) ? obsidianPicker.getColor() : bedrockPicker.getColor(),
               RenderBuilder.RenderMode.Glow
            );
            break;
         case 1:
            RenderUtil.drawBoxBlockPos(
               hole,
               mainHeight.getValue() - 1.0,
               length,
               width,
               type.equals(HoleESP.Type.Obsidian) ? obsidianPicker.getColor() : bedrockPicker.getColor(),
               RenderBuilder.RenderMode.Fill
            );
      }

      if (MixinInterface.mc.field_71439_g.func_174818_b(hole) < 1.5) {
         switch (highlight.getValue()) {
            case 0:
            case 1:
            default:
               break;
            case 2:
               RenderUtil.drawBoxBlockPos(
                  hole,
                  mainHeight.getValue() - 1.0,
                  length,
                  width,
                  type.equals(HoleESP.Type.Obsidian) ? obsidianPicker.getColor() : bedrockPicker.getColor(),
                  RenderBuilder.RenderMode.Glow
               );
         }
      }
   }

   public void renderOutline(BlockPos hole, HoleESP.Type type, double length, double width) {
      switch (outline.getValue()) {
         case 0:
            RenderUtil.drawBoxBlockPos(
               hole,
               outlineHeight.getValue() - 1.0,
               length,
               width,
               type.equals(HoleESP.Type.Obsidian) ? obsidianPicker.getColor() : bedrockPicker.getColor(),
               RenderBuilder.RenderMode.Outline
            );
            break;
         case 1:
            RenderUtil.drawBoxBlockPos(
               hole,
               outlineHeight.getValue() - 1.0,
               length,
               width,
               type.equals(HoleESP.Type.Obsidian) ? obsidianPicker.getColor() : bedrockPicker.getColor(),
               RenderBuilder.RenderMode.Claw
            );
      }
   }

   @Override
   public String getHUDData() {
      return " " + main.getMode(main.getValue()) + ", " + outline.getMode(outline.getValue());
   }

   public static enum Type {
      Obsidian,
      Bedrock,
      Double;
   }
}
