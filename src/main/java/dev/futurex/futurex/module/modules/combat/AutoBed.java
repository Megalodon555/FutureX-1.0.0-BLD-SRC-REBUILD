package dev.futurex.futurex.module.modules.combat;

import dev.futurex.futurex.managers.RotationManager;
import dev.futurex.futurex.managers.notification.Notification;
import dev.futurex.futurex.managers.notification.NotificationManager;
import dev.futurex.futurex.managers.social.friend.FriendManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.mode.SubMode;
import dev.futurex.futurex.setting.slider.SubSlider;
import dev.futurex.futurex.util.combat.BedUtil;
import dev.futurex.futurex.util.combat.EnemyUtil;
import dev.futurex.futurex.util.player.InventoryUtil;
import dev.futurex.futurex.util.player.PlayerUtil;
import dev.futurex.futurex.util.player.rotation.Rotation;
import dev.futurex.futurex.util.player.rotation.RotationPriority;
import dev.futurex.futurex.util.player.rotation.RotationUtil;
import dev.futurex.futurex.util.render.RenderUtil;
import dev.futurex.futurex.util.render.builder.RenderBuilder;
import dev.futurex.futurex.util.world.Timer;
import dev.futurex.futurex.util.world.WorldUtil;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemBed;
import net.minecraft.tileentity.TileEntityBed;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class AutoBed extends Module {
   public static Checkbox explode = new Checkbox("Break", true);
   public static SubSlider breakDelay = new SubSlider(explode, "Break Delay", 0.0, 20.0, 60.0, 0);
   public static SubSlider breakRange = new SubSlider(explode, "Break Range", 0.0, 5.0, 7.0, 1);
   public static SubCheckbox unload = new SubCheckbox(explode, "Unload Bed", false);
   public static SubMode rotate = new SubMode(explode, "Rotate", "Packet", "Legit", "None");
   public static Checkbox place = new Checkbox("Place", true);
   public static SubMode placeTimerMode = new SubMode(place, "Delay Mode", "Custom", "Ticks");
   public static SubSlider placeTickDelay = new SubSlider(place, "Tick Delay", 0.0, 3.0, 50.0, 0);
   public static SubSlider placeDelay = new SubSlider(place, "Place Delay", 0.0, 1000.0, 2000.0, 0);
   public static SubSlider placeRange = new SubSlider(place, "Place Range", 0.0, 5.0, 7.0, 1);
   public static SubSlider enemyRange = new SubSlider(place, "Enemy Range", 0.0, 5.0, 15.0, 1);
   public static SubCheckbox autoSwitch = new SubCheckbox(place, "Auto-Switch", false);
   public static SubCheckbox spoofAngles = new SubCheckbox(place, "Spoof Angles", true);
   public static Checkbox pause = new Checkbox("Pause", true);
   public static SubSlider pauseHealth = new SubSlider(pause, "Pause Health", 0.0, 7.0, 36.0, 0);
   public static SubCheckbox whenOverworld = new SubCheckbox(pause, "Nether Check", true);
   public static Checkbox logic = new Checkbox("Logic", true);
   public static SubMode logicMode = new SubMode(logic, "Logic", "Break -> Place", "Place -> Break");
   public static Checkbox renderBed = new Checkbox("Render", true);
   public static ColorPicker colorPicker = new ColorPicker(renderBed, "Color Picker", new Color(250, 0, 250, 50));
   Timer breakTimer = new Timer();
   Timer placeTimer = new Timer();
   Entity currentTarget = null;
   Rotation bedRotation = null;
   BlockPos currentBlock = null;
   double diffXZ;
   float rotVar;
   boolean nowTop = false;

   public AutoBed() {
      super("AutoBed", Module.Category.COMBAT, "Automatically places and explodes beds");
   }

   @Override
   public void setup() {
      this.addSetting(explode);
      this.addSetting(place);
      this.addSetting(pause);
      this.addSetting(logic);
      this.addSetting(renderBed);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (mc.field_71439_g.field_71093_bK == 0 & whenOverworld.getValue()) {
            NotificationManager.addNotification(new Notification("You are not in the nether!", Notification.Type.Warning));
         } else {
            this.currentTarget = WorldUtil.getClosestPlayer(enemyRange.getValue());
            this.diffXZ = mc.field_71439_g.func_174791_d().func_72438_d(this.currentTarget.func_174791_d());
            if (!InventoryUtil.getHeldItem(Items.field_151104_aV)) {
               this.bedRotation.restoreRotation();
            }

            if (this.currentTarget != null && !FriendManager.isFriend(this.currentTarget.func_70005_c_()) && FriendManager.isFriendModuleEnabled()) {
               switch (rotate.getValue()) {
                  case 0:
                     this.bedRotation = new Rotation(
                        RotationUtil.getAngles(this.currentTarget)[0],
                        RotationUtil.getAngles(this.currentTarget)[1],
                        Rotation.RotationMode.Packet,
                        RotationPriority.Highest
                     );
                     break;
                  case 1:
                     this.bedRotation = new Rotation(
                        RotationUtil.getAngles(this.currentTarget)[0],
                        RotationUtil.getAngles(this.currentTarget)[1],
                        Rotation.RotationMode.Legit,
                        RotationPriority.Highest
                     );
               }

               RotationManager.rotationQueue.add(this.bedRotation);
            }

            switch (logicMode.getValue()) {
               case 0:
                  this.breakBed();
                  this.placeBed();
                  break;
               case 1:
                  this.placeBed();
                  this.breakBed();
            }
         }
      }
   }

   public void breakBed() {
      TileEntityBed bed = mc.field_71441_e
         .field_147482_g
         .stream()
          .filter(e -> e instanceof TileEntityBed)
          .map(TileEntityBed.class::cast)
         .filter(
            e -> mc.field_71439_g.func_70011_f(e.func_174877_v().func_177958_n(), e.func_174877_v().func_177956_o(), e.func_174877_v().func_177952_p())
               <= breakRange.getValue()
         )
         .min(
            Comparator.comparing(
               e -> mc.field_71439_g.func_70011_f(e.func_174877_v().func_177958_n(), e.func_174877_v().func_177956_o(), e.func_174877_v().func_177952_p())
            )
         )
         .orElse(null);
      if (bed != null && this.breakTimer.passed((long)breakDelay.getValue(), Timer.Format.System)) {
         if (pause.getValue() && PlayerUtil.getHealth() <= pauseHealth.getValue()) {
            return;
         }

         if (explode.getValue()) {
            BedUtil.attackBed(bed.func_174877_v());
         }

         if (unload.getValue()) {
            mc.field_71441_e.func_73022_a();
            mc.field_71441_e.func_72910_y();
         }
      }

      this.breakTimer.reset();
   }

   public void placeBed() {
      if (autoSwitch.getValue()) {
         InventoryUtil.switchToSlot(InventoryUtil.getHotbarItemSlot(Items.field_151104_aV));
      }

      if (!(this.diffXZ >= placeRange.getValue())) {
         if (mc.field_71439_g.func_184614_ca().func_77973_b() instanceof ItemBed) {
            Entity entity = null;

            for (EntityPlayer entityTarget : new ArrayList<>(mc.field_71441_e.field_73010_i)) {
               if (entityTarget != mc.field_71439_g) {
                  if (EnemyUtil.getHealth(entityTarget) <= 0.0F) {
                     return;
                  }

                  if (!(mc.field_71439_g.func_70068_e(entityTarget) > enemyRange.getValue() * enemyRange.getValue())
                     && (!FriendManager.isFriend(entityTarget.func_70005_c_()) || !FriendManager.isFriendModuleEnabled())) {
                     entity = entityTarget;
                  }
               }
            }

            this.currentTarget = entity;
            if (this.currentTarget != null) {
               this.currentBlock = BedUtil.getBedPosition((EntityPlayer)this.currentTarget);
            }

            if (place.getValue()) {
               switch (placeTimerMode.getValue()) {
                  case 0:
                     if (this.placeTimer.passed((long)(750.0 + placeDelay.getValue()), Timer.Format.System)) {
                        BedUtil.placeBed(this.currentBlock, EnumFacing.DOWN, this.rotVar, spoofAngles.getValue());
                     }
                     break;
                  case 1:
                     if (this.placeTimer.passed((long)placeTickDelay.getValue(), Timer.Format.Ticks)) {
                        BedUtil.placeBed(this.currentBlock, EnumFacing.DOWN, this.rotVar, spoofAngles.getValue());
                     }
               }
            }
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent eventRender) {
      if (this.currentBlock != null && this.currentTarget != null && renderBed.getValue()) {
         RenderUtil.drawBoxBlockPos(this.currentBlock, -0.5, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Outline);
         RenderUtil.drawBoxBlockPos(
            new BlockPos(this.currentBlock.field_177962_a + 1, this.currentBlock.field_177960_b, this.currentBlock.field_177961_c),
            -0.5,
            0.0,
            0.0,
            colorPicker.getColor(),
            RenderBuilder.RenderMode.Outline
         );
      }
   }

   @Override
   public String getHUDData() {
      return this.currentTarget != null ? " " + this.currentTarget.func_70005_c_() : " None";
   }
}
