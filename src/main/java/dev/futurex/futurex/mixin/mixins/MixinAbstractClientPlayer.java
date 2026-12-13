package dev.futurex.futurex.mixin.mixins;

import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.module.modules.render.ESP;
import javax.annotation.Nullable;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.util.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({AbstractClientPlayer.class})
public abstract class MixinAbstractClientPlayer {
   @Shadow
   @Nullable
   public abstract NetworkPlayerInfo func_175155_b();

   @Inject(
      method = {"getLocationCape"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void getLocationCape(CallbackInfoReturnable<ResourceLocation> cir) {
      if (ModuleManager.getModuleByName("Capes").isEnabled() && FutureX.capeManager.hasCape(this.func_175155_b().func_178845_a().getId())) {
         cir.setReturnValue(new ResourceLocation("futurex:futurex_cape.png"));
      }
   }

   @Inject(
      method = {"getLocationSkin()Lnet/minecraft/util/ResourceLocation;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void getLocationSkin(CallbackInfoReturnable<ResourceLocation> cir) {
      if (ModuleManager.getModuleByName("ESP").isEnabled() && ESP.mode.getValue() == 6) {
         cir.setReturnValue(new ResourceLocation("futurex:texturechams.png"));
      }
   }
}
