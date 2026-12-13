package dev.futurex.futurex.module.modules.render.esp.modes;

import dev.futurex.futurex.managers.social.friend.FriendManager;
import dev.futurex.futurex.module.modules.render.ESP;
import dev.futurex.futurex.module.modules.render.esp.ESPMode;
import dev.futurex.futurex.util.render.ESPUtil;
import dev.futurex.futurex.util.render.RenderUtil;
import dev.futurex.futurex.util.world.EntityUtil;
import java.awt.Color;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.GlStateManager.DestFactor;
import net.minecraft.client.renderer.GlStateManager.SourceFactor;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.opengl.GL11;

public class TwoD extends ESPMode {
   public TwoD() {
      this.isRender = true;
   }

   @Override
   public void drawESP() {
      if (mc.func_175598_ae().field_78733_k != null) {
         mc.field_71441_e
            .field_72996_f
            .stream()
            .filter(entity -> mc.field_71439_g != entity)
            .forEach(
               entitylivingbaseIn -> {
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
                        GL11.glBlendFunc(770, 771);
                        GlStateManager.func_187428_a(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO);
                        GlStateManager.func_187441_d(1.5F);
                        GlStateManager.func_179090_x();
                        GlStateManager.func_179132_a(false);
                        GlStateManager.func_179147_l();
                        GlStateManager.func_179097_i();
                        GlStateManager.func_179140_f();
                        GlStateManager.func_179129_p();
                        GlStateManager.func_179141_d();
                        ESPUtil.setColor(Color.WHITE);
                        GlStateManager.func_179094_E();
                        GlStateManager.func_179137_b(
                           EntityUtil.getInterpolatedPos(entitylivingbaseIn, mc.func_184121_ak()).field_72450_a - mc.func_175598_ae().field_78725_b,
                           EntityUtil.getInterpolatedPos(entitylivingbaseIn, mc.func_184121_ak()).field_72448_b - mc.func_175598_ae().field_78726_c,
                           EntityUtil.getInterpolatedPos(entitylivingbaseIn, mc.func_184121_ak()).field_72449_c - mc.func_175598_ae().field_78723_d
                        );
                        GlStateManager.func_187432_a(0.0F, 1.0F, 0.0F);
                        GlStateManager.func_179114_b(-mc.func_175598_ae().field_78735_i, 0.0F, 1.0F, 0.0F);
                        GlStateManager.func_179114_b(mc.func_175598_ae().field_78733_k.field_74320_O == 2 ? -1 : 1, 1.0F, 0.0F, 0.0F);
                        ESPUtil.setColor(Color.WHITE);
                        GL11.glLineWidth(1.0F);
                        GL11.glEnable(2848);
                        ESPUtil.setColor(
                           FriendManager.isFriend(entitylivingbaseIn.func_70005_c_())
                              ? ESP.colorManager.colorRegistry.get("Friend")
                              : ESP.colorManager.abstractColorRegistry.get(entitylivingbaseIn.getClass())
                        );
                        ESPUtil.draw2D(entitylivingbaseIn);
                        GlStateManager.func_179089_o();
                        GlStateManager.func_179132_a(true);
                        GlStateManager.func_179098_w();
                        GlStateManager.func_179147_l();
                        GlStateManager.func_179126_j();
                        ESPUtil.setColor(Color.WHITE);
                        GlStateManager.func_179121_F();
                        ESPUtil.setColor(Color.WHITE);
                     }
                  }
               }
            );
      }
   }
}
