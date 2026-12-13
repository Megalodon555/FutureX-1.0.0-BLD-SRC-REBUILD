package dev.futurex.futurex.mixin;

import net.minecraft.client.Minecraft;

public interface MixinInterface {
   Minecraft mc = Minecraft.func_71410_x();
   boolean nullCheck = mc.field_71439_g == null || mc.field_71441_e == null;
}
