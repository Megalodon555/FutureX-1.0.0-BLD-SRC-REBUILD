package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.module.modules.client.Colors;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.client.color.ColorUtil;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.AnimationUtil;
import dev.futurex.futurex.util.render.FontUtil;
import java.awt.Color;
import java.util.Comparator;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.text.TextFormatting;

public class ActiveModules extends HUDElement {
   public static Mode mode = new Mode("Mode", "AlphaStep", "Rainbow", "Rainbow-Static", "Category", "Static");
   public static Checkbox background = new Checkbox("Background", false);
   public static Slider animationSpeed = new Slider("Animation Speed", 0.0, 3.5, 5.0, 1);
   int count;

   public ActiveModules() {
      super("ActiveModules", 200, 2, HUDElement.Category.INFO, AnchorPoint.TopRight);
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(background);
      this.addSetting(animationSpeed);
      this.removeBackground();
   }

   @Override
   public void renderElement() {
      this.count = 0;
      int screenWidth = new ScaledResolution(mc).func_78326_a();
      ModuleManager.getModules()
         .stream()
         .filter(Module::isEnabled)
         .filter(Module::isDrawn)
         .sorted(Comparator.comparing(module -> FontUtil.getStringWidth(module.getName() + " " + module.getHUDData()) * -1.0F))
         .forEach(
            module -> {
               int screenWidthScaled = new ScaledResolution(mc).func_78326_a();
               float modWidth = FontUtil.getStringWidth(module.getName() + TextFormatting.WHITE + module.getHUDData());
               String modText = module.getName() + TextFormatting.WHITE + module.getHUDData();
               if (module.remainingAnimation < modWidth && module.isEnabled()) {
                  module.remainingAnimation = AnimationUtil.moveTowards(
                     module.remainingAnimation, modWidth + 1.0F, (float)(0.01F + animationSpeed.getValue() / 30.0), 0.1F
                  );
               } else if (module.remainingAnimation > 1.5F && !module.isEnabled()) {
                  module.remainingAnimation = AnimationUtil.moveTowards(
                     module.remainingAnimation, -1.5F, (float)(0.01F + animationSpeed.getValue() / 30.0), 0.1F
                  );
               } else if (module.remainingAnimation <= 1.5F && !module.isEnabled()) {
                  module.remainingAnimation = -1.0F;
               }

               if (module.remainingAnimation > modWidth && module.isEnabled()) {
                  module.remainingAnimation = modWidth;
               }

               if (this.x < screenWidthScaled / 2) {
                  if (background.getValue()) {
                     GuiScreen.func_73734_a(
                        (int)(this.x - 1 - modWidth + module.remainingAnimation),
                        this.y + 10 * this.count,
                        (int)(this.x - 2 + module.remainingAnimation),
                        this.y + 10 * this.count + 10,
                        new Color(0, 0, 0, 70).getRGB()
                     );
                  }

                  FontUtil.drawString(modText, this.x - 2 - modWidth + module.remainingAnimation, this.y + 10 * this.count, this.generateColor(module));
               } else {
                  if (background.getValue()) {
                     GuiScreen.func_73734_a(
                        (int)(this.x - module.remainingAnimation - 2.0F),
                        this.y + 10 * this.count,
                        (int)(this.x - module.remainingAnimation + modWidth),
                        this.y + 10 * this.count + 10,
                        new Color(0, 0, 0, 70).getRGB()
                     );
                  }

                  FontUtil.drawString(modText, this.x - module.remainingAnimation, this.y + 10 * this.count, this.generateColor(module));
               }

               this.count++;
            }
         );
      if (this.x < screenWidth / 2) {
         this.width = 75;
      } else {
         this.width = -75;
      }

      this.height = (mc.field_71466_p.field_78288_b + 1) * this.count;
   }

   public int generateColor(Module mod) {
      switch (mode.getValue()) {
         case 0:
            return ColorUtil.alphaStep(
                  new Color(Colors.clientPicker.getColor().getRed(), Colors.clientPicker.getColor().getGreen(), Colors.clientPicker.getColor().getBlue()),
                  50,
                  this.count * 2 + 10
               )
               .getRGB();
         case 1:
            return ColorUtil.staticRainbow().getRGB();
         case 2:
            return ColorUtil.rainbow(this.count);
         case 3:
            return mod.getCategory().getColor().getRGB();
         case 4:
            return ThemeColor.BRIGHT;
         default:
            return -1;
      }
   }
}
