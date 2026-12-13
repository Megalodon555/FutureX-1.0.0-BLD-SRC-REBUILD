package dev.futurex.futurex.gui.hud.component;

import dev.futurex.futurex.gui.hud.HUDFrame;
import dev.futurex.futurex.managers.AnimationManager;
import dev.futurex.futurex.module.modules.client.ClickGUI;
import dev.futurex.futurex.setting.Setting;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.keybind.Keybind;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.client.MathUtil;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;
import dev.futurex.futurex.util.render.GUIUtil;
import dev.futurex.futurex.util.render.Render2DUtil;
import dev.futurex.futurex.util.render.builder.Render2DBuilder;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.input.Keyboard;

public class HUDSubComponent {
   public Setting setting;
   public HUDFrame frame;
   public AnimationManager animationComponentManager;

   public HUDSubComponent(HUDFrame frame, Setting setting) {
      this.frame = frame;
      this.setting = setting;
      if (setting instanceof Checkbox) {
         this.animationComponentManager = new AnimationManager(200, ((Checkbox)setting).getValue());
      }
   }

   public void drawSubComponent(int x, int y, int height, int width) {
      if (this.setting instanceof Checkbox) {
         int color = -870112477;
         if (GUIUtil.mouseOver(
            x + 4, (int)(y + height + this.frame.offset * height + 2.0), x + width - 1, (int)(y + height + height + this.frame.offset * height)
         )) {
            color = -868730824;
            if (GUIUtil.ldown) {
               ((Checkbox)this.setting).toggleValue();
               this.animationComponentManager.setState(((Checkbox)this.setting).getValue());
            }

            if (GUIUtil.rdown) {
               ((Checkbox)this.setting).toggleState();
            }
         }

         Render2DUtil.drawRect(
            x,
            y + height + this.frame.offset * height,
            x + width,
            y + height * 2 + this.frame.offset * height,
            0,
            -1725947872,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         Render2DUtil.drawRect(
            x + 4,
            y + height + this.frame.offset * height,
            x + width,
            y + height + height + this.frame.offset * height,
            0,
            color,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         Render2DUtil.drawRect(
            x + 4,
            y + height + this.frame.offset * height,
            (double)(
               x + (this.animationComponentManager.getAnimationFactor() <= 0.05 ? 4 : 0)
                  + width * MathUtil.clamp((float)this.animationComponentManager.getAnimationFactor(), 0.0F, 1.0F)
            ),
            y + height + height + this.frame.offset * height,
            0,
            ThemeColor.COLOR,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         FontUtil.drawString(((Checkbox)this.setting).getName(), x + 7, (float)(y + height + 4 + this.frame.offset * height), -1);
      } else if (this.setting instanceof Mode) {
         int color = -870112477;
         if (GUIUtil.mouseOver(
            x + 4, (int)(y + height + this.frame.offset * height + 2.0), x + width - 1, (int)(y + height + height + this.frame.offset * height)
         )) {
            color = -868730824;
            if (GUIUtil.ldown) {
               ((Mode)this.setting).setMode(((Mode)this.setting).nextMode());
            }

            if (GUIUtil.rdown) {
               ((Mode)this.setting).toggleState();
            }
         }

         Render2DUtil.drawRect(
            x,
            y + height + this.frame.offset * height,
            x + width,
            y + height * 2 + this.frame.offset * height,
            0,
            -1725947872,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         Render2DUtil.drawRect(
            x + 4,
            y + height + this.frame.offset * height,
            x + width - 1,
            y + height + height + this.frame.offset * height,
            0,
            color,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         FontUtil.drawString(
            ((Mode)this.setting).getName() + ": " + ((Mode)this.setting).getMode(((Mode)this.setting).getValue()),
            x + 7,
            (float)(y + height + 4 + this.frame.offset * height),
            -1
         );
      } else if (this.setting instanceof Slider) {
         int color = -870112477;
         int rectAdd = (int)MathHelper.func_151237_a(
            (x - 2 + width - (x + 3))
               * (
                  (((Slider)this.setting).getValue() - ((Slider)this.setting).getMinValue())
                     / (((Slider)this.setting).getMaxValue() - ((Slider)this.setting).getMinValue())
               ),
            0.0,
            x + 3 + width - x
         );
         if (GUIUtil.mouseOver(x + 4, (int)(y + height + this.frame.offset * height + 2.0), x + width, (int)(y + height + height + this.frame.offset * height))
            )
          {
            color = -868730824;
            if (GUIUtil.lheld) {
               int percentError = (GUIUtil.mX - (x + 4)) * 100 / (x + width - (x + 4));
               ((Slider)this.setting)
                  .setValue(
                     MathUtil.roundDouble(
                        percentError * ((((Slider)this.setting).getMaxValue() - ((Slider)this.setting).getMinValue()) / 100.0)
                           + ((Slider)this.setting).getMinValue(),
                        ((Slider)this.setting).getRoundingScale()
                     )
                  );
            }
         }

         if (GUIUtil.mouseOver(
               x + 4,
               (int)(y + height + this.frame.offset * height + 2.0),
               (int)(x + ClickGUI.snapSub.getValue()),
               (int)(y + height + height + this.frame.offset * height)
            )
            && ClickGUI.snapSlider.getValue()
            && GUIUtil.lheld) {
            rectAdd = 0;
            ((Slider)this.setting).setValue(((Slider)this.setting).getMinValue());
         }

         if (GUIUtil.mouseOver(
               (int)(x + 4 + width - ClickGUI.snapSub.getValue()),
               (int)(y + height + this.frame.offset * height + 2.0),
               x + width - 1,
               (int)(y + height + height + this.frame.offset * height)
            )
            && ClickGUI.snapSlider.getValue()
            && GUIUtil.lheld) {
            rectAdd = x + 4 + width - (x + 4);
            ((Slider)this.setting).setValue(((Slider)this.setting).getMaxValue());
         }

         Render2DUtil.drawRect(
            x,
            y + height + this.frame.offset * height,
            x + width,
            y + height * 2 + this.frame.offset * height,
            0,
            -1725947872,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         Render2DUtil.drawRect(
            x + 4,
            y + height + this.frame.offset * height,
            x + width - 1,
            y + height + height + this.frame.offset * height,
            0,
            color,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         Render2DUtil.drawRect(
            x + 4,
            y + height + this.frame.offset * height,
            x + 4 + (rectAdd > width - 1 ? width - 5 : rectAdd),
            y + height + height + this.frame.offset * height,
            0,
            ThemeColor.COLOR,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         FontUtil.drawString(
            ((Slider)this.setting).getName() + " " + ((Slider)this.setting).getValue(), x + 6, (int)(y + height + 4 + this.frame.offset * height), -1
         );
      } else if (this.setting instanceof Keybind) {
         int colorx = -870112477;
         if (GUIUtil.mouseOver(
            x + 4, (int)(y + height + this.frame.offset * height + 2.0), x + width - 1, (int)(y + height + height + this.frame.offset * height)
         )) {
            colorx = -868730824;
            if (GUIUtil.ldown) {
               ((Keybind)this.setting).setBinding(true);
            }
         }

         if (((Keybind)this.setting).isBinding()
            && ((Keybind)this.setting).getKey() != -1
            && ((Keybind)this.setting).getKey() != 1
            && ((Keybind)this.setting).getKey() != 211) {
            ((Keybind)this.setting).setKey(((Keybind)this.setting).getKey() == 14 ? 0 : ((Keybind)this.setting).getKey());
            ((Keybind)this.setting).setBinding(false);
         }

         if (((Keybind)this.setting).isBinding() && ((Keybind)this.setting).getKey() == 1) {
            ((Keybind)this.setting).setBinding(false);
         }

         Render2DUtil.drawRect(
            x,
            y + height + this.frame.offset * height,
            x + width,
            y + height * 2 + this.frame.offset * height,
            0,
            -1725947872,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         Render2DUtil.drawRect(
            x + 4,
            y + height + this.frame.offset * height,
            x + width - 1,
            y + height + height + this.frame.offset * height,
            0,
            colorx,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         if (!((Keybind)this.setting).isBinding()) {
            FontUtil.drawString(
               ((Keybind)this.setting).getName()
                  + ": "
                  + (((Keybind)this.setting).getKey() == -2 ? "None" : Keyboard.getKeyName(((Keybind)this.setting).getKey())),
               x + 7,
               (float)(y + height + 4 + this.frame.offset * height),
               -1
            );
         } else {
            FontUtil.drawString("Listening ...", x + 7, (int)(y + height + 4 + this.frame.offset * height), -1);
         }
      }
   }
}
