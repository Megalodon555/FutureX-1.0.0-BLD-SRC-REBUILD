package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.gui.main.HUDScreen;
import dev.futurex.futurex.managers.notification.Notification;
import dev.futurex.futurex.managers.notification.NotificationManager;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.render.AnimationUtil;
import dev.futurex.futurex.util.render.FontUtil;
import java.awt.Color;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class Notifications extends HUDElement {
   public static Slider stayTime = new Slider("Stay Time", 0.0, 2.5, 10.0, 1);
   ResourceLocation infoIcon = new ResourceLocation("futurex:info-icon.png");
   ResourceLocation warningIcon = new ResourceLocation("futurex:warning-icon.png");
   int count;

   public Notifications() {
      super("Notifications", 43, 360, HUDElement.Category.MISC, AnchorPoint.None);
      this.toggleElement();
   }

   @Override
   public void setup() {
      this.addSetting(stayTime);
      this.removeBackground();
   }

   @Override
   public void renderElement() {
      this.count = 0;
      if (mc.field_71462_r instanceof HUDScreen) {
         GuiScreen.func_73734_a(
            this.x - 33,
            this.y - 18,
            (int)(this.x + FontUtil.getStringWidth("This is an example notification!")) + 2,
            (int)(this.y + FontUtil.getFontHeight()) - this.count * 37 + 5,
            new Color(0, 0, 0, 120).getRGB()
         );
         GuiScreen.func_73734_a(
            this.x - 33,
            (int)(this.y + FontUtil.getFontHeight()) - this.count * 37 + 3,
            (int)(this.x + FontUtil.getStringWidth("This is an example notification!")) + 2,
            (int)(this.y + FontUtil.getFontHeight()) - this.count * 37 + 5,
            Notification.Type.Info.getColor()
         );
         FontUtil.drawString("Info", this.x, this.y - this.count * 37 - 14, -1);
         FontUtil.drawString("This is an example notification!", this.x, this.y - this.count * 37 - 1, -1);
         GlStateManager.func_179141_d();
         mc.func_110434_K().func_110577_a(this.infoIcon);
         GlStateManager.func_179131_c(0.0F, 0.768F, 1.0F, 0.47F);
         GL11.glPushMatrix();
         GuiScreen.func_152125_a(this.x - 31, (int)(this.y + FontUtil.getFontHeight()) - this.count * 37 - 27, 0.0F, 0.0F, 256, 256, 26, 26, 256.0F, 256.0F);
         GL11.glPopMatrix();
         GlStateManager.func_179118_c();
         GlStateManager.func_179086_m(256);
         this.width = (int)FontUtil.getStringWidth("This is an example notification!");
         this.height = (int)FontUtil.getFontHeight();
      } else {
         NotificationManager.notifications
            .forEach(
               notification -> {
                  if (this.x > this.x - FontUtil.getStringWidth(notification.getMessage())) {
                     AnimationUtil.moveTowards(this.x, this.x - FontUtil.getStringWidth(notification.getMessage()), 0.12666667F, 0.1F);
                  }

                  GuiScreen.func_73734_a(
                     this.x - 33,
                     this.y - 18 - this.count * 37,
                     (int)(this.x + FontUtil.getStringWidth(notification.getMessage())) + 2,
                     (int)(this.y + FontUtil.getFontHeight()) - this.count * 37 + 5,
                     new Color(0, 0, 0, 120).getRGB()
                  );
                  GuiScreen.func_73734_a(
                     this.x - 33,
                     (int)(this.y + FontUtil.getFontHeight()) - this.count * 37 + 3,
                     (int)(
                        this.x
                           + FontUtil.getStringWidth(notification.getMessage())
                              / (stayTime.getValue() * 1000.0)
                              * (int)notification.stayTimer.getMS(System.nanoTime() - notification.stayTimer.time)
                     ),
                     (int)(this.y + FontUtil.getFontHeight()) - this.count * 37 + 5,
                     notification.type.getColor()
                  );
                  FontUtil.drawString(notification.type.name(), this.x, this.y - this.count * 37 - 14, -1);
                  FontUtil.drawString(notification.getMessage(), this.x, this.y - this.count * 37 - 1, -1);
                  switch (notification.type) {
                     case Info:
                        GlStateManager.func_179141_d();
                        mc.func_110434_K().func_110577_a(this.infoIcon);
                        GlStateManager.func_179131_c(0.0F, 0.768F, 1.0F, 0.47F);
                        GL11.glPushMatrix();
                        GuiScreen.func_152125_a(
                           this.x - 31, (int)(this.y + FontUtil.getFontHeight()) - this.count * 37 - 27, 0.0F, 0.0F, 256, 256, 26, 26, 256.0F, 256.0F
                        );
                        GL11.glPopMatrix();
                        GlStateManager.func_179118_c();
                        GlStateManager.func_179086_m(256);
                        break;
                     case Warning:
                        GlStateManager.func_179141_d();
                        mc.func_110434_K().func_110577_a(this.warningIcon);
                        GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.47F);
                        GL11.glPushMatrix();
                        GuiScreen.func_152125_a(
                           this.x - 33, (int)(this.y + FontUtil.getFontHeight()) - this.count * 37 - 28, 0.0F, 0.0F, 256, 256, 28, 28, 256.0F, 256.0F
                        );
                        GL11.glPopMatrix();
                        GlStateManager.func_179118_c();
                        GlStateManager.func_179086_m(256);
                  }

                  NotificationManager.notifications.removeIf(Notification::isComplete);
                  this.count++;
               }
            );
      }
   }
}
