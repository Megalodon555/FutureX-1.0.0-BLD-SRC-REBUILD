package dev.futurex.futurex.module.modules.render.esp.modes;

import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.module.modules.render.ESP;
import dev.futurex.futurex.module.modules.render.esp.ESPMode;
import dev.futurex.futurex.util.world.EntityUtil;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.player.EntityPlayer;

public class Glow extends ESPMode {
   public Glow() {
      this.isRender = true;
   }

   @Override
   public void drawESP() {
      for (Entity entitylivingbaseIn : mc.field_71441_e.field_72996_f) {
         if (entitylivingbaseIn instanceof EntityPlayer && !(entitylivingbaseIn instanceof EntityPlayerSP) && ESP.players.getValue()
            || EntityUtil.isPassive(entitylivingbaseIn) && ESP.animals.getValue()
            || EntityUtil.isHostileMob(entitylivingbaseIn) && ESP.mobs.getValue()
            || EntityUtil.isVehicle(entitylivingbaseIn) && ESP.vehicles.getValue()
            || entitylivingbaseIn instanceof EntityEnderCrystal && ESP.crystals.getValue()) {
            entitylivingbaseIn.func_184195_f(true);
         }

         if (ESP.mode.getValue() != 1) {
            entitylivingbaseIn.func_184195_f(false);
         }

         if (!ModuleManager.getModuleByName("ESP").isEnabled()) {
            entitylivingbaseIn.func_184195_f(false);
         }
      }
   }
}
