package dev.futurex.futurex.module.modules.combat;

import dev.futurex.futurex.managers.social.friend.FriendManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.util.player.PlayerUtil;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult.Type;

public class Trigger extends Module {
   public static Checkbox cooldown = new Checkbox("Cooldown", true);
   public static Checkbox sync = new Checkbox("TPS Sync", false);
   public static Checkbox packet = new Checkbox("Packet Swing", true);
   public static Checkbox players = new Checkbox("Players", true);
   public static Checkbox animals = new Checkbox("Animals", false);
   public static Checkbox mobs = new Checkbox("Mobs", false);

   public Trigger() {
      super("Trigger", Module.Category.COMBAT, "Attacks entities in your crosshair");
   }

   @Override
   public void setup() {
      this.addSetting(cooldown);
      this.addSetting(sync);
      this.addSetting(packet);
      this.addSetting(players);
      this.addSetting(animals);
      this.addSetting(mobs);
   }

   @Override
   public void onUpdate() {
      if (mc.field_71476_x.field_72313_a.equals(Type.ENTITY)
            && mc.field_71476_x.field_72308_g instanceof EntityPlayer
            && players.getValue()
            && !FriendManager.isFriend(mc.field_71476_x.field_72308_g.func_70005_c_())
            && FriendManager.isFriendModuleEnabled()
         || mc.field_71476_x.field_72308_g instanceof EntityAnimal && animals.getValue()
         || mc.field_71476_x.field_72308_g instanceof EntityMob && mobs.getValue()) {
         PlayerUtil.attackEntity(mc.field_71476_x.field_72308_g, packet.getValue(), cooldown.getValue(), sync.getValue());
      }
   }
}
