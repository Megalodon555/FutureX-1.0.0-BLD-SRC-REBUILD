package dev.futurex.futurex.mixin.mixins;

import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.managers.social.enemy.EnemyManager;
import dev.futurex.futurex.managers.social.friend.FriendManager;
import net.minecraft.client.gui.GuiPlayerTabOverlay;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.text.TextFormatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({GuiPlayerTabOverlay.class})
public class MixinGuiPlayerTabOverlay {
   @Inject(
      method = {"getPlayerName"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void getPlayerName(NetworkPlayerInfo networkPlayerInfoIn, CallbackInfoReturnable<String> callbackInfoReturnable) {
      if (ModuleManager.getModuleByName("Social").isEnabled()) {
         callbackInfoReturnable.cancel();
         callbackInfoReturnable.setReturnValue(this.getPlayerName(networkPlayerInfoIn));
      }
   }

   public String getPlayerName(NetworkPlayerInfo networkPlayerInfoIn) {
      String displayName = networkPlayerInfoIn.func_178854_k() != null
         ? networkPlayerInfoIn.func_178854_k().func_150254_d()
         : ScorePlayerTeam.func_96667_a(networkPlayerInfoIn.func_178850_i(), networkPlayerInfoIn.func_178845_a().getName());
      if (FriendManager.isFriend(displayName)) {
         return TextFormatting.AQUA + displayName;
      } else {
         return EnemyManager.isEnemy(displayName) ? TextFormatting.DARK_RED + displayName : displayName;
      }
   }
}
