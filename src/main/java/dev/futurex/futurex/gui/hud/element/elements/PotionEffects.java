package dev.futurex.futurex.gui.hud.element.elements;

import com.mojang.realmsclient.gui.ChatFormatting;
import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.managers.TickManager;
import dev.futurex.futurex.util.render.FontUtil;
import java.text.DecimalFormat;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.resources.I18n;

public class PotionEffects extends HUDElement {
   int count;

   public PotionEffects() {
      super("PotionEffects", 400, 400, HUDElement.Category.MISC, AnchorPoint.BottomRight);
   }

   @Override
   public void renderElement() {
      DecimalFormat minuteFormatter = new DecimalFormat("0");
      DecimalFormat secondsFormatter = new DecimalFormat("00");
      this.count = 0;

      try {
         mc.field_71439_g
            .func_70651_bq()
            .forEach(
               effect -> {
                  int screenWidth = new ScaledResolution(mc).func_78326_a();
                  String name = I18n.func_135052_a(effect.func_188419_a().func_76393_a(), new Object[0]);
                  int amplifier = effect.func_76458_c() + 1;
                  double duration = effect.func_76459_b() / TickManager.TPS[0];
                  double timeSeconds = duration % 60.0;
                  double timeMinutes = duration / 60.0;
                  double timeMinutesRounded = timeMinutes % 60.0;
                  String minutes = minuteFormatter.format(timeMinutesRounded);
                  String seconds = secondsFormatter.format(timeSeconds);
                  String potionString = name + " " + amplifier + ChatFormatting.WHITE + " " + minutes + ":" + seconds;
                  if (this.x < screenWidth / 2) {
                     FontUtil.drawString(potionString, this.x, this.y + this.count * 10, effect.func_188419_a().func_76401_j());
                  } else {
                     FontUtil.drawString(
                        potionString, this.x - (int)FontUtil.getStringWidth(potionString), this.y + this.count * 10, effect.func_188419_a().func_76401_j()
                     );
                  }

                  this.count++;
                  if (this.x < screenWidth / 2) {
                     this.width = FutureX.fontManager.getCustomFont().func_78256_a(potionString);
                  } else {
                     this.width = -FutureX.fontManager.getCustomFont().func_78256_a(potionString);
                  }

                  this.height = (mc.field_71466_p.field_78288_b + 3) * this.count;
               }
            );
      } catch (Exception var4) {
         var4.printStackTrace();
      }
   }
}
