package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.managers.social.friend.FriendManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.render.ESPUtil;
import java.awt.Color;
import java.util.HashMap;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.opengl.GL11;

public class Skeleton extends Module {
   public static Checkbox color = new Checkbox("Color", true);
   public static ColorPicker colorPicker = new ColorPicker(color, "Color Picker", new Color(250, 0, 250, 50));
   public static Slider lineWidth = new Slider("Line Width", 0.0, 1.0, 5.0, 1);
   ICamera camera = new Frustum();
   static HashMap<EntityPlayer, float[][]> entities = new HashMap<>();

   public Skeleton() {
      super("Skeleton", Module.Category.RENDER, "Shows the skeleton of nearby players");
   }

   @Override
   public void setup() {
      this.addSetting(color);
      this.addSetting(lineWidth);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent event) {
      if (!this.nullCheck()) {
         mc.func_175598_ae();
         if (mc.func_175598_ae().field_78733_k != null) {
            this.startEnd(true);
            GL11.glEnable(2903);
            GL11.glDisable(2848);
            entities.keySet().removeIf(this::doesNotContain);
            mc.field_71441_e.field_73010_i.forEach(skeletonEntity -> this.drawSkeleton(event, skeletonEntity));
            Gui.func_73734_a(0, 0, 0, 0, 0);
            this.startEnd(false);
         }
      }
   }

   void drawSkeleton(RenderWorldLastEvent event, EntityPlayer skeletonEntity) {
      this.camera
         .func_78547_a(
            mc.field_71439_g.field_70142_S + (mc.field_71439_g.field_70165_t - mc.field_71439_g.field_70142_S) * event.getPartialTicks(),
            mc.field_71439_g.field_70137_T + (mc.field_71439_g.field_70163_u - mc.field_71439_g.field_70137_T) * event.getPartialTicks(),
            mc.field_71439_g.field_70136_U + (mc.field_71439_g.field_70161_v - mc.field_71439_g.field_70136_U) * event.getPartialTicks()
         );
      float[][] skeletonPos = entities.get(skeletonEntity);
      if (skeletonPos != null
         && skeletonEntity.func_70089_S()
         && this.camera.func_78546_a(skeletonEntity.func_174813_aQ())
         && !skeletonEntity.field_70128_L
         && skeletonEntity != mc.field_71439_g
         && !skeletonEntity.func_70608_bn()) {
         GL11.glPushMatrix();
         GL11.glEnable(2848);
         GL11.glLineWidth((float)lineWidth.getValue());
         ESPUtil.setColor(FriendManager.isFriend(skeletonEntity.func_70005_c_()) ? Color.CYAN : colorPicker.getColor());
         GL11.glTranslated(
            this.getVec3(event, skeletonEntity).field_72450_a - mc.func_175598_ae().field_78725_b,
            this.getVec3(event, skeletonEntity).field_72448_b - mc.func_175598_ae().field_78726_c,
            this.getVec3(event, skeletonEntity).field_72449_c - mc.func_175598_ae().field_78723_d
         );
         GL11.glRotatef(
            -(skeletonEntity.field_70760_ar + (skeletonEntity.field_70761_aq - skeletonEntity.field_70760_ar) * event.getPartialTicks()), 0.0F, 1.0F, 0.0F
         );
         GL11.glTranslated(0.0, 0.0, skeletonEntity.func_70093_af() ? -0.235 : 0.0);
         GL11.glPushMatrix();
         ESPUtil.setColor(FriendManager.isFriend(skeletonEntity.func_70005_c_()) ? Color.CYAN : colorPicker.getColor());
         GL11.glTranslated(-0.125, skeletonEntity.func_70093_af() ? 0.6F : 0.75, 0.0);
         if (skeletonPos[3][0] != 0.0F) {
            GL11.glRotatef(skeletonPos[3][0] * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
         }

         if (skeletonPos[3][1] != 0.0F) {
            GL11.glRotatef(skeletonPos[3][1] * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
         }

         if (skeletonPos[3][2] != 0.0F) {
            GL11.glRotatef(skeletonPos[3][2] * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
         }

         GL11.glBegin(3);
         GL11.glVertex3d(0.0, 0.0, 0.0);
         GL11.glVertex3d(0.0, -(skeletonEntity.func_70093_af() ? 0.6F : 0.75F), 0.0);
         GL11.glEnd();
         GL11.glPopMatrix();
         GL11.glPushMatrix();
         ESPUtil.setColor(FriendManager.isFriend(skeletonEntity.func_70005_c_()) ? Color.CYAN : colorPicker.getColor());
         GL11.glTranslated(0.125, skeletonEntity.func_70093_af() ? 0.6F : 0.75, 0.0);
         if (skeletonPos[4][0] != 0.0F) {
            GL11.glRotatef(skeletonPos[4][0] * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
         }

         if (skeletonPos[4][1] != 0.0F) {
            GL11.glRotatef(skeletonPos[4][1] * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
         }

         if (skeletonPos[4][2] != 0.0F) {
            GL11.glRotatef(skeletonPos[4][2] * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
         }

         GL11.glBegin(3);
         GL11.glVertex3d(0.0, 0.0, 0.0);
         GL11.glVertex3d(0.0, -(skeletonEntity.func_70093_af() ? 0.6F : 0.75F), 0.0);
         GL11.glEnd();
         GL11.glPopMatrix();
         GL11.glTranslated(0.0, 0.0, skeletonEntity.func_70093_af() ? 0.25 : 0.0);
         GL11.glPushMatrix();
         ESPUtil.setColor(FriendManager.isFriend(skeletonEntity.func_70005_c_()) ? Color.CYAN : colorPicker.getColor());
         GL11.glTranslated(0.0, skeletonEntity.func_70093_af() ? -0.05 : 0.0, skeletonEntity.func_70093_af() ? -0.01725 : 0.0);
         GL11.glPushMatrix();
         ESPUtil.setColor(FriendManager.isFriend(skeletonEntity.func_70005_c_()) ? Color.CYAN : colorPicker.getColor());
         GL11.glTranslated(-0.375, (skeletonEntity.func_70093_af() ? 0.6F : 0.75F) + 0.55, 0.0);
         if (skeletonPos[1][0] != 0.0F) {
            GL11.glRotatef(skeletonPos[1][0] * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
         }

         if (skeletonPos[1][1] != 0.0F) {
            GL11.glRotatef(skeletonPos[1][1] * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
         }

         if (skeletonPos[1][2] != 0.0F) {
            GL11.glRotatef(-skeletonPos[1][2] * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
         }

         GL11.glBegin(3);
         GL11.glVertex3d(0.0, 0.0, 0.0);
         GL11.glVertex3d(0.0, -0.5, 0.0);
         GL11.glEnd();
         GL11.glPopMatrix();
         GL11.glPushMatrix();
         GL11.glTranslated(0.375, (skeletonEntity.func_70093_af() ? 0.6F : 0.75F) + 0.55, 0.0);
         if (skeletonPos[2][0] != 0.0F) {
            GL11.glRotatef(skeletonPos[2][0] * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
         }

         if (skeletonPos[2][1] != 0.0F) {
            GL11.glRotatef(skeletonPos[2][1] * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
         }

         if (skeletonPos[2][2] != 0.0F) {
            GL11.glRotatef(-skeletonPos[2][2] * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
         }

         GL11.glBegin(3);
         GL11.glVertex3d(0.0, 0.0, 0.0);
         GL11.glVertex3d(0.0, -0.5, 0.0);
         GL11.glEnd();
         GL11.glPopMatrix();
         GL11.glRotatef(
            skeletonEntity.field_70760_ar
               + (skeletonEntity.field_70761_aq - skeletonEntity.field_70760_ar) * event.getPartialTicks()
               - skeletonEntity.field_70759_as,
            0.0F,
            1.0F,
            0.0F
         );
         GL11.glPushMatrix();
         ESPUtil.setColor(FriendManager.isFriend(skeletonEntity.func_70005_c_()) ? Color.CYAN : colorPicker.getColor());
         GL11.glTranslated(0.0, (skeletonEntity.func_70093_af() ? 0.6F : 0.75F) + 0.55, 0.0);
         if (skeletonPos[0][0] != 0.0F) {
            GL11.glRotatef(skeletonPos[0][0] * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
         }

         GL11.glBegin(3);
         GL11.glVertex3d(0.0, 0.0, 0.0);
         GL11.glVertex3d(0.0, 0.3, 0.0);
         GL11.glEnd();
         GL11.glPopMatrix();
         GL11.glPopMatrix();
         GL11.glRotatef(skeletonEntity.func_70093_af() ? 25.0F : 0.0F, 1.0F, 0.0F, 0.0F);
         GL11.glTranslated(0.0, skeletonEntity.func_70093_af() ? -0.16175 : 0.0, skeletonEntity.func_70093_af() ? -0.48025 : 0.0);
         GL11.glPushMatrix();
         GL11.glTranslated(0.0, skeletonEntity.func_70093_af() ? 0.6F : 0.75, 0.0);
         GL11.glBegin(3);
         GL11.glVertex3d(-0.125, 0.0, 0.0);
         GL11.glVertex3d(0.125, 0.0, 0.0);
         GL11.glEnd();
         GL11.glPopMatrix();
         GL11.glPushMatrix();
         ESPUtil.setColor(FriendManager.isFriend(skeletonEntity.func_70005_c_()) ? Color.CYAN : colorPicker.getColor());
         GL11.glTranslated(0.0, skeletonEntity.func_70093_af() ? 0.6F : 0.75, 0.0);
         GL11.glBegin(3);
         GL11.glVertex3d(0.0, 0.0, 0.0);
         GL11.glVertex3d(0.0, 0.55, 0.0);
         GL11.glEnd();
         GL11.glPopMatrix();
         GL11.glPushMatrix();
         GL11.glTranslated(0.0, (skeletonEntity.func_70093_af() ? 0.6F : 0.75F) + 0.55, 0.0);
         GL11.glBegin(3);
         GL11.glVertex3d(-0.375, 0.0, 0.0);
         GL11.glVertex3d(0.375, 0.0, 0.0);
         GL11.glEnd();
         GL11.glPopMatrix();
         GL11.glPopMatrix();
      }
   }

   void startEnd(boolean revert) {
      if (revert) {
         GlStateManager.func_179094_E();
         GlStateManager.func_179147_l();
         GL11.glEnable(2848);
         GlStateManager.func_179097_i();
         GlStateManager.func_179090_x();
         GL11.glHint(3154, 4354);
      } else {
         GlStateManager.func_179084_k();
         GlStateManager.func_179098_w();
         GL11.glDisable(2848);
         GlStateManager.func_179126_j();
         GlStateManager.func_179121_F();
      }

      GlStateManager.func_179132_a(!revert);
   }

   Vec3d getVec3(RenderWorldLastEvent event, EntityPlayer skeletonEntity) {
      double x = skeletonEntity.field_70142_S + (skeletonEntity.field_70165_t - skeletonEntity.field_70142_S) * event.getPartialTicks();
      double y = skeletonEntity.field_70137_T + (skeletonEntity.field_70163_u - skeletonEntity.field_70137_T) * event.getPartialTicks();
      double z = skeletonEntity.field_70136_U + (skeletonEntity.field_70161_v - skeletonEntity.field_70136_U) * event.getPartialTicks();
      return new Vec3d(x, y, z);
   }

   public static void addEntity(EntityPlayer skeletonEntity, ModelPlayer model) {
      entities.put(
         skeletonEntity,
         new float[][]{
            {model.field_78116_c.field_78795_f, model.field_78116_c.field_78796_g, model.field_78116_c.field_78808_h},
            {model.field_178723_h.field_78795_f, model.field_178723_h.field_78796_g, model.field_178723_h.field_78808_h},
            {model.field_178722_k.field_78795_f, model.field_178722_k.field_78796_g, model.field_178722_k.field_78808_h},
            {model.field_178721_j.field_78795_f, model.field_178721_j.field_78796_g, model.field_178721_j.field_78808_h},
            {model.field_178722_k.field_78795_f, model.field_178722_k.field_78796_g, model.field_178722_k.field_78808_h}
         }
      );
   }

   boolean doesNotContain(EntityPlayer player) {
      return !mc.field_71441_e.field_73010_i.contains(player);
   }
}
