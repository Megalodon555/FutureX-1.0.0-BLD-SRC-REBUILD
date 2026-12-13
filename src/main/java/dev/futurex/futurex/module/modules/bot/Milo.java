package dev.futurex.futurex.module.modules.bot;

import baritone.api.BaritoneAPI;
import baritone.api.pathing.goals.GoalBlock;
import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.module.modules.combat.Aura;
import dev.futurex.futurex.util.player.PlayerUtil;
import dev.futurex.futurex.util.world.BlockUtil;
import dev.futurex.futurex.util.world.WorldUtil;
import dev.futurex.futurex.util.world.hole.HoleUtil;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemSword;
import net.minecraft.util.math.BlockPos;

public class Milo extends Module {
   private boolean lookingForHoles = true;
   EntityPlayer targetPlayer;

   public Milo() {
      super("Milo", Module.Category.BOT, "A bot made for anarchy, named after my dog");
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         this.targetPlayer = WorldUtil.getClosestPlayer(20.0);
         if (this.playerCheck()) {
            this.baritoneIntoHole();
            this.autoTrapTarget();
            this.swordFagTarget();
         }
      }
   }

   private void swordFagTarget() {
      if (mc.field_71439_g.func_70032_d(this.targetPlayer) < Aura.range.getValue() && this.targetPlayer.func_184614_ca().func_77973_b() instanceof ItemSword) {
         ModuleManager.getModuleByName("Aura").enable();
      }

      if (mc.field_71439_g.func_70032_d(this.targetPlayer) < Aura.range.getValue() || this.targetPlayer.func_184614_ca().func_77973_b() instanceof ItemSword) {
         ModuleManager.getModuleByName("Aura").disable();
      }
   }

   private void autoTrapTarget() {
      if (mc.field_71439_g.func_70032_d(this.targetPlayer) < 1.0F) {
         ModuleManager.getModuleByName("AutoTrap").enable();
         this.lookingForHoles = true;
      }

      if (this.targetPlayer.func_184614_ca().func_77973_b() instanceof ItemSword && PlayerUtil.getHealth() <= 16.0) {
         ModuleManager.getModuleByName("AutoTrap").enable();
         this.lookingForHoles = true;
      }
   }

   private void baritoneIntoHole() {
      if (HoleUtil.isInHole(mc.field_71439_g)) {
         this.lookingForHoles = false;
      } else {
         BlockPos goalPos = this.getHoles().stream().min(Comparator.comparing(c -> mc.field_71439_g.func_174818_b(c))).orElse(null);
         if (goalPos != null && this.lookingForHoles) {
            GoalBlock goal = new GoalBlock(goalPos.func_177958_n(), goalPos.func_177956_o(), goalPos.func_177952_p());
            BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath(goal);
         }

         if (!this.lookingForHoles) {
            BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess().setGoal(null);
         }
      }
   }

   private List<BlockPos> getHoles() {
      return BlockUtil.getNearbyBlocks(mc.field_71439_g, 20.0, false).stream().filter(HoleUtil::isHole).collect(Collectors.toList());
   }

   public boolean playerCheck() {
      return this.targetPlayer != null && !this.targetPlayer.func_184582_a(EntityEquipmentSlot.CHEST).func_77973_b().equals(Items.field_190931_a);
   }
}
