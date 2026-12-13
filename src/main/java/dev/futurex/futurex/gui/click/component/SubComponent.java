package dev.futurex.futurex.gui.click.component;

import dev.futurex.futurex.gui.click.Frame;
import dev.futurex.futurex.managers.AnimationManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.modules.client.ClickGUI;
import dev.futurex.futurex.setting.Setting;
import dev.futurex.futurex.setting.SubSetting;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.keybind.Keybind;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.client.MathUtil;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;
import dev.futurex.futurex.util.render.GUIUtil;
import dev.futurex.futurex.util.render.Render2DUtil;
import dev.futurex.futurex.util.render.builder.Render2DBuilder;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.input.Keyboard;

public class SubComponent implements MixinInterface {
   public Frame frame;
   public Component component;
   public Setting setting;
   public List<RootComponent> rootComponents = new ArrayList<>();
   public AnimationManager animationManager;
   public AnimationManager animationComponentManager;
   public boolean binding = false;

   public SubComponent(Frame frame, Component component, Setting setting) {
      this.frame = frame;
      this.component = component;
      this.setting = setting;
      this.animationManager = new AnimationManager((int)ClickGUI.animationSpeed.getValue(), false);
      if (setting instanceof Checkbox) {
         if (((Checkbox)setting).hasSubSettings()) {
            for (SubSetting subSetting : ((Checkbox)setting).getSubSettings()) {
               this.rootComponents.add(new RootComponent(frame, this, subSetting));
            }
         }

         this.animationComponentManager = new AnimationManager(200, ((Checkbox)setting).getValue());
      }

      if (setting instanceof Mode && ((Mode)setting).hasSubSettings()) {
         for (SubSetting subSetting : ((Mode)setting).getSubSettings()) {
            this.rootComponents.add(new RootComponent(frame, this, subSetting));
         }
      }

      if (setting instanceof Slider && ((Slider)setting).hasSubSettings()) {
         for (SubSetting subSetting : ((Slider)setting).getSubSettings()) {
            this.rootComponents.add(new RootComponent(frame, this, subSetting));
         }
      }

      if (setting instanceof Keybind && ((Keybind)setting).hasSubSettings()) {
         for (SubSetting subSetting : ((Keybind)setting).getSubSettings()) {
            this.rootComponents.add(new RootComponent(frame, this, subSetting));
         }
      }
   }

   public void drawSubComponent(int x, int y, int height, int width) {
      if (this.setting instanceof Checkbox) {
         double preOffset = this.frame.offset;
         if (this.animationManager.getAnimationFactor() > 0.05) {
            for (RootComponent rootComponent : this.rootComponents) {
               this.frame.offset = this.frame.offset + MathUtil.clamp((float)this.animationManager.getAnimationFactor(), 0.0F, 1.0F);
               rootComponent.drawRootComponent(x, y, height, width);
               if (rootComponent.subsetting instanceof ColorPicker) {
                  this.frame.offset = this.frame.offset + MathUtil.clamp((float)(9.0 * this.animationManager.getAnimationFactor()), 0.0F, 9.0F);
               }
            }
         }

         int color = -870112477;
         if (GUIUtil.mouseOver(x + 4, (int)(y + height + preOffset * height + 2.0), x + width - 1, (int)(y + height + height + preOffset * height))) {
            color = -868730824;
            if (GUIUtil.ldown) {
               ((Checkbox)this.setting).toggleValue();
               this.animationComponentManager.setState(((Checkbox)this.setting).getValue());
               if (ClickGUI.sounds.getValue()) {
                  mc.func_147118_V().func_147682_a(PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, (float)ClickGUI.pitch.getValue()));
               }
            }

            if (GUIUtil.rdown) {
               ((Checkbox)this.setting).toggleState();
               this.animationManager.setState(((Checkbox)this.setting).isOpened());
               if (ClickGUI.sounds.getValue()) {
                  mc.func_147118_V().func_147682_a(PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, (float)ClickGUI.pitch.getValue()));
               }
            }
         }

         Render2DUtil.drawRect(
            x, y + height + preOffset * height, x + width, y + height * 2 + preOffset * height, 0, -1725947872, -1, false, Render2DBuilder.Render2DMode.Normal
         );
         Render2DUtil.drawRect(
            x + 4,
            y + height + preOffset * height,
            x + width,
            y + height + height + preOffset * height,
            0,
            color,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         Render2DUtil.drawRect(
            x + 4,
            y + height + preOffset * height,
            (double)(
               x + (this.animationComponentManager.getAnimationFactor() <= 0.05 ? 4 : 0)
                  + width * MathUtil.clamp((float)this.animationComponentManager.getAnimationFactor(), 0.0F, 1.0F)
            ),
            y + height + height + preOffset * height,
            0,
            ThemeColor.COLOR,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         FontUtil.drawString(((Checkbox)this.setting).getName(), x + 7, (float)(y + height + 4 + preOffset * height), -1);
         if (((Checkbox)this.setting).hasSubSettings() && ClickGUI.indicators.getValue()) {
            FontUtil.drawString("...", x + width - 12, (float)(y + 1 + height + preOffset * height), -1);
         }
      } else if (this.setting instanceof Mode) {
         double preOffsetx = this.frame.offset;
         if (this.animationManager.getAnimationFactor() > 0.05) {
            for (RootComponent rootComponentx : this.rootComponents) {
               this.frame.offset = this.frame.offset + MathUtil.clamp((float)this.animationManager.getAnimationFactor(), 0.0F, 1.0F);
               rootComponentx.drawRootComponent(x, y, height, width);
               if (rootComponentx.subsetting instanceof ColorPicker) {
                  this.frame.offset = this.frame.offset + MathUtil.clamp((float)(9.0 * this.animationManager.getAnimationFactor()), 0.0F, 9.0F);
               }
            }
         }

         int colorx = -870112477;
         if (GUIUtil.mouseOver(x + 4, (int)(y + height + preOffsetx * height + 2.0), x + width - 1, (int)(y + height + height + preOffsetx * height))) {
            colorx = -868730824;
            if (GUIUtil.ldown) {
               ((Mode)this.setting).setMode(((Mode)this.setting).nextMode());
               this.component.module.onValueChange();
            }

            if (GUIUtil.rdown) {
               ((Mode)this.setting).toggleState();
               this.animationManager.setState(((Mode)this.setting).isOpened());
               if (ClickGUI.sounds.getValue()) {
                  mc.func_147118_V().func_147682_a(PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, (float)ClickGUI.pitch.getValue()));
               }
            }
         }

         Render2DUtil.drawRect(
            x,
            y + height + preOffsetx * height,
            x + width,
            y + height * 2 + preOffsetx * height,
            0,
            -1725947872,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         Render2DUtil.drawRect(
            x + 4,
            y + height + preOffsetx * height,
            x + width - 1,
            y + height + height + preOffsetx * height,
            0,
            colorx,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         FontUtil.drawString(
            ((Mode)this.setting).getName() + ": " + ((Mode)this.setting).getMode(((Mode)this.setting).getValue()),
            x + 7,
            (float)(y + height + 4 + preOffsetx * height),
            -1
         );
         if (((Mode)this.setting).hasSubSettings() && ClickGUI.indicators.getValue()) {
            FontUtil.drawString("...", x + width - 12, (float)(y + 1 + height + preOffsetx * height), -1);
         }
      } else if (this.setting instanceof Slider) {
         double preOffsetxx = this.frame.offset;
         if (this.animationManager.getAnimationFactor() > 0.05) {
            for (RootComponent rootComponentxx : this.rootComponents) {
               this.frame.offset = this.frame.offset + MathUtil.clamp((float)this.animationManager.getAnimationFactor(), 0.0F, 1.0F);
               rootComponentxx.drawRootComponent(x, y, height, width);
               if (rootComponentxx.subsetting instanceof ColorPicker) {
                  this.frame.offset = this.frame.offset + MathUtil.clamp((float)(9.0 * this.animationManager.getAnimationFactor()), 0.0F, 9.0F);
               }
            }
         }

         int colorxx = -870112477;
         int rectAdd = (int)MathHelper.func_151237_a(
            (x - 2 + width - (x + 3))
               * (
                  (((Slider)this.setting).getValue() - ((Slider)this.setting).getMinValue())
                     / (((Slider)this.setting).getMaxValue() - ((Slider)this.setting).getMinValue())
               ),
            0.0,
            x + 3 + width - x
         );
         if (GUIUtil.mouseOver(x + 4, (int)(y + height + preOffsetxx * height + 2.0), x + width, (int)(y + height + height + preOffsetxx * height))) {
            colorxx = -868730824;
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

            if (GUIUtil.rdown) {
               this.animationManager.setState(((Slider)this.setting).isOpened());
               if (ClickGUI.sounds.getValue()) {
                  mc.func_147118_V().func_147682_a(PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, (float)ClickGUI.pitch.getValue()));
               }
            }
         }

         if (GUIUtil.mouseOver(
               x + 4, (int)(y + height + preOffsetxx * height + 2.0), (int)(x + ClickGUI.snapSub.getValue()), (int)(y + height + height + preOffsetxx * height)
            )
            && ClickGUI.snapSlider.getValue()
            && GUIUtil.lheld) {
            rectAdd = 0;
            ((Slider)this.setting).setValue(((Slider)this.setting).getMinValue());
         }

         if (GUIUtil.mouseOver(
               (int)(x + 4 + width - ClickGUI.snapSub.getValue()),
               (int)(y + height + preOffsetxx * height + 2.0),
               x + width - 1,
               (int)(y + height + height + preOffsetxx * height)
            )
            && ClickGUI.snapSlider.getValue()
            && GUIUtil.lheld) {
            rectAdd = x + 4 + width - (x + 4);
            ((Slider)this.setting).setValue(((Slider)this.setting).getMaxValue());
         }

         Render2DUtil.drawRect(
            x,
            y + height + preOffsetxx * height,
            x + width,
            y + height * 2 + preOffsetxx * height,
            0,
            -1725947872,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         Render2DUtil.drawRect(
            x + 4,
            y + height + preOffsetxx * height,
            x + width - 1,
            y + height + height + preOffsetxx * height,
            0,
            colorxx,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         Render2DUtil.drawRect(
            x + 4,
            y + height + preOffsetxx * height,
            x + 4 + (rectAdd > width - 1 ? width - 5 : rectAdd),
            y + height + height + preOffsetxx * height,
            0,
            ThemeColor.COLOR,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         FontUtil.drawString(
            ((Slider)this.setting).getName() + " " + ((Slider)this.setting).getValue(), x + 6, (int)(y + height + 4 + preOffsetxx * height), -1
         );
         if (((Slider)this.setting).hasSubSettings() && ClickGUI.indicators.getValue()) {
            FontUtil.drawString("...", x + width - 12, (float)(y + 1 + height + preOffsetxx * height), -1);
         }
      } else if (this.setting instanceof Keybind) {
         double preOffsetxxx = this.frame.offset;
         if (this.animationManager.getAnimationFactor() > 0.05) {
            for (RootComponent rootComponentxxx : this.rootComponents) {
               this.frame.offset = this.frame.offset + MathUtil.clamp((float)this.animationManager.getAnimationFactor(), 0.0F, 1.0F);
               rootComponentxxx.drawRootComponent(x, y, height, width);
               if (rootComponentxxx.subsetting instanceof ColorPicker) {
                  this.frame.offset = this.frame.offset + MathUtil.clamp((float)(9.0 * this.animationManager.getAnimationFactor()), 0.0F, 9.0F);
               }
            }
         }

         int colorxxx = -870112477;
         if (GUIUtil.mouseOver(x + 4, (int)(y + height + preOffsetxxx * height + 2.0), x + width - 1, (int)(y + height + height + preOffsetxxx * height))) {
            colorxxx = -868730824;
            if (GUIUtil.ldown) {
               this.binding = !this.binding;
            }

            if (GUIUtil.rdown) {
               this.animationManager.setState(((Keybind)this.setting).isOpened());
               if (ClickGUI.sounds.getValue()) {
                  mc.func_147118_V().func_147682_a(PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, (float)ClickGUI.pitch.getValue()));
               }
            }
         }

         if (this.binding && ((Keybind)this.setting).getKey() != -1 && ((Keybind)this.setting).getKey() != 1 && ((Keybind)this.setting).getKey() != 211) {
            ((Keybind)this.setting).setKey(((Keybind)this.setting).getKey() == 14 ? 0 : ((Keybind)this.setting).getKey());
            ((Keybind)this.setting).setBinding(false);
         }

         if (this.binding && ((Keybind)this.setting).getKey() == 1) {
            ((Keybind)this.setting).setBinding(false);
         }

         Render2DUtil.drawRect(
            x,
            y + height + preOffsetxxx * height,
            x + width,
            y + height * 2 + preOffsetxxx * height,
            0,
            -1725947872,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         Render2DUtil.drawRect(
            x + 4,
            y + height + preOffsetxxx * height,
            x + width - 1,
            y + height + height + preOffsetxxx * height,
            0,
            colorxxx,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         if (!this.binding) {
            FontUtil.drawString(
               ((Keybind)this.setting).getName()
                  + ": "
                  + (((Keybind)this.setting).getKey() == -2 ? "None" : Keyboard.getKeyName(((Keybind)this.setting).getKey())),
               x + 7,
               (float)(y + height + 4 + preOffsetxxx * height),
               -1
            );
         } else {
            FontUtil.drawString("Listening ...", x + 7, (int)(y + height + 4 + preOffsetxxx * height), -1);
         }

         if (((Keybind)this.setting).hasSubSettings() && ClickGUI.indicators.getValue()) {
            FontUtil.drawString("...", x + width - 12, (float)(y + 1 + height + preOffsetxxx * height), -1);
         }
      }
   }
}
