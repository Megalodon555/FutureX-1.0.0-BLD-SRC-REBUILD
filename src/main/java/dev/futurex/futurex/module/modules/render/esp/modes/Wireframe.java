package dev.futurex.futurex.module.modules.render.esp.modes;

import dev.futurex.futurex.managers.social.friend.FriendManager;
import dev.futurex.futurex.module.modules.render.ESP;
import dev.futurex.futurex.module.modules.render.esp.ESPMode;
import dev.futurex.futurex.util.render.ESPUtil;
import dev.futurex.futurex.util.render.RenderUtil;
import dev.futurex.futurex.util.world.EntityUtil;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.GlStateManager.Profile;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class Wireframe extends ESPMode {
   public Wireframe() {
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
            GlStateManager.func_187408_a(Profile.TRANSPARENT_MODEL);
            GL11.glPushMatrix();
            GL11.glPushAttrib(1048575);
            GL11.glDisable(3008);
            GL11.glDisable(2929);
            GL11.glPolygonMode(1032, 6913);
            GL11.glEnable(2848);
            GL11.glLineWidth((float)(ESP.lineWidth.getValue() - 1.0));
            if (ESP.xqz.getValue()) {
               ESPUtil.setColor(
                  FriendManager.isFriend(entitylivingbaseIn.func_70005_c_())
                     ? ESP.colorManager.colorRegistry.get("Friend")
                     : ESP.colorManager.colorRegistry.get("XQZ")
               );
            } else {
               ESPUtil.setColor(
                  FriendManager.isFriend(entitylivingbaseIn.func_70005_c_())
                     ? ESP.colorManager.colorRegistry.get("Friend")
                     : ESP.colorManager.abstractColorRegistry.get(entitylivingbaseIn.getClass())
               );
            }

            GL11.glDisable(3553);
            mainModel.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
            GL11.glEnable(2929);
            ESPUtil.setColor(
               FriendManager.isFriend(entitylivingbaseIn.func_70005_c_())
                  ? ESP.colorManager.colorRegistry.get("Friend")
                  : ESP.colorManager.abstractColorRegistry.get(entitylivingbaseIn.getClass())
            );
            mainModel.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
            if (ESP.xqz.getValue()) {
               ESPUtil.setColor(
                  FriendManager.isFriend(entitylivingbaseIn.func_70005_c_())
                     ? ESP.colorManager.colorRegistry.get("Friend")
                     : ESP.colorManager.colorRegistry.get("XQZ")
               );
            } else {
               ESPUtil.setColor(
                  FriendManager.isFriend(entitylivingbaseIn.func_70005_c_())
                     ? ESP.colorManager.colorRegistry.get("Friend")
                     : ESP.colorManager.abstractColorRegistry.get(entitylivingbaseIn.getClass())
               );
            }

            GL11.glEnable(3553);
            GL11.glEnable(3008);
            GL11.glPopAttrib();
            GL11.glPopMatrix();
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
            GlStateManager.func_187408_a(Profile.TRANSPARENT_MODEL);
            GL11.glPushMatrix();
            float rotation = entityEnderCrystalIn.field_70261_a + partialTicks;
            GlStateManager.func_179137_b(x, y, z);
            mc.field_175616_W.field_78724_e.func_110577_a(texture);
            float rotationMoved = MathHelper.func_76126_a(rotation * 0.2F) / 2.0F + 0.5F;
            rotationMoved += rotationMoved * rotationMoved;
            GL11.glDisable(3008);
            GL11.glDisable(2929);
            GL11.glPushAttrib(1048575);
            GL11.glPolygonMode(1032, 6913);
            GL11.glEnable(2848);
            GL11.glLineWidth((float)(ESP.lineWidth.getValue() - 1.0));
            if (ESP.xqz.getValue()) {
               ESPUtil.setColor(ESP.colorManager.colorRegistry.get("XQZ"));
            } else {
               ESPUtil.setColor(ESP.colorManager.abstractColorRegistry.get(entityEnderCrystalIn.getClass()));
            }

            GL11.glDisable(3553);
            if (entityEnderCrystalIn.func_184520_k()) {
               modelEnderCrystal.func_78088_a(entityEnderCrystalIn, 0.0F, rotation * 3.0F, rotationMoved * 0.2F, 0.0F, 0.0F, 0.0625F);
            } else {
               modelEnderCrystalNoBase.func_78088_a(entityEnderCrystalIn, 0.0F, rotation * 3.0F, rotationMoved * 0.2F, 0.0F, 0.0F, 0.0625F);
            }

            GL11.glEnable(2929);
            ESPUtil.setColor(ESP.colorManager.abstractColorRegistry.get(entityEnderCrystalIn.getClass()));
            if (entityEnderCrystalIn.func_184520_k()) {
               modelEnderCrystal.func_78088_a(entityEnderCrystalIn, 0.0F, rotation * 3.0F, rotationMoved * 0.2F, 0.0F, 0.0F, 0.0625F);
            } else {
               modelEnderCrystalNoBase.func_78088_a(entityEnderCrystalIn, 0.0F, rotation * 3.0F, rotationMoved * 0.2F, 0.0F, 0.0F, 0.0625F);
            }

            if (ESP.xqz.getValue()) {
               ESPUtil.setColor(ESP.colorManager.colorRegistry.get("XQZ"));
            } else {
               ESPUtil.setColor(ESP.colorManager.abstractColorRegistry.get(entityEnderCrystalIn.getClass()));
            }

            GL11.glEnable(3553);
            GL11.glEnable(3008);
            GL11.glPopAttrib();
            GL11.glPopMatrix();
         }
      }
   }
}
