package dev.futurex.futurex.gui.hud.element.elements;

import dev.futurex.futurex.gui.hud.element.AnchorPoint;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.managers.social.friend.FriendManager;
import dev.futurex.futurex.util.client.MathUtil;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.combat.EnemyUtil;
import dev.futurex.futurex.util.render.FontUtil;
import dev.futurex.futurex.util.world.WorldUtil;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.text.TextFormatting;

public class TextRadar extends HUDElement {
   int count;

   public TextRadar() {
      super("TextRadar", 2, 80, HUDElement.Category.MISC, AnchorPoint.TopLeft);
   }

   @Override
   public void renderElement() {
      this.count = 0;
      int screenWidth = new ScaledResolution(mc).func_78326_a();
      WorldUtil.getNearbyPlayers(20.0)
         .forEach(
            entityPlayer -> {
               int screenWidthScaled = new ScaledResolution(mc).func_78326_a();
               float modWidth = FontUtil.getStringWidth(
                  this.getHealthText(EnemyUtil.getHealth(entityPlayer))
                     + String.valueOf(EnemyUtil.getHealth(entityPlayer))
                     + (FriendManager.isFriend(entityPlayer.func_70005_c_()) ? TextFormatting.AQUA : TextFormatting.RESET)
                     + entityPlayer.func_70005_c_()
                     + TextFormatting.WHITE
                     + mc.field_71439_g.func_70032_d(entityPlayer)
               );
               String modText = this.getHealthText(EnemyUtil.getHealth(entityPlayer))
                  + String.valueOf(MathUtil.roundAvoid(EnemyUtil.getHealth(entityPlayer), 1))
                  + " "
                  + (FriendManager.isFriend(entityPlayer.func_70005_c_()) ? TextFormatting.AQUA : TextFormatting.RESET)
                  + entityPlayer.func_70005_c_()
                  + TextFormatting.WHITE
                  + " "
                  + MathUtil.roundAvoid(mc.field_71439_g.func_70032_d(entityPlayer), 1);
               if (this.x < screenWidthScaled / 2) {
                  FontUtil.drawString(modText, this.x - 2, this.y + 10 * this.count, ThemeColor.BRIGHT);
               } else {
                  FontUtil.drawString(modText, this.x, this.y + 10 * this.count, ThemeColor.BRIGHT);
               }

               this.count++;
               if (this.x < screenWidth / 2) {
                  this.width = (int)(modWidth + 5.0F);
               } else {
                  this.width = (int)(modWidth - 5.0F);
               }
            }
         );
      this.height = (mc.field_71466_p.field_78288_b + 1) * this.count;
   }

   public TextFormatting getHealthText(float health) {
      if (health <= 4.0F) {
         return TextFormatting.RED;
      } else if (health <= 8.0F) {
         return TextFormatting.GOLD;
      } else if (health <= 12.0F) {
         return TextFormatting.YELLOW;
      } else {
         return health <= 16.0F ? TextFormatting.DARK_GREEN : TextFormatting.GREEN;
      }
   }
}
