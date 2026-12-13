package dev.futurex.futurex.module.modules.misc;

import dev.futurex.futurex.module.Module;
import net.minecraft.entity.player.EnumPlayerModelParts;

public class SkinBlinker extends Module {
   static EnumPlayerModelParts[] PARTS_HORIZONTAL = new EnumPlayerModelParts[]{
      EnumPlayerModelParts.LEFT_SLEEVE,
      EnumPlayerModelParts.JACKET,
      EnumPlayerModelParts.HAT,
      EnumPlayerModelParts.LEFT_PANTS_LEG,
      EnumPlayerModelParts.RIGHT_PANTS_LEG,
      EnumPlayerModelParts.RIGHT_SLEEVE
   };

   public SkinBlinker() {
      super("SkinBlinker", Module.Category.MISC, "Switches skin model parts");
   }

   @Override
   public void onUpdate() {
      int delay = mc.field_71439_g.field_70173_aa % (PARTS_HORIZONTAL.length * 2);
      boolean renderLayer = false;
      if (delay >= PARTS_HORIZONTAL.length) {
         renderLayer = true;
         delay -= PARTS_HORIZONTAL.length;
      }

      mc.field_71474_y.func_178878_a(PARTS_HORIZONTAL[delay], renderLayer);
   }
}
