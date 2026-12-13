package dev.futurex.futurex.gui.window.windows;

import dev.futurex.futurex.gui.window.Window;
import dev.futurex.futurex.managers.social.friend.FriendManager;
import dev.futurex.futurex.util.client.MathUtil;
import dev.futurex.futurex.util.client.color.ThemeColor;
import dev.futurex.futurex.util.render.FontUtil;
import dev.futurex.futurex.util.render.GUIUtil;
import dev.futurex.futurex.util.render.Render2DUtil;
import dev.futurex.futurex.util.render.builder.Render2DBuilder;
import java.awt.Color;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ImageBufferDownload;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StringUtils;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public class SocialWindow extends Window {
   public int scrollbar = 0;

   public SocialWindow() {
      super("Social Manager", 300, 100, 200, 200, new ResourceLocation("futurex:social.png"));
   }

   @Override
   public void drawWindowBase() {
      Render2DUtil.drawRect(
         this.x - 2,
         (double)(this.y + 14),
         this.x + this.width + 2,
         (double)(this.y + this.height + 30),
         1,
         new Color(36, 36, 36, 60).getRGB(),
         ThemeColor.COLOR,
         false,
         Render2DBuilder.Render2DMode.Both
      );
   }

   @Override
   public void drawWindow() {
      Render2DUtil.drawRect(
         this.x - 2,
         (double)(this.y + 14),
         this.x + this.width + 2,
         (double)(this.y + 29 + this.height),
         1,
         new Color(36, 36, 36, 60).getRGB(),
         ThemeColor.COLOR,
         false,
         Render2DBuilder.Render2DMode.Both
      );
      Render2DUtil.drawRect(
         this.x + this.width - 9,
         (double)(this.y + 14 + 2),
         this.x + this.width - 1,
         (double)(this.y + 27 + this.height),
         1,
         new Color(36, 36, 36, 70).getRGB(),
         new Color(0, 0, 0, 70).getRGB(),
         false,
         Render2DBuilder.Render2DMode.Both
      );
      Render2DUtil.drawRect(
         this.x + this.width - 9,
         (double)((int)MathUtil.clamp(this.y + 16 + MathUtil.clamp(this.scrollbar, 0.0F, 216.0F), this.y + 14, this.y + 12 + this.height)),
         this.x + this.width - 1,
         (double)((int)MathUtil.clamp(this.y + 31 + MathUtil.clamp(this.scrollbar, 0.0F, 216.0F), this.y + 14, this.y + 12 + this.height)),
         1,
         ThemeColor.COLOR,
         -1,
         false,
         Render2DBuilder.Render2DMode.Normal
      );
      int playerOffset = 0;

      for (EntityPlayer player : mc.field_71441_e.field_73010_i) {
         int friendColor = -870112477;
         if (GUIUtil.mouseOver(
            this.x + this.width - 41,
            (int)(this.y + 14 + 1 + 16 * playerOffset + MathUtil.clamp(this.scrollbar, 0.0F, 10000.0F)),
            this.x + this.width - 5,
            (int)(this.y + 14 + 18 + 16 * playerOffset + MathUtil.clamp(this.scrollbar, 0.0F, 10000.0F))
         )) {
            friendColor = -868730824;
            if (GUIUtil.ldown) {
               if (FriendManager.isFriend(player.func_70005_c_())) {
                  FriendManager.removeFriend(player.func_70005_c_());
               } else {
                  FriendManager.addFriend(player.func_70005_c_());
               }
            }
         }

         Render2DBuilder.prepareScissor(this.x, this.y + 14, this.x + this.width - 9, this.y + 29 + this.height);
         Render2DBuilder.translate(0, (int)MathUtil.clamp(this.scrollbar, -10000.0F, 0.0F));
         Render2DUtil.drawRect(
            this.x + 1,
            (double)(this.y + 14 + 1 + 16 * playerOffset),
            this.x + this.width - 5,
            (double)(this.y + 14 + 18 + 16 * playerOffset),
            1,
            new Color(18, 18, 18, 90).getRGB(),
            new Color(0, 0, 0, 90).getRGB(),
            false,
            Render2DBuilder.Render2DMode.Both
         );
         FontUtil.drawString(
            player.func_70005_c_(),
            this.x + 23,
            this.y + 14 + 6 + 16 * playerOffset,
            FriendManager.isFriend(player.func_70005_c_()) ? new Color(85, 231, 215).getRGB() : -1
         );

         try {
            ResourceLocation resourceLocation = AbstractClientPlayer.func_110311_f(player.func_70005_c_());
            this.getDownloadImageSkin(resourceLocation, player.func_70005_c_());
            mc.func_110434_K().func_110577_a(resourceLocation);
            GlStateManager.func_179098_w();
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            GuiScreen.func_152125_a(this.x + 3, this.y + 14 + 2 + 16 * playerOffset, 8.0F, 8.0F, 8, 8, 16, 16, 64.0F, 64.0F);
         } catch (Exception var6) {
         }

         Render2DUtil.drawRect(
            this.x + this.width - 41,
            (double)(this.y + 14 + 1 + 16 * playerOffset),
            this.x + this.width - 5,
            (double)(this.y + 14 + 18 + 16 * playerOffset),
            0,
            FriendManager.isFriend(player.func_70005_c_()) ? ThemeColor.COLOR : friendColor,
            -1,
            false,
            Render2DBuilder.Render2DMode.Normal
         );
         FontUtil.drawString("Friend", this.x + this.width - 38, this.y + 14 + 4 + 16 * playerOffset + 1, -1);
         Render2DBuilder.translate(0, (int)(-MathUtil.clamp(this.scrollbar, -10000.0F, 0.0F)));
         Render2DBuilder.restoreScissor();
         playerOffset++;
      }
   }

   @Override
   public void mouseWheelListen() {
      int scrollWheel = Mouse.getDWheel();
      if (GUIUtil.mouseOver(this.x, this.y, this.x + this.width, this.y + this.height)) {
         if (scrollWheel < 0) {
            this.scrollbar += 11;
         } else if (scrollWheel > 0) {
            this.scrollbar -= 11;
         }
      }
   }

   public ThreadDownloadImageData getDownloadImageSkin(ResourceLocation resourceLocationIn, String username) {
      mc.func_110434_K().func_110581_b(resourceLocationIn);
      ThreadDownloadImageData textureObject = new ThreadDownloadImageData(
         null,
         String.format("https://minotar.net/avatar/%s/64.png", StringUtils.func_76338_a(username)),
         DefaultPlayerSkin.func_177334_a(AbstractClientPlayer.func_175147_b(username)),
         new ImageBufferDownload()
      );
      mc.func_110434_K().func_110579_a(resourceLocationIn, textureObject);
      return textureObject;
   }
}
