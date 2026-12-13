package dev.futurex.futurex.module.modules.render.esp.modes;

import dev.futurex.futurex.FutureX;
import dev.futurex.futurex.module.modules.render.ESP;
import dev.futurex.futurex.module.modules.render.esp.ESPMode;
import dev.futurex.futurex.util.render.shader.FramebufferShader;
import java.awt.Color;
import net.minecraft.entity.Entity;
import net.minecraftforge.client.event.RenderWorldLastEvent;

public class Shader extends ESPMode {
   @Override
   public void drawESPOverlay(RenderWorldLastEvent event) {
      FramebufferShader shader = dev.futurex.futurex.util.render.shader.shaders.Glow.Glow_SHADER;
      if (shader != null) {
         shader.startDraw(event.getPartialTicks());

         try {
            for (Entity entity : mc.field_71441_e.field_72996_f) {
               mc.func_175598_ae().func_188388_a(entity, mc.field_71428_T.field_194147_b, true);
            }
         } catch (Exception var5) {
            FutureX.LOGGER.info("cannot render entity");
         }

         float radius = (float)ESP.lineWidth.getValue();
         shader.stopDraw(new Color(255, 255, 255), radius, 1.0F);
      }
   }
}
