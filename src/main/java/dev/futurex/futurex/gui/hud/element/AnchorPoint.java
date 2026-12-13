package dev.futurex.futurex.gui.hud.element;

import dev.futurex.futurex.mixin.MixinInterface;
import net.minecraft.client.gui.ScaledResolution;

public enum AnchorPoint implements MixinInterface {
   TopRight(new ScaledResolution(mc).func_78326_a() - 2, 2),
   TopLeft(2, 2),
   BottomRight(new ScaledResolution(mc).func_78326_a() - 2, new ScaledResolution(mc).func_78328_b() - 2),
   BottomLeft(2, new ScaledResolution(mc).func_78328_b() - 2),
   None(-1, -1);

   int x;
   int y;

   private AnchorPoint(int x, int y) {
      this.x = x;
      this.y = y;
   }
}
