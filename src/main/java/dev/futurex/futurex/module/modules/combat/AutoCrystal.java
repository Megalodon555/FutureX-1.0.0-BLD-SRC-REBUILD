package dev.futurex.futurex.module.modules.combat;

import dev.futurex.futurex.event.events.packet.PacketReceiveEvent;
import dev.futurex.futurex.event.events.packet.PacketSendEvent;
import dev.futurex.futurex.managers.CrystalManager;
import dev.futurex.futurex.managers.GearManager;
import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.managers.RotationManager;
import dev.futurex.futurex.managers.SwitchManager;
import dev.futurex.futurex.managers.notification.Notification;
import dev.futurex.futurex.managers.notification.NotificationManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.keybind.SubKeybind;
import dev.futurex.futurex.setting.mode.SubMode;
import dev.futurex.futurex.setting.slider.SubSlider;
import dev.futurex.futurex.util.client.MathUtil;
import dev.futurex.futurex.util.combat.EnemyUtil;
import dev.futurex.futurex.util.combat.crystal.Crystal;
import dev.futurex.futurex.util.combat.crystal.CrystalPosition;
import dev.futurex.futurex.util.combat.crystal.CrystalUtil;
import dev.futurex.futurex.util.player.InventoryUtil;
import dev.futurex.futurex.util.player.PlayerUtil;
import dev.futurex.futurex.util.player.rotation.Rotation;
import dev.futurex.futurex.util.player.rotation.RotationPriority;
import dev.futurex.futurex.util.player.rotation.RotationUtil;
import dev.futurex.futurex.util.render.RenderUtil;
import dev.futurex.futurex.util.render.builder.RenderBuilder;
import dev.futurex.futurex.util.world.RaytraceUtil;
import dev.futurex.futurex.util.world.Timer;
import dev.futurex.futurex.util.world.WorldUtil;
import dev.futurex.futurex.util.world.hole.HoleUtil;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.stream.Collectors;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.network.play.client.CPacketUseEntity;
import net.minecraft.network.play.client.CPacketUseEntity.Action;
import net.minecraft.network.play.server.SPacketPlayerPosLook;
import net.minecraft.network.play.server.SPacketSoundEffect;
import net.minecraft.network.play.server.SPacketSpawnObject;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.input.Keyboard;

public class AutoCrystal extends Module {
   public static Checkbox explode = new Checkbox("Break", true);
   public static SubMode breakMode = new SubMode(explode, "Mode", "All", "Smart");
   public static SubMode breakHand = new SubMode(explode, "BreakHand", "OffHand", "MainHand", "Both", "MultiSwing");
   public static SubSlider breakRange = new SubSlider(explode, "Break Range", 0.0, 5.0, 7.0, 1);
   public static SubSlider breakDelay = new SubSlider(explode, "Break Delay", 0.0, 80.0, 200.0, 0);
   public static SubSlider minBreakDamage = new SubSlider(explode, "Break Damage", 0.0, 4.0, 36.0, 0);
   public static SubSlider breakAttempts = new SubSlider(explode, "Attacks", 0.0, 1.0, 5.0, 0);
   public static SubMode sync = new SubMode(explode, "Sync", "None", "Instant", "Attack", "Sound", "Unsafe");
   public static SubCheckbox packetBreak = new SubCheckbox(explode, "Packet Break", true);
   public static SubCheckbox walls = new SubCheckbox(explode, "Through Walls", true);
   public static SubCheckbox inhibit = new SubCheckbox(explode, "Inhibit", true);
   public static SubCheckbox antiWeakness = new SubCheckbox(explode, "Anti-Weakness", false);
   public static Checkbox place = new Checkbox("Place", true);
   public static SubSlider placeRange = new SubSlider(place, "Place Range", 0.0, 5.0, 7.0, 1);
   public static SubSlider enemyRange = new SubSlider(place, "Enemy Range", 0.0, 10.0, 15.0, 1);
   public static SubSlider wallRange = new SubSlider(place, "Walls Range", 0.0, 2.2, 7.0, 1);
   public static SubSlider placeDelay = new SubSlider(place, "Place Delay", 0.0, 0.0, 500.0, 0);
   public static SubSlider randomDelay = new SubSlider(place, "Random Delay", 0.0, 0.0, 200.0, 0);
   public static SubSlider minDamage = new SubSlider(place, "Minimum Damage", 0.0, 7.0, 36.0, 0);
   public static SubSlider maxLocalDamage = new SubSlider(place, "Maximum Local Damage", 0.0, 8.0, 36.0, 0);
   public static SubSlider placeAttempts = new SubSlider(explode, "Attempts", 0.0, 1.0, 5.0, 0);
   public static SubMode autoSwitch = new SubMode(place, "Switch", "None", "Normal", "Packet");
   public static SubSlider switchDelay = new SubSlider(place, "Switch Delay", 0.0, 0.0, 50.0, 0);
   public static SubMode rayTrace = new SubMode(place, "Ray-Trace", "Normal", "Quill-Trace", "None");
   public static SubCheckbox packetPlace = new SubCheckbox(place, "Packet Place", true);
   public static SubCheckbox boundary = new SubCheckbox(place, "Boundaries", false);
   public static SubCheckbox extend = new SubCheckbox(place, "Extension", false);
   public static SubCheckbox standby = new SubCheckbox(place, "Standby", false);
   public static SubCheckbox multiPlace = new SubCheckbox(place, "MultiPlace", false);
   public static Checkbox rotate = new Checkbox("Rotate", true);
   public static SubMode rotateDuring = new SubMode(rotate, "When", "Break", "Place", "Both");
   public static SubMode rotateMode = new SubMode(rotate, "Type", "None", "Packet", "Legit");
   public static SubMode limiter = new SubMode(rotate, "Limiter", "None", "Narrow", "Upcoming");
   public static SubSlider maxAngle = new SubSlider(rotate, "Maximum Angle", 0.0, 180.0, 360.0, 0);
   public static SubSlider minAngle = new SubSlider(rotate, "Minimum Angle", 0.0, 180.0, 360.0, 0);
   public static SubCheckbox accurate = new SubCheckbox(rotate, "Accurate", false);
   public static SubCheckbox randomRotate = new SubCheckbox(rotate, "Random", true);
   public static SubCheckbox outBorder = new SubCheckbox(rotate, "OutBorder", false);
   public static SubCheckbox motion = new SubCheckbox(rotate, "Motion", false);
   public static SubCheckbox visible = new SubCheckbox(rotate, "Frustrum Visible", false);
   public static SubCheckbox rubberband = new SubCheckbox(rotate, "Rubberband", false);
   public static Checkbox pause = new Checkbox("Pause", true);
   public static SubMode pauseMode = new SubMode(pause, "Pause Mode", "Break", "Place", "Both");
   public static SubSlider pauseHealth = new SubSlider(pause, "Pause Health", 0.0, 7.0, 36.0, 0);
   public static SubCheckbox friendProtect = new SubCheckbox(pause, "Friend Protect", false);
   public static SubCheckbox whenMining = new SubCheckbox(pause, "Mining", false);
   public static SubCheckbox whenEating = new SubCheckbox(pause, "Eating", false);
   public static SubCheckbox whenOffline = new SubCheckbox(pause, "Offline", true);
   public static SubCheckbox closePlacements = new SubCheckbox(pause, "Close Placements", false);
   public static Checkbox override = new Checkbox("Override", true);
   public static SubSlider threshold = new SubSlider(override, "Threshold", 0.0, 0.0, 4.0, 0);
   public static SubSlider overrideHealth = new SubSlider(override, "Override Health", 0.0, 16.0, 36.0, 0);
   public static SubCheckbox armorBreaker = new SubCheckbox(override, "Armor Breaker", false);
   public static SubSlider armorScale = new SubSlider(override, "Armor Scale", 0.0, 15.0, 100.0, 0);
   public static SubCheckbox overrideHole = new SubCheckbox(override, "HoleCampers", false);
   public static SubCheckbox aggressive = new SubCheckbox(override, "Aggressive", false);
   public static SubKeybind forceOverride = new SubKeybind(override, "Force Override", 24);
   public static Checkbox calculations = new Checkbox("Calculations", true);
   public static SubMode timing = new SubMode(calculations, "Timing", "Linear", "Synchronous", "Tick");
   public static SubMode tick = new SubMode(calculations, "Tick", "Client", "Server", "Taiwan");
   public static SubMode heuristic = new SubMode(calculations, "Heuristic", "Damage", "MiniMax", "Atomic");
   public static SubSlider offset = new SubSlider(calculations, "Offset", 0.0, 1.0, 1.0, 2);
   public static SubCheckbox serverConfirm = new SubCheckbox(calculations, "Server Confirm", true);
   public static SubCheckbox verifyPlace = new SubCheckbox(calculations, "Verify Placements", false);
   public static Checkbox logic = new Checkbox("Logic", true);
   public static SubMode logicMode = new SubMode(logic, "Crystal Logic", "Break -> Place", "Place -> Break");
   public static SubMode blockCalc = new SubMode(logic, "Block Logic", "Normal", "1.13+");
   public static SubMode enemyLogic = new SubMode(logic, "Enemy Logic", "Closest", "LowestHealth", "LowestArmor");
   public static Checkbox renderCrystal = new Checkbox("Render", true);
   public static ColorPicker colorPicker = new ColorPicker(renderCrystal, "Color Picker", new Color(250, 0, 250, 50));
   public static SubMode renderMode = new SubMode(renderCrystal, "Render Mode", "Fill", "Outline", "Both", "Claw");
   public static SubCheckbox renderDamage = new SubCheckbox(renderCrystal, "Render Damage", true);
   public static Timer breakTimer = new Timer();
   public static Timer placeTimer = new Timer();
   public static EntityPlayer crystalTarget = null;
   public static Rotation crystalRotation = null;
   public static Crystal crystal = null;
   public static CrystalPosition crystalPosition = new CrystalPosition(BlockPos.field_177992_a, 0.0, 0.0);

   public AutoCrystal() {
      super("AutoCrystal", Module.Category.COMBAT, "Automatically places and explodes crystals");
   }

   @Override
   public void setup() {
      this.addSetting(explode);
      this.addSetting(place);
      this.addSetting(rotate);
      this.addSetting(override);
      this.addSetting(pause);
      this.addSetting(calculations);
      this.addSetting(logic);
      this.addSetting(renderCrystal);
   }

   @Override
   public void onEnable() {
      if (!this.nullCheck()) {
         super.onEnable();
         CrystalManager.resetCount();
         CrystalManager.resetLists();
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      CrystalManager.resetCount();
      CrystalManager.resetLists();
   }

   @Override
   public void onUpdate() {
      if (this.nullCheck()) {
         if (whenOffline.getValue()) {
            this.disable();
         }
      } else {
         crystalTarget = WorldUtil.getTarget(enemyRange.getValue(), enemyLogic.getValue());
         if (tick.getValue() == 0) {
            this.autoCrystal();
         }
      }
   }

   @Override
   public void onFastUpdate() {
      if (!this.nullCheck()) {
         if (tick.getValue() == 2) {
            this.autoCrystal();
         }
      }
   }

   @Override
   public void onServerUpdate() {
      if (!this.nullCheck()) {
         if (tick.getValue() == 1) {
            this.autoCrystal();
         }
      }
   }

   public void autoCrystal() {
      switch (logicMode.getValue()) {
         case 0:
            this.breakCrystal();
            this.placeCrystal();
            break;
         case 1:
            this.placeCrystal();
            this.breakCrystal();
      }
   }

   public void breakCrystal() {
      if (!this.handleBreakPause() || pauseMode.getValue() != 0 && pauseMode.getValue() != 2) {
         crystal = new Crystal(
            mc.field_71441_e
               .field_72996_f
               .stream()
                .filter(CrystalUtil::attackCheck)
                .map(EntityEnderCrystal.class::cast)
               .min(Comparator.comparing(crystal -> mc.field_71439_g.func_70032_d(crystal)))
               .orElse(null),
            0.0,
            0.0
         );
         if (crystal.getCrystal() != null && explode.getValue() && crystalTarget != null) {
            if (crystal.getCrystal().func_70032_d(mc.field_71439_g) > breakRange.getValue()) {
               return;
            }

            if (!RaytraceUtil.raytraceEntity(crystal.getCrystal()) && !walls.getValue()) {
               return;
            }

            if (antiWeakness.getValue() && mc.field_71439_g.func_70644_a(MobEffects.field_76437_t)) {
               InventoryUtil.switchToSlot(Items.field_151048_u);
            }

            if (breakTimer.passed(CrystalManager.skipTick ? 200L : (long)breakDelay.getValue(), Timer.Format.System)) {
               if (rotateDuring.getValue() == 0 || rotateDuring.getValue() == 2) {
                  this.handleRotations(true);
               }

               for (int i = 0; i < breakAttempts.getValue(); i++) {
                  CrystalUtil.attackCrystal(crystal.getCrystal(), packetBreak.getValue());
                  CrystalUtil.swingArm(breakHand.getValue());
                  CrystalManager.updateSwings();
               }

               if (sync.getValue() == 1) {
                  crystal.getCrystal().func_70106_y();
               }

               breakTimer.reset();
            }

            if (!serverConfirm.getValue()) {
               CrystalManager.placedCrystals
                  .removeIf(
                     removePosition -> removePosition.getCrystalPosition()
                           .func_185332_f(
                              (int)crystal.getCrystal().field_70165_t, (int)crystal.getCrystal().field_70163_u, (int)crystal.getCrystal().field_70161_v
                           )
                        <= 6.0
                  );
            }
         }
      }
   }

   public void placeCrystal() {
      if (!this.handlePlacePause() || pauseMode.getValue() != 1 && pauseMode.getValue() != 2) {
         List<CrystalPosition> crystalPositions = new ArrayList<>();

         for (BlockPos calculatedPosition : CrystalUtil.crystalBlocks(
            mc.field_71439_g, placeRange.getValue(), extend.getValue(), !multiPlace.getValue(), blockCalc.getValue()
         )) {
            if (!this.handleRaytrace(calculatedPosition)
               && (!verifyPlace.getValue() || !(mc.field_71439_g.func_174818_b(calculatedPosition) > Math.pow(breakRange.getValue(), 2.0)))) {
               double calculatedTargetDamage = CrystalUtil.calculateDamage(
                  calculatedPosition.func_177958_n() + 0.5,
                  calculatedPosition.func_177956_o() + offset.getValue(),
                  calculatedPosition.func_177952_p() + 0.5,
                  crystalTarget
               );
               double calculatedSelfDamage = mc.field_71439_g.field_71075_bZ.field_75098_d
                  ? 0.0
                  : CrystalUtil.calculateDamage(
                     calculatedPosition.func_177958_n() + 0.5,
                     calculatedPosition.func_177956_o() + offset.getValue(),
                     calculatedPosition.func_177952_p() + 0.5,
                     mc.field_71439_g
                  );
               if (!(calculatedTargetDamage < (this.handleMinDamage(calculatedPosition) ? 2.0 : minDamage.getValue()))
                  && !(calculatedSelfDamage > maxLocalDamage.getValue())) {
                  crystalPositions.add(new CrystalPosition(calculatedPosition, calculatedTargetDamage, calculatedSelfDamage));
               }
            }
         }

         CrystalPosition tempPosition = crystalPositions.stream()
            .max(Comparator.comparing(idealCrystalPosition -> CrystalUtil.getHeuristic(idealCrystalPosition, heuristic.getValue())))
            .orElse(null);
         if (tempPosition == null) {
            crystalTarget = null;
            crystalPosition = null;
            crystalRotation.restoreRotation();
         } else {
            crystalPosition = tempPosition;
            switch (autoSwitch.getValue()) {
               case 1:
                  InventoryUtil.switchToSlot(Items.field_185158_cP);
                  break;
               case 2:
                  InventoryUtil.switchToSlotGhost(Items.field_185158_cP);
            }

            if (this.handleDelay()
               && place.getValue()
               && InventoryUtil.getHeldItem(Items.field_185158_cP)
               && crystalPosition.getCrystalPosition() != BlockPos.field_177992_a) {
               if (rotateDuring.getValue() == 1 || rotateDuring.getValue() == 2) {
                  this.handleRotations(false);
               }

               for (int i = 0; i < placeAttempts.getValue(); i++) {
                  CrystalUtil.placeCrystal(
                     crystalPosition.getCrystalPosition(),
                     CrystalUtil.getEnumFacing(boundary.getValue(), crystalPosition.getCrystalPosition()),
                     packetPlace.getValue()
                  );
                  CrystalManager.updatePlacements();
               }

               placeTimer.reset();
            }

            if (timing.getValue() == 1) {
               for (Entity crystal : mc.field_71441_e.field_72996_f.stream().filter(CrystalUtil::attackCheck).collect(Collectors.toList())) {
                  if (crystalPosition.getCrystalPosition().func_185332_f((int)crystal.field_70165_t, (int)crystal.field_70163_u, (int)crystal.field_70161_v)
                     < 2.0) {
                     CrystalUtil.attackCrystal((EntityEnderCrystal)crystal, packetBreak.getValue());
                     CrystalUtil.swingArm(breakHand.getValue());
                     CrystalManager.updateSwings();
                  }
               }
            }
         }
      }
   }

   public boolean handleDelay() {
      Random random = new Random();
      return standby.getValue()
         ? CrystalManager.cleared
         : placeTimer.passed((long)(placeDelay.getValue() + random.nextInt((int)randomDelay.getValue() + 1)), Timer.Format.System);
   }

   public boolean handleBreakPause() {
      if ((!ModuleManager.getModuleByName("Surround").isEnabled() || Surround.hasPlaced)
         && (!ModuleManager.getModuleByName("AutoTrap").isEnabled() || AutoTrap.hasPlaced)
         && (!ModuleManager.getModuleByName("SelfTrap").isEnabled() || SelfTrap.hasPlaced)
         && (!ModuleManager.getModuleByName("HoleFill").isEnabled() || !HoleFill.processing)) {
         if (crystalTarget == null) {
            return true;
         } else {
            if (friendProtect.getValue()) {
               for (EntityPlayer friend : Objects.requireNonNull(WorldUtil.getNearbyFriends(placeRange.getValue()))) {
                  if (EnemyUtil.getHealth(friend)
                        - CrystalUtil.calculateDamage(
                           crystal.crystal.field_70165_t + 0.5, crystal.crystal.field_70163_u + 1.0, crystal.crystal.field_70161_v + 0.5, friend
                        )
                     <= pauseHealth.getValue()) {
                     return true;
                  }
               }
            } else {
               if (PlayerUtil.getHealth() < pauseHealth.getValue()) {
                  return true;
               }

               if (PlayerUtil.isEating() && whenEating.getValue() || PlayerUtil.isMining() && whenMining.getValue()) {
                  return true;
               }

               if (closePlacements.getValue() && mc.field_71439_g.func_70032_d(crystal.crystal) < 1.5) {
                  return true;
               }

               if (!SwitchManager.switchReady((int)switchDelay.getValue())) {
                  return true;
               }

               if (CrystalManager.swings > 50 && inhibit.getValue()) {
                  CrystalManager.updateTicks(true);
                  NotificationManager.addNotification(new Notification("AutoCrystal Frozen! Pausing for 1 tick!", Notification.Type.Warning));
                  crystal = null;
                  if (sync.getValue() == 4) {
                     crystal.getCrystal().func_70106_y();
                  }

                  return false;
               }
            }

            return false;
         }
      } else {
         return true;
      }
   }

   public boolean handlePlacePause() {
      if ((!ModuleManager.getModuleByName("Surround").isEnabled() || Surround.hasPlaced)
         && (!ModuleManager.getModuleByName("AutoTrap").isEnabled() || AutoTrap.hasPlaced)
         && (!ModuleManager.getModuleByName("SelfTrap").isEnabled() || SelfTrap.hasPlaced)
         && (!ModuleManager.getModuleByName("HoleFill").isEnabled() || !HoleFill.processing)) {
         if (crystalTarget == null) {
            return true;
         } else if (friendProtect.getValue()) {
            for (EntityPlayer friend : Objects.requireNonNull(WorldUtil.getNearbyFriends(placeRange.getValue()))) {
               if (EnemyUtil.getHealth(friend)
                     - CrystalUtil.calculateDamage(
                        crystalPosition.getCrystalPosition().field_177962_a + 0.5,
                        crystalPosition.getCrystalPosition().field_177960_b + offset.getValue(),
                        crystalPosition.getCrystalPosition().field_177961_c + 0.5,
                        friend
                     )
                  <= pauseHealth.getValue()) {
                  return true;
               }
            }

            return false;
         } else {
            return PlayerUtil.getHealth() < pauseHealth.getValue()
               ? true
               : PlayerUtil.isEating() && whenEating.getValue() || PlayerUtil.isMining() && whenMining.getValue();
         }
      } else {
         return true;
      }
   }

   public boolean handleRaytrace(BlockPos calculatedPosition) {
      if (mc.field_71439_g.func_174818_b(calculatedPosition) > Math.pow(wallRange.getValue(), 2.0)) {
         switch (rayTrace.getValue()) {
            case 0:
               return !RaytraceUtil.raytraceBlock(calculatedPosition, offset.getValue());
            case 1:
               return !RaytraceUtil.raytraceQuill(calculatedPosition, offset.getValue());
            case 2:
               return true;
         }
      }

      return false;
   }

   public boolean handleMinDamage(BlockPos calculatedPosition) {
      if ((
            GearManager.lastTickPop && aggressive.getValue()
               || CrystalUtil.calculateDamage(
                        calculatedPosition.field_177962_a + 0.5,
                        calculatedPosition.field_177960_b + offset.getValue(),
                        calculatedPosition.field_177961_c + 0.5,
                        crystalTarget
                     )
                     * threshold.getValue()
                  > EnemyUtil.getHealth(crystalTarget)
         )
         && threshold.getValue() != 0.0) {
         return true;
      } else if (crystalTarget != null && HoleUtil.isInHole(crystalTarget)) {
         if (EnemyUtil.getHealth(crystalTarget) < overrideHealth.getValue()) {
            return true;
         } else if (EnemyUtil.getArmor(crystalTarget, armorBreaker.getValue(), armorScale.getValue())) {
            return true;
         } else {
            return overrideHole.getValue() ? true : Keyboard.isKeyDown(forceOverride.getKey());
         }
      } else {
         return false;
      }
   }

   public void handleRotations(boolean target) {
      if (crystalTarget != null && crystalPosition.getCrystalPosition() != null && crystal.getCrystal() != null) {
         switch (rotateMode.getValue()) {
            case 0:
               crystalRotation = new Rotation(0.0F, 0.0F, Rotation.RotationMode.None, RotationPriority.Lowest);
               break;
            case 1:
               crystalRotation = new Rotation(
                  (target
                     ? (
                        accurate.getValue()
                           ? RotationUtil.searchCenter(
                                 crystal.getCrystal().field_70121_D, outBorder.getValue(), randomRotate.getValue(), motion.getValue(), visible.getValue()
                              )
                              .getRotation()
                           : RotationUtil.getAngles(crystal.getCrystal())
                     )
                     : (
                        accurate.getValue()
                           ? RotationUtil.searchCenter(crystalPosition.getCrystalPosition()).getRotation()
                           : RotationUtil.getPositionAngles(crystalPosition.getCrystalPosition())
                     ))[0],
                  (target
                     ? (
                        accurate.getValue()
                           ? RotationUtil.searchCenter(
                                 crystal.getCrystal().field_70121_D, outBorder.getValue(), randomRotate.getValue(), motion.getValue(), visible.getValue()
                              )
                              .getRotation()
                           : RotationUtil.getAngles(crystal.getCrystal())
                     )
                     : (
                        accurate.getValue()
                           ? RotationUtil.searchCenter(crystalPosition.getCrystalPosition()).getRotation()
                           : RotationUtil.getPositionAngles(crystalPosition.getCrystalPosition())
                     ))[1],
                  Rotation.RotationMode.Packet,
                  RotationPriority.Highest
               );
               break;
            case 2:
               crystalRotation = new Rotation(
                  (target
                     ? (
                        accurate.getValue()
                           ? RotationUtil.searchCenter(
                                 crystal.getCrystal().field_70121_D, outBorder.getValue(), randomRotate.getValue(), motion.getValue(), visible.getValue()
                              )
                              .getRotation()
                           : RotationUtil.getAngles(crystal.getCrystal())
                     )
                     : (
                        accurate.getValue()
                           ? RotationUtil.searchCenter(crystalPosition.getCrystalPosition()).getRotation()
                           : RotationUtil.getPositionAngles(crystalPosition.getCrystalPosition())
                     ))[0],
                  (target
                     ? (
                        accurate.getValue()
                           ? RotationUtil.searchCenter(
                                 crystal.getCrystal().field_70121_D, outBorder.getValue(), randomRotate.getValue(), motion.getValue(), visible.getValue()
                              )
                              .getRotation()
                           : RotationUtil.getAngles(crystal.getCrystal())
                     )
                     : (
                        accurate.getValue()
                           ? RotationUtil.searchCenter(crystalPosition.getCrystalPosition()).getRotation()
                           : RotationUtil.getPositionAngles(crystalPosition.getCrystalPosition())
                     ))[1],
                  Rotation.RotationMode.Legit,
                  RotationPriority.Highest
               );
         }
      }

      if (limiter.getValue() != 0) {
         crystalRotation = RotationUtil.rotationStep(
            RotationManager.serverRotation,
            crystalRotation,
            (float)((randomRotate.getValue() ? Math.random() : 1.0) * (maxAngle.getValue() - minAngle.getValue()) + minAngle.getValue()),
            limiter.getValue()
         );
      }

      RotationManager.rotationQueue.add(crystalRotation);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent eventRender) {
      try {
         if (renderCrystal.getValue()
            && crystalPosition.getCrystalPosition() != BlockPos.field_177992_a
            && crystalPosition != null
            && crystalPosition.getCrystalPosition() != null
            && crystalTarget != null) {
            switch (renderMode.getValue()) {
               case 0:
                  RenderUtil.drawBoxBlockPos(crystalPosition.getCrystalPosition(), 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Fill);
                  break;
               case 1:
                  RenderUtil.drawBoxBlockPos(crystalPosition.getCrystalPosition(), 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Outline);
                  break;
               case 2:
                  RenderUtil.drawBoxBlockPos(crystalPosition.getCrystalPosition(), 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Both);
                  break;
               case 3:
                  RenderUtil.drawBoxBlockPos(crystalPosition.getCrystalPosition(), 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Claw);
            }

            if (renderDamage.getValue()) {
               RenderUtil.drawNametagFromBlockPos(
                  crystalPosition.getCrystalPosition(), 0.5F, String.valueOf(MathUtil.roundAvoid(crystalPosition.getTargetDamage() / 2.16667, 1))
               );
            }
         }
      } catch (Exception var3) {
      }
   }

   @SubscribeEvent(
      priority = EventPriority.HIGHEST
   )
   public void onPacketReceive(PacketReceiveEvent event) {
      if (event.getPacket() instanceof SPacketSoundEffect
         && ((SPacketSoundEffect)event.getPacket()).func_186977_b() == SoundCategory.BLOCKS
         && ((SPacketSoundEffect)event.getPacket()).func_186978_a() == SoundEvents.field_187539_bB) {
         for (Entity crystal : mc.field_71441_e.field_72996_f) {
            if (crystal instanceof EntityEnderCrystal
               && crystal.func_70011_f(
                     ((SPacketSoundEffect)event.getPacket()).field_149217_b,
                     ((SPacketSoundEffect)event.getPacket()).field_149218_c,
                     ((SPacketSoundEffect)event.getPacket()).field_149215_d
                  )
                  <= 6.0) {
               if (sync.getValue() == 3) {
                  crystal.func_70106_y();
               }

               if (serverConfirm.getValue()) {
                  CrystalManager.placedCrystals
                     .removeIf(
                        calculatedPosition -> calculatedPosition.getCrystalPosition()
                              .func_185332_f(
                                 (int)((SPacketSoundEffect)event.getPacket()).func_149207_d(),
                                 (int)((SPacketSoundEffect)event.getPacket()).func_149211_e(),
                                 (int)((SPacketSoundEffect)event.getPacket()).func_149210_f()
                              )
                           <= 6.0
                     );
               }
            }
         }
      }

      if (event.getPacket() instanceof SPacketSpawnObject
         && ((SPacketSpawnObject)event.getPacket()).func_148993_l() == 51
         && timing.getValue() == 0
         && explode.getValue()) {
         if (mc.field_71439_g
               .func_70011_f(
                  ((SPacketSpawnObject)event.getPacket()).func_186880_c(),
                  ((SPacketSpawnObject)event.getPacket()).func_186882_d(),
                  ((SPacketSpawnObject)event.getPacket()).func_186881_e()
               )
            > breakRange.getValue()) {
            return;
         }

         CrystalUtil.attackCrystal(((SPacketSpawnObject)event.getPacket()).func_149001_c());
      }

      if (event.getPacket() instanceof SPacketPlayerPosLook && rubberband.getValue()) {
         NotificationManager.addNotification(new Notification("Rubberband detected! Reset Rotations!", Notification.Type.Warning));
         crystalRotation.restoreRotation();
      }
   }

   @SubscribeEvent(
      priority = EventPriority.HIGHEST
   )
   public void onPacketSend(PacketSendEvent event) {
      if (event.getPacket() instanceof CPacketUseEntity
         && ((CPacketUseEntity)event.getPacket()).func_149565_c() == Action.ATTACK
         && ((CPacketUseEntity)event.getPacket()).func_149564_a(mc.field_71441_e) instanceof EntityEnderCrystal
         && sync.getValue() == 2) {
         Objects.requireNonNull(((CPacketUseEntity)event.getPacket()).func_149564_a(mc.field_71441_e)).func_70106_y();
      }
   }

   @Override
   public String getHUDData() {
      return crystalTarget != null ? " " + crystalTarget.func_70005_c_() : " None";
   }
}
