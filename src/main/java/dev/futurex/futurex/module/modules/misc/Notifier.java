package dev.futurex.futurex.module.modules.misc;

import dev.futurex.futurex.managers.GearManager;
import dev.futurex.futurex.managers.social.friend.FriendManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.util.client.MessageUtil;
import dev.futurex.futurex.util.combat.EnemyUtil;
import net.minecraft.entity.passive.EntityDonkey;
import net.minecraft.entity.passive.EntityLlama;
import net.minecraft.entity.passive.EntityMule;
import net.minecraft.util.text.TextFormatting;

public class Notifier extends Module {
   public static Checkbox totem = new Checkbox("Totem Pop", true);
   public static Checkbox armor = new Checkbox("Armor", true);
   public static Checkbox visualRange = new Checkbox("Visual Range", false);
   public static Checkbox entityAlert = new Checkbox("Entity Alert", false);
   public static SubCheckbox donkeys = new SubCheckbox(entityAlert, "Donkeys", true);
   public static SubCheckbox llamas = new SubCheckbox(entityAlert, "Llamas", true);
   public static SubCheckbox mules = new SubCheckbox(entityAlert, "Mules", true);

   public Notifier() {
      super("Notifier", Module.Category.MISC, "Notifies you for various things");
   }

   @Override
   public void setup() {
      this.addSetting(totem);
      this.addSetting(armor);
      this.addSetting(visualRange);
      this.addSetting(entityAlert);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (armor.getValue()) {
            mc.field_71439_g.func_184193_aE();
            if (EnemyUtil.getArmor(mc.field_71439_g) < 15.0F) {
               MessageUtil.sendClientMessage("Your armor durability is getting low!");
            }
         }

         mc.field_71441_e
            .field_72996_f
            .forEach(
               entity -> {
                  if (entity instanceof EntityDonkey && donkeys.getValue()) {
                     MessageUtil.sendClientMessage(
                        "Found a donkey at ["
                           + Math.round(entity.field_70142_S)
                           + ", "
                           + Math.round(entity.field_70137_T)
                           + ", "
                           + Math.round(entity.field_70136_U)
                           + "]"
                     );
                  }

                  if (entity instanceof EntityLlama && llamas.getValue()) {
                     MessageUtil.sendClientMessage(
                        "Found a llama at ["
                           + Math.round(entity.field_70142_S)
                           + ", "
                           + Math.round(entity.field_70137_T)
                           + ", "
                           + Math.round(entity.field_70136_U)
                           + "]"
                     );
                  }

                  if (entity instanceof EntityMule && mules.getValue()) {
                     MessageUtil.sendClientMessage(
                        "Found a mule at ["
                           + Math.round(entity.field_70142_S)
                           + ", "
                           + Math.round(entity.field_70137_T)
                           + ", "
                           + Math.round(entity.field_70136_U)
                           + "]"
                     );
                  }
               }
            );
         mc.field_71441_e
            .field_73010_i
            .forEach(
               player -> {
                  if (totem.getValue()) {
                     if (!GearManager.totemMap.containsKey(player.func_70005_c_())) {
                        return;
                     }

                     if (EnemyUtil.getHealth(player) <= 0.0F) {
                        GearManager.totemMap.remove(player.func_70005_c_());
                        MessageUtil.sendClientMessage(
                           player.func_70005_c_()
                              + " died after popping "
                              + TextFormatting.RED
                              + GearManager.totemMap.get(player.func_70005_c_())
                              + TextFormatting.WHITE
                              + " totems!"
                        );
                     }
                  }

                  if (player != mc.field_71439_g && visualRange.getValue()) {
                     if (FriendManager.isFriend(player.func_70005_c_())) {
                        MessageUtil.sendClientMessage("Your friend, " + player.func_70005_c_() + ", has entered your visual range!");
                     } else {
                        MessageUtil.sendClientMessage(player.func_70005_c_() + " has entered your visual range!");
                     }
                  }
               }
            );
      }
   }
}
