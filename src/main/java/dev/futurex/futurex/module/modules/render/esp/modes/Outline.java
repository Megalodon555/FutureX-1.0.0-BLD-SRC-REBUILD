package dev.futurex.futurex.module.modules.render.esp.modes;

import dev.futurex.futurex.managers.social.friend.FriendManager;
import dev.futurex.futurex.module.modules.render.ESP;
import dev.futurex.futurex.module.modules.render.esp.ESPMode;
import dev.futurex.futurex.util.render.ESPUtil;
import dev.futurex.futurex.util.render.RenderUtil;
import dev.futurex.futurex.util.world.EntityUtil;
import java.awt.Color;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class Outline extends ESPMode {
   public Outline() {
      this.isMixin = true;
   }

   @Override
   public void drawESPMixin(
      ModelBase mainModel,
      Entity entitylivingbaseIn,
      float limbSwing,
      float limbSwingAmount,
      float ageInTicks,
      float netHeadYaw,
      float headPitch,
      float scaleFactor
   ) {
      if (entitylivingbaseIn != mc.field_71439_g.func_184187_bx()) {
         RenderUtil.camera.func_78547_a(mc.func_175606_aa().field_70165_t, mc.func_175606_aa().field_70163_u, mc.func_175606_aa().field_70161_v);
         if (RenderUtil.camera.func_78546_a(entitylivingbaseIn.func_174813_aQ())) {
            if (ESP.colorManager.abstractColorRegistry.containsKey(entitylivingbaseIn.getClass())
               && (
                  entitylivingbaseIn instanceof EntityPlayer && !(entitylivingbaseIn instanceof EntityPlayerSP) && ESP.players.getValue()
                     || EntityUtil.isPassive(entitylivingbaseIn) && ESP.animals.getValue()
                     || EntityUtil.isHostileMob(entitylivingbaseIn) && ESP.mobs.getValue()
                     || EntityUtil.isVehicle(entitylivingbaseIn) && ESP.vehicles.getValue()
                     || entitylivingbaseIn instanceof EntityEnderCrystal && ESP.crystals.getValue()
               )) {
               ESPUtil.setColor(
                  FriendManager.isFriend(entitylivingbaseIn.func_70005_c_())
                     ? ESP.colorManager.colorRegistry.get("Friend")
                     : ESP.colorManager.abstractColorRegistry.get(entitylivingbaseIn.getClass())
               );
               mainModel.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
               ESPUtil.renderOne((float)ESP.lineWidth.getValue());
               mainModel.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
               ESPUtil.renderTwo();
               mainModel.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
               ESPUtil.renderThree();
               ESPUtil.renderFour();
               ESPUtil.setColor(
                  FriendManager.isFriend(entitylivingbaseIn.func_70005_c_())
                     ? ESP.colorManager.colorRegistry.get("Friend")
                     : ESP.colorManager.abstractColorRegistry.get(entitylivingbaseIn.getClass())
               );
               mainModel.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
               ESPUtil.renderFive();
               ESPUtil.setColor(Color.WHITE);
            }
         }
      }
   }

   @Override
   public void drawESPCrystal(
      ModelBase modelEnderCrystal,
      ModelBase modelEnderCrystalNoBase,
      EntityEnderCrystal entityEnderCrystalIn,
      double x,
      double y,
      double z,
      float entityYaw,
      float partialTicks,
      CallbackInfo callback,
      ResourceLocation texture
   ) {
      RenderUtil.camera.func_78547_a(mc.func_175606_aa().field_70165_t, mc.func_175606_aa().field_70163_u, mc.func_175606_aa().field_70161_v);
      if (RenderUtil.camera.func_78546_a(entityEnderCrystalIn.func_174813_aQ())) {
         if (ESP.colorManager.abstractColorRegistry.containsKey(entityEnderCrystalIn.getClass())) {
            float rotation = entityEnderCrystalIn.field_70261_a + partialTicks;
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x, y, z);
            mc.field_175616_W.field_78724_e.func_110577_a(texture);
            float rotationRounded = MathHelper.func_76126_a(rotation * 0.2F) / 2.0F + 0.5F;
            rotationRounded = (float)(rotationRounded + Math.pow(rotationRounded, 2.0));
            GL11.glLineWidth((float)(3.0 + ESP.lineWidth.getValue()));
            if (entityEnderCrystalIn.func_184520_k()) {
               modelEnderCrystal.func_78088_a(entityEnderCrystalIn, 0.0F, rotation * 3.0F, rotationRounded * 0.2F, 0.0F, 0.0F, 0.0625F);
            } else {
               modelEnderCrystalNoBase.func_78088_a(entityEnderCrystalIn, 0.0F, rotation * 3.0F, rotationRounded * 0.2F, 0.0F, 0.0F, 0.0625F);
            }

            ESPUtil.renderOne((float)(3.0 + ESP.lineWidth.getValue()));
            if (entityEnderCrystalIn.func_184520_k()) {
               modelEnderCrystal.func_78088_a(entityEnderCrystalIn, 0.0F, rotation * 3.0F, rotationRounded * 0.2F, 0.0F, 0.0F, 0.0625F);
            } else {
               modelEnderCrystalNoBase.func_78088_a(entityEnderCrystalIn, 0.0F, rotation * 3.0F, rotationRounded * 0.2F, 0.0F, 0.0F, 0.0625F);
            }

            ESPUtil.renderTwo();
            if (entityEnderCrystalIn.func_184520_k()) {
               modelEnderCrystal.func_78088_a(entityEnderCrystalIn, 0.0F, rotation * 3.0F, rotationRounded * 0.2F, 0.0F, 0.0F, 0.0625F);
            } else {
               modelEnderCrystalNoBase.func_78088_a(entityEnderCrystalIn, 0.0F, rotation * 3.0F, rotationRounded * 0.2F, 0.0F, 0.0F, 0.0625F);
            }

            ESPUtil.renderThree();
            ESPUtil.renderFour();
            ESPUtil.setColor(ESP.colorManager.abstractColorRegistry.get(entityEnderCrystalIn.getClass()));
            if (entityEnderCrystalIn.func_184520_k()) {
               modelEnderCrystal.func_78088_a(entityEnderCrystalIn, 0.0F, rotation * 3.0F, rotationRounded * 0.2F, 0.0F, 0.0F, 0.0625F);
            } else {
               modelEnderCrystalNoBase.func_78088_a(entityEnderCrystalIn, 0.0F, rotation * 3.0F, rotationRounded * 0.2F, 0.0F, 0.0F, 0.0625F);
            }

            ESPUtil.renderFive();
            GlStateManager.func_179121_F();
         }
      }
   }
}
