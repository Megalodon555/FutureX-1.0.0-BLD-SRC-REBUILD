package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.module.modules.client.HUD;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.util.client.MathUtil;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;
import net.minecraft.util.text.TextFormatting;

public class Coordinates extends HUDElement {
   public static Mode mode = new Mode("Mode", "Normal", "In-Line");
   public static Checkbox overWorld = new Checkbox("OverWorld", true);
   public static Checkbox nether = new Checkbox("Nether", true);
   String overWorldCoords;
   String netherCoords;

   public Coordinates() {
      super("Coordinates", 2, 350, HUDElement.Category.INFO, AnchorPoint.BottomLeft);
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(overWorld);
      this.addSetting(nether);
   }

   @Override
   public void renderElement() {
      this.overWorldCoords = mc.field_71439_g.field_71093_bK != -1
         ? "XYZ "
            + TextFormatting.WHITE
            + MathUtil.roundAvoid(mc.field_71439_g.field_70165_t, 1)
            + " "
            + MathUtil.roundAvoid(mc.field_71439_g.field_70163_u, 1)
            + " "
            + MathUtil.roundAvoid(mc.field_71439_g.field_70161_v, 1)
         : TextFormatting.GRAY
            + "XYZ "
            + TextFormatting.WHITE
            + MathUtil.roundAvoid(mc.field_71439_g.field_70165_t * 8.0, 1)
            + " "
            + MathUtil.roundAvoid(mc.field_71439_g.field_70163_u * 8.0, 1)
            + " "
            + MathUtil.roundAvoid(mc.field_71439_g.field_70161_v * 8.0, 1);
      this.netherCoords = mc.field_71439_g.field_71093_bK == -1
         ? TextFormatting.RED
            + "XYZ "
            + TextFormatting.WHITE
            + MathUtil.roundAvoid(mc.field_71439_g.field_70165_t, 1)
            + " "
            + MathUtil.roundAvoid(mc.field_71439_g.field_70163_u, 1)
            + " "
            + MathUtil.roundAvoid(mc.field_71439_g.field_70161_v, 1)
         : TextFormatting.RED
            + "XYZ "
            + TextFormatting.WHITE
            + MathUtil.roundAvoid(mc.field_71439_g.field_70165_t / 8.0, 1)
            + " "
            + MathUtil.roundAvoid(mc.field_71439_g.field_70163_u / 8.0, 1)
            + " "
            + MathUtil.roundAvoid(mc.field_71439_g.field_70161_v / 8.0, 1);
      if (mode.getValue() == 0) {
         if (overWorld.getValue()) {
            FontUtil.drawString(this.netherCoords, this.x, this.y, -1);
         }

         if (nether.getValue()) {
            FontUtil.drawString(this.overWorldCoords, this.x, this.y + 10, HUD.colorSync.getValue() ? ThemeColor.BRIGHT : ThemeColor.GRAY);
         }
      } else {
         FontUtil.drawString(
            (overWorld.getValue() ? this.overWorldCoords : "") + " " + (nether.getValue() ? this.netherCoords : ""),
            this.x,
            this.y,
            HUD.colorSync.getValue() ? ThemeColor.BRIGHT : ThemeColor.GRAY
         );
      }

      this.width = FutureX.fontManager
            .getCustomFont()
            .func_78256_a(mode.getValue() == 0 ? this.overWorldCoords : this.overWorldCoords + " " + this.netherCoords)
         + 2;
      this.height = mode.getValue() == 0 ? mc.field_71466_p.field_78288_b * 2 + 4 : mc.field_71466_p.field_78288_b + 4;
   }
}
