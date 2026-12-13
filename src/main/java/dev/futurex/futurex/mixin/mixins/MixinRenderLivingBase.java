package dev.futurex.futurex.mixin.mixins;

import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.modules.render.ESP;
import dev.futurex.futurex.module.modules.render.NoRender;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.GlStateManager.Profile;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.entity.EntityLivingBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({RenderLivingBase.class})
public abstract class MixinRenderLivingBase<T extends EntityLivingBase> extends Render<T> implements MixinInterface {
   @Shadow
   protected ModelBase field_77045_g;

   protected MixinRenderLivingBase() {
      super(null);
   }

   @Inject(
      method = {"renderModel"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/ModelBase;render(Lnet/minecraft/entity/Entity;FFFFFF)V"
      )}
   )
   private void renderModelWrapper(
      EntityLivingBase entitylivingbaseIn,
      float limbSwing,
      float limbSwingAmount,
      float ageInTicks,
      float netHeadYaw,
      float headPitch,
      float scaleFactor,
      CallbackInfo info
   ) {
      if (ModuleManager.getModuleByName("NoRender").isEnabled()
         && NoRender.noCluster.getValue()
         && entitylivingbaseIn != mc.field_71439_g
         && mc.field_71439_g.func_70032_d(entitylivingbaseIn) < 1.0F) {
         GlStateManager.func_187408_a(Profile.TRANSPARENT_MODEL);
      }

      if (ModuleManager.getModuleByName("ESP").isEnabled() && ESP.espMode.isMixin) {
         ESP.espMode.drawESPMixin(this.field_77045_g, entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
      }
   }
}
