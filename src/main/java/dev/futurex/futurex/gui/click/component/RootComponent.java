package dev.futurex.futurex.gui.click.component;

import dev.futurex.futurex.gui.click.Frame;
import dev.futurex.futurex.managers.AnimationManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.modules.client.ClickGUI;
import dev.futurex.futurex.setting.SubSetting;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.keybind.SubKeybind;
import dev.futurex.futurex.setting.mode.SubMode;
import dev.futurex.futurex.setting.slider.SubSlider;
import dev.futurex.futurex.util.client.MathUtil;
import dev.futurex.futurex.util.client.color.ColorUtil;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;
import dev.futurex.futurex.util.render.GUIUtil;
import dev.futurex.futurex.util.render.Render2DUtil;
import dev.futurex.futurex.util.render.builder.Render2DBuilder;
import java.awt.Color;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.input.Keyboard;

public class RootComponent implements MixinInterface {
   public Frame frame;
   public SubComponent subComponent;
   public SubSetting subsetting;
   public Color finalColor;
   public AnimationManager animationComponentManager;
   public boolean binding = false;

   public RootComponent(Frame frame, SubComponent subComponent, SubSetting subsetting) {
      this.frame = frame;
      this.subsetting = subsetting;
      this.subComponent = subComponent;
      if (subsetting instanceof SubCheckbox) {
         this.animationComponentManager = new AnimationManager(200, ((SubCheckbox)subsetting).getValue());
      }
   }

   public void drawRootComponent(int x, int y, int height, int width) {
      if (this.subsetting instanceof SubCheckbox) {
         int color = -870112477;
         if (GUIUtil.mouseOver(
            x + 8, (int)(y + height + this.frame.offset * height + 2.0), x + width - 1, (int)(y + height + height + this.frame.offset * height)
         )) {
            color = -868730824;
            if (GUIUtil.ldown) {
               ((SubCheckbox)this.subsetting).toggleValue();
               this.animationComponentManager.setState(((SubCheckbox)this.subsetting).getValue());
               if (ClickGUI.sounds.getValue()) {
                  mc.func_147118_V().func_147682_a(PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, (float)ClickGUI.pitch.getValue()));
               }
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
            x + 8,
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
            x + 8,
            y + height + this.frame.offset * height,
            (double)(
               x + (this.animationComponentManager.getAnimationFactor() <= 0.05 ? 8 : 0)
                  + width * MathUtil.clamp((float)this.animationComponentManager.getAnimationFactor(), 0.0F, 1.0F)
            ),
            y + height + height + this.frame.offset * height,
            0,
            ThemeColor.COLOR,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         FontUtil.drawString(((SubCheckbox)this.subsetting).getName(), x + 10, (float)(y + height + 4 + this.frame.offset * height), -1);
      }

      if (this.subsetting instanceof SubMode) {
         int color = -870112477;
         if (GUIUtil.mouseOver(
            x + 8, (int)(y + height + this.frame.offset * height + 2.0), x + width - 1, (int)(y + height + height + this.frame.offset * height)
         )) {
            color = -868730824;
            if (GUIUtil.ldown) {
               ((SubMode)this.subsetting).setMode(((SubMode)this.subsetting).nextMode());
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
            x + 8,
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
            ((SubMode)this.subsetting).getName() + ": " + ((SubMode)this.subsetting).getMode(((SubMode)this.subsetting).getValue()),
            x + 12,
            (float)(y + height + 4 + this.frame.offset * height),
            -1
         );
      }

      if (this.subsetting instanceof SubSlider) {
         int color = -870112477;
         int rectAdd = (int)MathHelper.func_151237_a(
            (x - 2 + width - (x + 7))
               * (
                  (((SubSlider)this.subsetting).getValue() - ((SubSlider)this.subsetting).getMinValue())
                     / (((SubSlider)this.subsetting).getMaxValue() - ((SubSlider)this.subsetting).getMinValue())
               ),
            0.0,
            x + 7 + width - x
         );
         if (GUIUtil.mouseOver(x + 8, (int)(y + height + this.frame.offset * height + 2.0), x + width, (int)(y + height + height + this.frame.offset * height))
            )
          {
            color = -868730824;
            if (GUIUtil.lheld) {
               int percentError = (GUIUtil.mX - (x + 8)) * 100 / (x + width - (x + 8));
               ((SubSlider)this.subsetting)
                  .setValue(
                     MathUtil.roundDouble(
                        percentError * ((((SubSlider)this.subsetting).getMaxValue() - ((SubSlider)this.subsetting).getMinValue()) / 100.0)
                           + ((SubSlider)this.subsetting).getMinValue(),
                        ((SubSlider)this.subsetting).getRoundingScale()
                     )
                  );
            }
         }

         if (GUIUtil.mouseOver(
               x + 8,
               (int)(y + height + this.frame.offset * height + 2.0),
               (int)(x + ClickGUI.snapSub.getValue()),
               (int)(y + height + height + this.frame.offset * height)
            )
            && ClickGUI.snapSlider.getValue()
            && GUIUtil.lheld) {
            rectAdd = 0;
            ((SubSlider)this.subsetting).setValue(((SubSlider)this.subsetting).getMinValue());
         }

         if (GUIUtil.mouseOver(
               (int)(x + 8 + width - ClickGUI.snapSub.getValue()),
               (int)(y + height + this.frame.offset * height + 2.0),
               x + width - 1,
               (int)(y + height + height + this.frame.offset * height)
            )
            && ClickGUI.snapSlider.getValue()
            && GUIUtil.lheld) {
            rectAdd = x + 8 + width - (x + 8);
            ((SubSlider)this.subsetting).setValue(((SubSlider)this.subsetting).getMaxValue());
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
            x + 8,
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
            x + 8,
            y + height + this.frame.offset * height,
            x + 8 + (rectAdd > width ? width - 8 : rectAdd),
            y + height + height + this.frame.offset * height,
            0,
            ThemeColor.COLOR,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         FontUtil.drawString(
            ((SubSlider)this.subsetting).getName() + " " + ((SubSlider)this.subsetting).getValue(),
            x + 10,
            (float)(y + height + 4 + this.frame.offset * height),
            -1
         );
      }

      if (this.subsetting instanceof SubKeybind) {
         int colorx = -870112477;
         if (GUIUtil.mouseOver(
            x + 4, (int)(y + height + this.frame.offset * height + 2.0), x + width - 1, (int)(y + height + height + this.frame.offset * height)
         )) {
            colorx = -868730824;
            if (GUIUtil.ldown) {
               this.binding = !this.binding;
            }
         }

         if (this.binding
            && ((SubKeybind)this.subsetting).getKey() != -1
            && ((SubKeybind)this.subsetting).getKey() != 1
            && ((SubKeybind)this.subsetting).getKey() != 211) {
            ((SubKeybind)this.subsetting).setKey(((SubKeybind)this.subsetting).getKey() == 14 ? 0 : ((SubKeybind)this.subsetting).getKey());
            ((SubKeybind)this.subsetting).setBinding(false);
         }

         if (this.binding && ((SubKeybind)this.subsetting).getKey() == 1) {
            ((SubKeybind)this.subsetting).setBinding(false);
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
         if (!this.binding) {
            FontUtil.drawString(
               ((SubKeybind)this.subsetting).getName()
                  + ": "
                  + (((SubKeybind)this.subsetting).getKey() == -2 ? "None" : Keyboard.getKeyName(((SubKeybind)this.subsetting).getKey())),
               x + 7,
               (float)(y + height + 4 + this.frame.offset * height),
               -1
            );
         } else {
            FontUtil.drawString("Listening...", x + 7, (float)(y + height + 4 + this.frame.offset * height), -1);
         }
      }

      if (this.subsetting instanceof ColorPicker) {
         this.drawPicker(
            (ColorPicker)this.subsetting,
            x + 3,
            (int)(y + height + this.frame.offset * height + 2.0),
            x + 3,
            (int)(y + height + this.frame.offset * height + 105.0),
            x + 3,
            (int)(y + height + this.frame.offset * height + 124.0)
         );
         ((ColorPicker)this.subsetting).setColor(this.finalColor);
      }
   }

   public void drawPicker(ColorPicker subColor, int pickerX, int pickerY, int hueSliderX, int hueSliderY, int alphaSliderX, int alphaSliderY) {
      float[] color = new float[]{0.0F, 0.0F, 0.0F, 0.0F};

      try {
         color = new float[]{
            Color.RGBtoHSB(subColor.getColor().getRed(), subColor.getColor().getGreen(), subColor.getColor().getBlue(), null)[0],
            Color.RGBtoHSB(subColor.getColor().getRed(), subColor.getColor().getGreen(), subColor.getColor().getBlue(), null)[1],
            Color.RGBtoHSB(subColor.getColor().getRed(), subColor.getColor().getGreen(), subColor.getColor().getBlue(), null)[2],
            subColor.getAlpha() / 255.0F
         };
      } catch (Exception var23) {
      }

      boolean pickingColor = false;
      boolean pickingHue = false;
      boolean pickingAlpha = false;
      int pickerWidth = 100;
      int pickerHeight = 100;
      int hueSliderWidth = pickerWidth + 3;
      int hueSliderHeight = 10;
      int alphaSliderHeight = 10;
      if (GUIUtil.lheld && GUIUtil.mouseOver(pickerX, pickerY, pickerX + pickerWidth, pickerY + pickerHeight)) {
         pickingColor = true;
      }

      if (GUIUtil.lheld && GUIUtil.mouseOver(hueSliderX, hueSliderY, hueSliderX + hueSliderWidth, hueSliderY + hueSliderHeight)) {
         pickingHue = true;
      }

      if (GUIUtil.lheld && GUIUtil.mouseOver(alphaSliderX, alphaSliderY, alphaSliderX + pickerWidth, alphaSliderY + alphaSliderHeight)) {
         pickingAlpha = true;
      }

      if (pickingHue) {
         float restrictedX = Math.min(Math.max(hueSliderX, GUIUtil.mX), hueSliderX + hueSliderWidth);
         color[0] = (restrictedX - hueSliderX) / hueSliderWidth;
      }

      if (pickingAlpha) {
         float restrictedX = Math.min(Math.max(alphaSliderX, GUIUtil.mX), alphaSliderX + pickerWidth);
         color[3] = 1.0F - (restrictedX - alphaSliderX) / pickerWidth;
      }

      if (pickingColor) {
         float restrictedX = Math.min(Math.max(pickerX, GUIUtil.mX), pickerX + pickerWidth);
         float restrictedY = Math.min(Math.max(pickerY, GUIUtil.mY), pickerY + pickerHeight);
         color[1] = (restrictedX - pickerX) / pickerWidth;
         color[2] = 1.0F - (restrictedY - pickerY) / pickerHeight;
      }

      Render2DUtil.drawRect(
         pickerX - 2,
         (double)(pickerY - 2),
         pickerX + pickerWidth + 2,
         (double)(pickerY + pickerHeight + 50),
         0,
         -870112477,
         -1,
         false,
         Render2DBuilder.Render2DMode.Normal
      );
      int selectedColor = Color.HSBtoRGB(color[0], 1.0F, 1.0F);
      float selectedRed = (selectedColor >> 16 & 0xFF) / 255.0F;
      float selectedGreen = (selectedColor >> 8 & 0xFF) / 255.0F;
      float selectedBlue = (selectedColor & 0xFF) / 255.0F;
      Render2DUtil.drawPickerBase(pickerX, pickerY, pickerWidth, pickerHeight, selectedRed, selectedGreen, selectedBlue, color[3]);
      this.drawHueSlider(hueSliderX, hueSliderY, hueSliderWidth, hueSliderHeight, color[0]);
      int cursorX = (int)(pickerX + color[1] * pickerWidth);
      int cursorY = (int)(pickerY + pickerHeight - color[2] * pickerHeight);
      Render2DUtil.drawRect(cursorX - 2, (double)(cursorY - 2), cursorX + 2, (double)(cursorY + 2), 0, -1, -1, false, Render2DBuilder.Render2DMode.Normal);
      this.drawAlphaSlider(alphaSliderX, alphaSliderY, pickerWidth, alphaSliderHeight, selectedRed, selectedGreen, selectedBlue, color[3]);
      this.finalColor = ColorUtil.alphaIntegrate(new Color(Color.HSBtoRGB(color[0], color[1], color[2])), color[3]);
   }

   public void drawHueSlider(int x, int y, int width, int height, float hue) {
      int step = 0;
      if (height > width) {
         Render2DUtil.drawRect(x, (double)y, x + width, (double)(y + 4), 0, -65536, -1, false, Render2DBuilder.Render2DMode.Normal);
         y += 4;

         for (int colorIndex = 0; colorIndex < 6; colorIndex++) {
            int previousStep = Color.HSBtoRGB(step / 6.0F, 1.0F, 1.0F);
            int nextStep = Color.HSBtoRGB((step + 1) / 6.0F, 1.0F, 1.0F);
            Render2DUtil.drawGradientRect(x, y + step * (height / 6), x + width, y + (step + 1) * (height / 6), previousStep, nextStep);
            step++;
         }

         int sliderMinY = (int)(y + height * hue) - 4;
         Render2DUtil.drawRect(x, (double)(sliderMinY - 1), x + width, (double)(sliderMinY + 1), 0, -1, -1, false, Render2DBuilder.Render2DMode.Normal);
      } else {
         for (int colorIndex = 0; colorIndex < 6; colorIndex++) {
            int previousStep = Color.HSBtoRGB(step / 6.0F, 1.0F, 1.0F);
            int nextStep = Color.HSBtoRGB((step + 1) / 6.0F, 1.0F, 1.0F);
            Render2DUtil.gradient(x + step * (width / 6), y, x + (step + 1) * (width / 6), y + height, previousStep, nextStep, true);
            step++;
         }

         int sliderMinX = (int)(x + width * hue);
         Render2DUtil.drawRect(sliderMinX - 1, (double)y, sliderMinX + 1, (double)(y + height), 0, -1, -1, false, Render2DBuilder.Render2DMode.Normal);
      }
   }

   public void drawAlphaSlider(int x, int y, int width, int height, float red, float green, float blue, float alpha) {
      boolean left = true;
      int checkerBoardSquareSize = height / 2;

      for (int squareIndex = -checkerBoardSquareSize; squareIndex < width; squareIndex += checkerBoardSquareSize) {
         if (!left) {
            Render2DUtil.drawRect(
               x + squareIndex,
               (double)y,
               x + squareIndex + checkerBoardSquareSize,
               (double)(y + height),
               0,
               -1,
               -1,
               false,
               Render2DBuilder.Render2DMode.Normal
            );
            Render2DUtil.drawRect(
               x + squareIndex,
               (double)(y + checkerBoardSquareSize),
               x + squareIndex + checkerBoardSquareSize,
               (double)(y + height),
               0,
               -7303024,
               -1,
               false,
               Render2DBuilder.Render2DMode.Normal
            );
            if (squareIndex < width - checkerBoardSquareSize) {
               int minX = x + squareIndex + checkerBoardSquareSize;
               int maxX = Math.min(x + width, x + squareIndex + checkerBoardSquareSize * 2);
               Render2DUtil.drawRect(minX, (double)y, maxX, (double)(y + height), 0, -7303024, -1, false, Render2DBuilder.Render2DMode.Normal);
               Render2DUtil.drawRect(
                  minX, (double)(y + checkerBoardSquareSize), maxX, (double)(y + height), 0, -1, -1, false, Render2DBuilder.Render2DMode.Normal
               );
            }
         }

         left = !left;
      }

      Render2DUtil.drawLeftGradientRect(x, y, x + width, y + height, new Color(red, green, blue, 1.0F).getRGB(), 0);
      int sliderMinX = (int)(x + width - width * alpha);
      Render2DUtil.drawRect(sliderMinX - 1, (double)y, sliderMinX + 1, (double)(y + height), 0, -1, -1, false, Render2DBuilder.Render2DMode.Normal);
   }
}
