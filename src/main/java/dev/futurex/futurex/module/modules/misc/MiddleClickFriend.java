package dev.futurex.futurex.module.modules.misc;

import com.mojang.realmsclient.gui.ChatFormatting;
import dev.futurex.futurex.managers.social.friend.FriendManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.util.client.MessageUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.RayTraceResult.Type;
import org.lwjgl.input.Mouse;

public class MiddleClickFriend extends Module {
   boolean hasClicked = false;

   public MiddleClickFriend() {
      super("MiddleClickFriend", Module.Category.MISC, "Adds players to your friends list when you middle click them");
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (!Mouse.isButtonDown(2)) {
            this.hasClicked = false;
         } else {
            if (!this.hasClicked) {
               this.hasClicked = true;
               RayTraceResult result = mc.field_71476_x;
               if (result == null || result.field_72313_a != Type.ENTITY || !(result.field_72308_g instanceof EntityPlayer)) {
                  return;
               }

               if (FriendManager.isFriend(mc.field_71476_x.field_72308_g.func_70005_c_())) {
                  FriendManager.removeFriend(mc.field_71476_x.field_72308_g.func_70005_c_());
                  MessageUtil.sendClientMessage(
                     ChatFormatting.RED
                        + "Removed "
                        + ChatFormatting.LIGHT_PURPLE
                        + mc.field_71476_x.field_72308_g.func_70005_c_()
                        + ChatFormatting.WHITE
                        + " from friends list"
                  );
               } else {
                  FriendManager.addFriend(mc.field_71476_x.field_72308_g.func_70005_c_());
                  MessageUtil.sendClientMessage(
                     ChatFormatting.GREEN
                        + "Added "
                        + ChatFormatting.LIGHT_PURPLE
                        + mc.field_71476_x.field_72308_g.func_70005_c_()
                        + ChatFormatting.WHITE
                        + " to friends list"
                  );
               }
            }
         }
      }
   }
}
