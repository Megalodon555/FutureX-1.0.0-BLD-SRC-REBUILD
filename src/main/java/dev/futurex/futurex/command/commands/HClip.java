package dev.futurex.futurex.command.commands;

import dev.futurex.futurex.command.Command;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.util.client.MessageUtil;
import dev.futurex.futurex.util.player.rotation.RotationUtil;
import net.minecraft.util.math.Vec3d;

public class HClip extends Command implements MixinInterface {
   public HClip() {
      super("hclip", "[distance]", "Teleports you in the horizontal direction");
   }

   @Override
   public void onCommand(String[] args) {
      Vec3d direction = new Vec3d(
         Math.cos(RotationUtil.degToRad(mc.field_71439_g.field_70177_z + 90.0F)), 0.0, Math.sin(RotationUtil.degToRad(mc.field_71439_g.field_70177_z + 90.0F))
      );
      if (args.length > 0) {
         (mc.field_71439_g.func_184218_aH() ? mc.field_71439_g.func_184187_bx() : mc.field_71439_g)
            .func_70107_b(
               mc.field_71439_g.field_70165_t + direction.field_72450_a * Double.parseDouble(args[1]),
               mc.field_71439_g.field_70163_u,
               mc.field_71439_g.field_70161_v + direction.field_72449_c * Double.valueOf(args[1])
            );
         MessageUtil.addOutput("Teleported you " + args[1] + " blocks in the horizontal direction!");
      } else {
         MessageUtil.usageException(this.getUsage(), this.getUsageException());
      }
   }
}
