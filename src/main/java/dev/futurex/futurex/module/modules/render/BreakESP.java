package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.render.RenderUtil;
import dev.futurex.futurex.util.render.builder.RenderBuilder;
import java.awt.Color;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class BreakESP extends Module {
   public static Mode mode = new Mode("Mode", "Fill", "Outline", "Both", "Claw");
   public static Slider range = new Slider("Range", 0.0, 12.0, 20.0, 0);
   public static Checkbox showInfo = new Checkbox("Render Info", true);
   public static Checkbox color = new Checkbox("Color", true);
   public static ColorPicker colorPicker = new ColorPicker(color, "Color Picker", new Color(250, 0, 250, 50));

   public BreakESP() {
      super("BreakESP", Module.Category.RENDER, "Highlights blocks being broken");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(range);
      this.addSetting(showInfo);
      this.addSetting(color);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent eventRender) {
      if (!this.nullCheck()) {
         mc.field_71438_f
            .field_72738_E
            .forEach(
               (integer, destroyBlockProgress) -> {
                  destroyBlockProgress.func_180246_b();
                  if (destroyBlockProgress.func_180246_b()
                        .func_185332_f((int)mc.field_71439_g.field_70165_t, (int)mc.field_71439_g.field_70163_u, (int)mc.field_71439_g.field_70161_v)
                     <= range.getValue()) {
                     switch (mode.getValue()) {
                        case 0:
                           RenderUtil.drawBoxBlockPos(
                              destroyBlockProgress.func_180246_b(), 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Fill
                           );
                           break;
                        case 1:
                           RenderUtil.drawBoxBlockPos(
                              destroyBlockProgress.func_180246_b(), 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Outline
                           );
                           break;
                        case 2:
                           RenderUtil.drawBoxBlockPos(
                              destroyBlockProgress.func_180246_b(), 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Both
                           );
                           break;
                        case 3:
                           RenderUtil.drawBoxBlockPos(
                              destroyBlockProgress.func_180246_b(), 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Claw
                           );
                     }

                     if (showInfo.getValue()) {
                        try {
                           RenderUtil.drawNametagFromBlockPos(
                              destroyBlockProgress.func_180246_b(), 0.6F, mc.field_71441_e.func_73045_a(integer).func_70005_c_()
                           );
                           RenderUtil.drawNametagFromBlockPos(destroyBlockProgress.func_180246_b(), 0.2F, destroyBlockProgress.func_73106_e() * 10 + "%");
                        } catch (Exception var3) {
                        }
                     }
                  }
               }
            );
      }
   }
}
