package dev.futurex.futurex.gui.hud.component;

import dev.futurex.futurex.gui.hud.HUDFrame;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.managers.AnimationManager;
import dev.futurex.futurex.module.modules.client.ClickGUI;
import dev.futurex.futurex.setting.Setting;
import dev.futurex.futurex.util.client.MathUtil;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;
import dev.futurex.futurex.util.render.GUIUtil;
import dev.futurex.futurex.util.render.Render2DUtil;
import dev.futurex.futurex.util.render.builder.Render2DBuilder;
import java.util.ArrayList;
import java.util.List;

public class HUDComponent {
   public HUDElement hudElement;
   public HUDFrame frame;
   public List<HUDSubComponent> subComponents = new ArrayList<>();
   public AnimationManager animationFrameManager;
   public AnimationManager animationComponentManager;

   public HUDComponent(HUDFrame frame, HUDElement hudElement) {
      this.hudElement = hudElement;
      this.frame = frame;
      this.animationFrameManager = new AnimationManager((int)ClickGUI.animationSpeed.getValue(), false);
      this.animationComponentManager = new AnimationManager(200, hudElement.isDrawn());

      for (Setting setting : hudElement.settingList) {
         this.subComponents.add(new HUDSubComponent(frame, setting));
      }
   }

   public void drawComponent(int x, int y, int height, int width) {
      double preOffset = this.frame.offset;
      if (this.animationFrameManager.getAnimationFactor() > 0.05) {
         for (HUDSubComponent subComponent : this.subComponents) {
            this.frame.offset = this.frame.offset + this.animationFrameManager.getAnimationFactor();
            subComponent.drawSubComponent(x, y, height, width);
         }

         this.animationFrameManager.tick();
      }

      int color = -870112477;
      if (GUIUtil.mouseOver(x, (int)(y + height + 1 + preOffset * height), x + width - 1, (int)(y + height * 2 + preOffset * height))) {
         color = -868730824;
         if (GUIUtil.ldown) {
            this.hudElement.toggleElement();
            this.animationComponentManager.toggle();
         }

         if (GUIUtil.rdown) {
            this.hudElement.toggleState();
            this.animationFrameManager.setState(this.hudElement.isOpened());
         }
      }

      Render2DUtil.drawRect(
         x, y + height + preOffset * height, x + width, y + height * 2 + preOffset * height, 0, color, -1, false, Render2DBuilder.Render2DMode.Normal
      );
      Render2DUtil.drawRect(
         x,
         y + height + preOffset * height,
         (double)(x + width * MathUtil.clamp((float)this.animationComponentManager.getAnimationFactor(), 0.0F, 1.0F)),
         y + height * 2 + preOffset * height,
         0,
         ThemeColor.COLOR,
         -1,
         false,
         Render2DBuilder.Render2DMode.Normal
      );
      FontUtil.drawString(this.hudElement.getName(), x + 4, (float)(y + height + 4 + preOffset * height), -1);
      this.animationComponentManager.tick();
      if (this.hudElement.hasSettings() && ClickGUI.indicators.getValue()) {
         FontUtil.drawString("...", x + width - 12, (float)(y + 1 + height + preOffset * height), -1);
      }
   }
}
