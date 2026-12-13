package dev.futurex.futurex.util.render.shader.shaders;

import dev.futurex.futurex.util.render.shader.FramebufferShader;
import org.lwjgl.opengl.GL20;

public final class Glow extends FramebufferShader {
   public static final Glow Glow_SHADER = new Glow();

   public Glow() {
      super("glow.frag");
   }

   @Override
   public void setupUniforms() {
      this.setupUniform("texture");
      this.setupUniform("texelSize");
      this.setupUniform("color");
      this.setupUniform("divider");
      this.setupUniform("radius");
      this.setupUniform("maxSample");
   }

   @Override
   public void updateUniforms() {
      GL20.glUniform1i(this.getUniform("texture"), 0);
      GL20.glUniform2f(
         this.getUniform("texelSize"), 1.0F / mc.field_71443_c * (this.radius * this.quality), 1.0F / mc.field_71440_d * (this.radius * this.quality)
      );
      GL20.glUniform4f(this.getUniform("color"), this.red, this.green, this.blue, this.alpha);
      GL20.glUniform1f(this.getUniform("radius"), this.radius);
   }
}
