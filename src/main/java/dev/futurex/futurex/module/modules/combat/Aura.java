package dev.futurex.futurex.module.modules.combat;

import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.managers.RotationManager;
import dev.futurex.futurex.managers.social.friend.FriendManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.setting.slider.SubSlider;
import dev.futurex.futurex.util.player.InventoryUtil;
import dev.futurex.futurex.util.player.PlayerUtil;
import dev.futurex.futurex.util.player.rotation.Rotation;
import dev.futurex.futurex.util.player.rotation.RotationPriority;
import dev.futurex.futurex.util.player.rotation.RotationUtil;
import dev.futurex.futurex.util.world.RaytraceUtil;
import dev.futurex.futurex.util.world.Timer;
import dev.futurex.futurex.util.world.WorldUtil;
import dev.futurex.futurex.util.world.hole.HoleUtil;
import net.minecraft.entity.Entity;
import net.minecraft.init.Items;
import net.minecraft.inventory.ClickType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemEndCrystal;
import net.minecraft.item.ItemSword;

public class Aura extends Module {
   public static Mode mode = new Mode("Mode", "Closest", "LowestHealth", "LowestArmor");
   public static Checkbox players = new Checkbox("Players", true);
   public static Checkbox animals = new Checkbox("Animals", true);
   public static Checkbox mobs = new Checkbox("Mobs", true);
   public static Checkbox projectiles = new Checkbox("Projectiles", true);
   public static Checkbox delay = new Checkbox("Delay", true);
   public static SubCheckbox cooldown = new SubCheckbox(delay, "Cooldown", true);
   public static SubCheckbox useTicks = new SubCheckbox(delay, "Use Ticks", true);
   public static SubSlider tickDelay = new SubSlider(delay, "Tick Delay", 0.0, 10.0, 20.0, 1);
   public static SubCheckbox sync = new SubCheckbox(delay, "TPS Sync", false);
   public static Checkbox useTimer = new Checkbox("Use Timer", false);
   public static SubSlider timerTicks = new SubSlider(useTimer, "Timer Speed", 0.1, 1.2, 2.0, 2);
   public static Mode weaponCheck = new Mode("Weapon", "Swing", "Damage");
   public static SubCheckbox autoSwitch = new SubCheckbox(weaponCheck, "Auto Switch", true);
   public static SubCheckbox swordOnly = new SubCheckbox(weaponCheck, "Sword Only", true);
   public static SubCheckbox thirtyTwoKOnly = new SubCheckbox(weaponCheck, "32K Only", false);
   public static Checkbox raytrace = new Checkbox("Ray-Trace", false);
   public static Checkbox pause = new Checkbox("Pause", true);
   public static SubCheckbox crystalPause = new SubCheckbox(pause, "When Crystalling", false);
   public static SubCheckbox holePause = new SubCheckbox(pause, "When not in Hole", false);
   public static SubCheckbox eatPause = new SubCheckbox(pause, "When Eating", false);
   public static Mode rotate = new Mode("Rotate", "Packet", "Legit", "None");
   public static Slider range = new Slider("Range", 0.0, 6.0, 10.0, 0);
   public static Checkbox packet = new Checkbox("Packet Swing", true);
   public static Checkbox teleport = new Checkbox("Teleport", false);
   public static Checkbox armorMelt = new Checkbox("Armor Melt", false);
   Timer syncTimer = new Timer();
   Entity currentTarget;
   Rotation auraRotation = null;

   public Aura() {
      super("Aura", Module.Category.COMBAT, "Attacks entities");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(players);
      this.addSetting(mobs);
      this.addSetting(animals);
      this.addSetting(projectiles);
      this.addSetting(delay);
      this.addSetting(useTimer);
      this.addSetting(weaponCheck);
      this.addSetting(raytrace);
      this.addSetting(pause);
      this.addSetting(rotate);
      this.addSetting(range);
      this.addSetting(packet);
      this.addSetting(teleport);
      this.addSetting(armorMelt);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (useTimer.getValue()) {
            mc.field_71428_T.field_194149_e = (float)(50.0 / timerTicks.getValue());
         }

         this.currentTarget = WorldUtil.getTarget(range.getValue(), mode.getValue());
         if (teleport.getValue()) {
            mc.field_71439_g.func_70107_b(this.currentTarget.field_70165_t, this.currentTarget.field_70163_u, this.currentTarget.field_70161_v);
         }

         if (autoSwitch.getValue()) {
            InventoryUtil.switchToSlot(this.getItem());
         }

         if (!InventoryUtil.getHeldItem(Items.field_151048_u)) {
            this.auraRotation.restoreRotation();
         }

         if (this.currentTarget != null && !FriendManager.isFriend(this.currentTarget.func_70005_c_()) && FriendManager.isFriendModuleEnabled()) {
            switch (rotate.getValue()) {
               case 0:
                  this.auraRotation = new Rotation(
                     RotationUtil.getAngles(this.currentTarget)[0],
                     RotationUtil.getAngles(this.currentTarget)[1],
                     Rotation.RotationMode.Packet,
                     RotationPriority.High
                  );
                  break;
               case 1:
                  this.auraRotation = new Rotation(
                     RotationUtil.getAngles(this.currentTarget)[0],
                     RotationUtil.getAngles(this.currentTarget)[1],
                     Rotation.RotationMode.Legit,
                     RotationPriority.High
                  );
            }

            RotationManager.rotationQueue.add(this.auraRotation);
         }

         this.killAura();
      }
   }

   public void killAura() {
      if (!swordOnly.getValue() || mc.field_71439_g.func_184614_ca().func_77973_b() instanceof ItemSword) {
         if (!raytrace.getValue() || RaytraceUtil.raytraceEntity(this.currentTarget) || RaytraceUtil.raytraceFeet(this.currentTarget)) {
            if (!crystalPause.getValue()
               || !ModuleManager.getModuleByName("AutoCrystal").isEnabled() && !(mc.field_71439_g.func_184614_ca().func_77973_b() instanceof ItemEndCrystal)) {
               if (!PlayerUtil.isEating() || !eatPause.getValue()) {
                  if (!holePause.getValue() || HoleUtil.isInHole(mc.field_71439_g)) {
                     if (!thirtyTwoKOnly.getValue() || InventoryUtil.Is32k(mc.field_71439_g.func_184614_ca())) {
                        if (!FriendManager.isFriend(this.currentTarget.func_70005_c_()) || !FriendManager.isFriendModuleEnabled()) {
                           if (this.currentTarget != null) {
                              mc.field_71428_T.field_194149_e = 41.666664F;
                              this.attackEntity(this.currentTarget);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void attackEntity(Entity target) {
      if (useTicks.getValue() && !sync.getValue() && this.syncTimer.passed((long)tickDelay.getValue(), Timer.Format.Ticks)) {
         PlayerUtil.attackEntity(target, packet.getValue(), cooldown.getValue(), sync.getValue());
      } else if (armorMelt.getValue()) {
         mc.field_71442_b
            .func_187098_a(mc.field_71439_g.field_71069_bz.field_75152_c, 9, mc.field_71439_g.field_71071_by.field_70461_c, ClickType.SWAP, mc.field_71439_g);
         PlayerUtil.attackEntity(target, packet.getValue(), cooldown.getValue(), sync.getValue());
         mc.field_71442_b
            .func_187098_a(mc.field_71439_g.field_71069_bz.field_75152_c, 9, mc.field_71439_g.field_71071_by.field_70461_c, ClickType.SWAP, mc.field_71439_g);
         PlayerUtil.attackEntity(target, packet.getValue(), cooldown.getValue(), sync.getValue());
      } else {
         PlayerUtil.attackEntity(target, packet.getValue(), cooldown.getValue(), sync.getValue());
      }
   }

   public Item getItem() {
      return weaponCheck.getValue() == 0 ? Items.field_151048_u : Items.field_151056_x;
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
