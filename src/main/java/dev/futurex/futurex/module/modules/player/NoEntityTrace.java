package dev.futurex.futurex.module.modules.player;

import dev.futurex.futurex.module.Module;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.RayTraceResult.Type;

public class NoEntityTrace extends Module {
   boolean focus = false;

   public NoEntityTrace() {
      super("NoEntityTrace", Module.Category.PLAYER, "Allows you to mine through entities");
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         mc.field_71441_e
            .field_72996_f
            .stream()
            .filter(entity -> entity instanceof EntityLivingBase)
            .filter(entity -> mc.field_71439_g == entity)
            .map(entity -> (EntityLivingBase)entity)
            .filter(entity -> !entity.field_70128_L)
            .forEach(this::processHit);
         RayTraceResult normalResult = mc.field_71476_x;
         if (normalResult != null) {
            this.focus = normalResult.field_72313_a == Type.ENTITY;
         }
      }
   }

   private void processHit(EntityLivingBase event) {
      RayTraceResult bypassResult = event.func_174822_a(6.0, mc.func_184121_ak());
      if (bypassResult != null && this.focus && bypassResult.field_72313_a == Type.BLOCK) {
         BlockPos pos = bypassResult.func_178782_a();
         if (mc.field_71474_y.field_74312_F.func_151470_d()) {
            mc.field_71442_b.func_180512_c(pos, EnumFacing.UP);
         }
      }
   }
}
