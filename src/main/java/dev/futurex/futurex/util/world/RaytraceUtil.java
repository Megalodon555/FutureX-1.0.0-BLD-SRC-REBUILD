package dev.futurex.futurex.util.world;

import dev.futurex.futurex.mixin.MixinInterface;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class RaytraceUtil implements MixinInterface {
   public static boolean raytraceBlock(BlockPos blockPos, double offset) {
      return mc.field_71441_e
            .func_147447_a(
               new Vec3d(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + mc.field_71439_g.func_70047_e(), mc.field_71439_g.field_70161_v),
               new Vec3d(blockPos.func_177958_n(), blockPos.func_177956_o() + offset, blockPos.func_177952_p()),
               false,
               true,
               false
            )
         == null;
   }

   public static boolean raytraceQuill(BlockPos blockPos, double offset) {
      return mc.field_71441_e
            .func_147447_a(
               new Vec3d(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + mc.field_71439_g.func_70047_e(), mc.field_71439_g.field_70161_v),
               new Vec3d(blockPos.func_177958_n(), blockPos.func_177956_o() + offset + 1.5, blockPos.func_177952_p()),
               false,
               true,
               false
            )
         == null;
   }

   public static boolean raytraceEntity(Entity entity) {
      return mc.field_71441_e
            .func_147447_a(
               new Vec3d(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + mc.field_71439_g.func_70047_e(), mc.field_71439_g.field_70161_v),
               new Vec3d(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v),
               false,
               true,
               false
            )
         == null;
   }

   public static boolean raytraceFeet(Entity entity) {
      return mc.field_71441_e
            .func_147447_a(
               new Vec3d(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + mc.field_71439_g.func_70047_e(), mc.field_71439_g.field_70161_v),
               new Vec3d(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v),
               false,
               true,
               false
            )
         == null;
   }
}
