package dev.futurex.futurex.command.commands;

import dev.futurex.futurex.command.Command;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.util.client.MessageUtil;

public class VClip extends Command implements MixinInterface {
   public VClip() {
      super("vclip", "[height]", "Teleports you in the vertical direction");
   }

   @Override
   public void onCommand(String[] args) {
      if (args.length > 1) {
         (mc.field_71439_g.func_184218_aH() ? mc.field_71439_g.func_184187_bx() : mc.field_71439_g)
            .func_70107_b(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + Double.parseDouble(args[1]), mc.field_71439_g.field_70161_v);
         MessageUtil.addOutput("Teleported you " + args[1] + " blocks in the vertical direction!");
      } else {
         MessageUtil.usageException(this.getUsage(), this.getUsageException());
      }
   }
}
