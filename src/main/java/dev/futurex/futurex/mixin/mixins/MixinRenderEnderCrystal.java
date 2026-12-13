package dev.futurex.futurex.mixin.mixins;

import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.modules.render.ESP;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderEnderCrystal;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.util.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {RenderEnderCrystal.class},
   priority = 1006
)
public abstract class MixinRenderEnderCrystal implements MixinInterface {
   @Final
   @Shadow
   private ModelBase field_76995_b;
   @Final
   @Shadow
   private ModelBase field_188316_g;
   @Final
   @Shadow
   private static ResourceLocation field_110787_a;

   @Redirect(
      method = {"doRender(Lnet/minecraft/entity/item/EntityEnderCrystal;DDDFF)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/ModelBase;render(Lnet/minecraft/entity/Entity;FFFFFF)V"
      )
   )
   private void render1(
      ModelBase modelBase, Entity entityIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale
   ) {
      if (!ModuleManager.getModuleByName("ESP").isEnabled() || !ESP.crystals.getValue() || ESP.mode.getValue() != 3 || ESP.mode.getValue() != 4) {
         modelBase.func_78088_a(entityIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
      }
   }

   @Redirect(
      method = {"doRender(Lnet/minecraft/entity/item/EntityEnderCrystal;DDDFF)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/ModelBase;render(Lnet/minecraft/entity/Entity;FFFFFF)V",
         ordinal = 1
      )
   )
   private void render2(
      ModelBase modelBase, Entity entityIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale
   ) {
      if (!ModuleManager.getModuleByName("ESP").isEnabled() || !ESP.crystals.getValue() || ESP.mode.getValue() != 3 || ESP.mode.getValue() != 4) {
         modelBase.func_78088_a(entityIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
      }
   }

   @Inject(
      method = {"doRender(Lnet/minecraft/entity/item/EntityEnderCrystal;DDDFF)V"},
      at = {@At("RETURN")},
      cancellable = true
   )
   public void IdoRender(EntityEnderCrystal entity, double x, double y, double z, float entityYaw, float partialTicks, CallbackInfo callback) {
      try {
         if (ModuleManager.getModuleByName("ESP").isEnabled() && ESP.crystals.getValue()) {
            ESP.espMode.drawESPCrystal(this.field_76995_b, this.field_188316_g, entity, x, y, z, entityYaw, partialTicks, callback, field_110787_a);
         }
      } catch (Exception var12) {
      }
   }
}
