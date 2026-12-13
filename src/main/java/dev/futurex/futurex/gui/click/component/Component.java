package dev.futurex.futurex.gui.click.component;

import dev.futurex.futurex.gui.click.Frame;
import dev.futurex.futurex.gui.main.GUIScreen;
import dev.futurex.futurex.managers.AnimationManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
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
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.common.MinecraftForge;
import org.lwjgl.input.Keyboard;

public class Component implements MixinInterface {
   public Module module;
   public Frame frame;
   public List<SubComponent> subComponents = new ArrayList<>();
   public AnimationManager animationFrameManager;
   public AnimationManager animationComponentManager;
   public boolean binding = false;

   public Component(Frame frame, Module module) {
      this.module = module;
      this.frame = frame;
      this.animationFrameManager = new AnimationManager((int)ClickGUI.animationSpeed.getValue(), false);
      this.animationComponentManager = new AnimationManager(200, module.isEnabled());

      for (Setting setting : module.getSettings()) {
         this.subComponents.add(new SubComponent(frame, this, setting));
      }

      MinecraftForge.EVENT_BUS.register(this);
   }

   public void drawComponent(int x, int y, int height, int width) {
      if (Keyboard.isKeyDown(this.module.getKeybind().func_151463_i())) {
         this.animationComponentManager.setState(this.module.isEnabled());
      }

      double preOffset = this.frame.offset;
      if (this.animationFrameManager.getAnimationFactor() > 0.05) {
         this.frame.offset = this.frame.offset + this.animationFrameManager.getAnimationFactor();

         for (SubComponent subComponent : this.subComponents) {
            subComponent.drawSubComponent(x, y, height, width);
            this.frame.offset = this.frame.offset + this.animationFrameManager.getAnimationFactor();
         }

         int colorBind = -870112477;
         if (GUIUtil.mouseOver(
            x + 4, (int)(y + height + this.frame.offset * height + 2.0), x + width - 1, (int)(y + height + height + this.frame.offset * height)
         )) {
            colorBind = -868730824;
            if (GUIUtil.ldown) {
               this.binding = !this.binding;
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
            x + 4,
            y + height + this.frame.offset * height,
            x + width - 1,
            y + height + height + this.frame.offset * height,
            0,
            colorBind,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         if (!this.binding) {
            FontUtil.drawString(
               "Bind: " + (this.module.getKeybind().getDisplayName().equalsIgnoreCase("NONE") ? "None" : this.module.getKeybind().getDisplayName()),
               x + 7,
               (float)(y + height + 4 + this.frame.offset * height),
               -1
            );
         } else {
            FontUtil.drawString("Listening ...", x + 7, (float)(y + height + 4 + this.frame.offset * height), -1);
         }

         this.animationFrameManager.tick();
      }

      int color = -870112477;
      if (GUIUtil.mouseOver(x, (int)(y + height + 1 + preOffset * height), x + width - 1, (int)(y + height * 2 + preOffset * height))) {
         color = -868730824;
         GUIScreen.description = this.module.getDescription();
         if (GUIUtil.ldown) {
            this.module.toggle();
            this.animationComponentManager.setState(this.module.isEnabled());
            if (ClickGUI.sounds.getValue()) {
               mc.func_147118_V().func_147682_a(PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, (float)ClickGUI.pitch.getValue()));
            }
         }

         if (GUIUtil.rdown) {
            this.module.toggleState();
            this.animationFrameManager.setState(this.module.isOpened());
            if (ClickGUI.sounds.getValue()) {
               mc.func_147118_V().func_147682_a(PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, (float)ClickGUI.pitch.getValue()));
            }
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
      FontUtil.drawString(this.module.getName(), x + 4, (float)(y + height + 4 + preOffset * height), -1);
      this.animationComponentManager.tick();
      if (this.module.hasSettings() && ClickGUI.indicators.getValue()) {
         FontUtil.drawString("...", x + width - 12, (float)(y + 1 + height + preOffset * height), -1);
      }
   }
}
