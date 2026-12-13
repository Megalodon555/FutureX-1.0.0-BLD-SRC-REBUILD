package dev.futurex.futurex.module.modules.combat;

import dev.futurex.futurex.managers.RotationManager;
import dev.futurex.futurex.managers.social.friend.FriendManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.player.InventoryUtil;
import dev.futurex.futurex.util.player.rotation.Rotation;
import dev.futurex.futurex.util.player.rotation.RotationPriority;
import dev.futurex.futurex.util.player.rotation.RotationUtil;
import dev.futurex.futurex.util.world.WorldUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;

public class AimBot extends Module {
   public static Mode mode = new Mode("Rotate", "Legit", "Packet", "None");
   public static Slider range = new Slider("Range", 0.0, 8.0, 20.0, 0);
   public static Checkbox onlyBow = new Checkbox("Bow Only", true);
   EntityPlayer aimTarget = null;
   Rotation aimbotRotation = null;

   public AimBot() {
      super("AimBot", Module.Category.COMBAT, "Automatically rotates to nearby entities");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(range);
      this.addSetting(onlyBow);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (InventoryUtil.getHeldItem(Items.field_151031_f)
            || mc.field_71439_g.func_184587_cr()
            || mc.field_71439_g.func_184612_cw() >= 3
            || !onlyBow.getValue()) {
            this.aimTarget = WorldUtil.getClosestPlayer(range.getValue());
            if (this.aimTarget != null && !FriendManager.isFriend(this.aimTarget.func_70005_c_()) && FriendManager.isFriendModuleEnabled()) {
               switch (mode.getValue()) {
                  case 0:
                     this.aimbotRotation = new Rotation(
                        RotationUtil.getAngles(this.aimTarget)[0],
                        RotationUtil.getAngles(this.aimTarget)[1],
                        Rotation.RotationMode.Legit,
                        RotationPriority.Normal
                     );
                     break;
                  case 1:
                     this.aimbotRotation = new Rotation(
                        RotationUtil.getAngles(this.aimTarget)[0],
                        RotationUtil.getAngles(this.aimTarget)[1],
                        Rotation.RotationMode.Packet,
                        RotationPriority.Normal
                     );
               }

               RotationManager.rotationQueue.add(this.aimbotRotation);
            }
         }
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
