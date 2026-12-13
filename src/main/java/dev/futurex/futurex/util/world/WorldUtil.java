package dev.futurex.futurex.util.world;

import com.mojang.authlib.GameProfile;
import dev.futurex.futurex.managers.social.friend.FriendManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.util.combat.EnemyUtil;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.entity.player.EntityPlayer;

public class WorldUtil implements MixinInterface {
   public static void createFakePlayer(@Nullable String name, boolean copyInventory, boolean copyAngles, boolean health, boolean player, int entityID) {
      EntityOtherPlayerMP entity = player
         ? new EntityOtherPlayerMP(mc.field_71441_e, mc.func_110432_I().func_148256_e())
         : new EntityOtherPlayerMP(mc.field_71441_e, new GameProfile(UUID.fromString("70ee432d-0a96-4137-a2c0-37cc9df67f03"), name));
      entity.func_82149_j(mc.field_71439_g);
      if (copyInventory) {
         entity.field_71071_by.func_70455_b(mc.field_71439_g.field_71071_by);
      }

      if (copyAngles) {
         entity.field_70177_z = mc.field_71439_g.field_70177_z;
         entity.field_70759_as = mc.field_71439_g.field_70759_as;
      }

      if (health) {
         entity.func_70606_j(mc.field_71439_g.func_110143_aJ() + mc.field_71439_g.func_110139_bj());
      }

      mc.field_71441_e.func_73027_a(entityID, entity);
   }

   public static EntityPlayer getClosestPlayer(double range) {
      EntityPlayer closestPlayer = null;

      for (EntityPlayer nearbyPlayer : mc.field_71441_e.field_73010_i) {
         if (nearbyPlayer != mc.field_71439_g
            && !(EnemyUtil.getHealth(nearbyPlayer) < 0.0F)
            && !(mc.field_71439_g.func_70032_d(nearbyPlayer) > range)
            && (!FriendManager.isFriend(nearbyPlayer.func_70005_c_()) || !FriendManager.isFriendModuleEnabled())) {
            closestPlayer = nearbyPlayer;
         }
      }

      return closestPlayer;
   }

   public static EntityPlayer getTarget(double range, int mode) {
      EntityPlayer targetPlayer = null;
      List<EntityPlayer> selectionPlayers = new ArrayList<>();

      for (EntityPlayer nearbyPlayer : mc.field_71441_e.field_73010_i) {
         if (nearbyPlayer != mc.field_71439_g
            && !(EnemyUtil.getHealth(nearbyPlayer) < 0.0F)
            && !(mc.field_71439_g.func_70032_d(nearbyPlayer) > range)
            && (!FriendManager.isFriend(nearbyPlayer.func_70005_c_()) || !FriendManager.isFriendModuleEnabled())) {
            selectionPlayers.add(nearbyPlayer);
         }
      }

      switch (mode) {
         case 0:
            targetPlayer = selectionPlayers.stream().min(Comparator.comparing(target -> mc.field_71439_g.func_70032_d(target))).orElse(null);
            break;
         case 1:
            targetPlayer = selectionPlayers.stream().min(Comparator.comparing(EnemyUtil::getHealth)).orElse(null);
            break;
         case 2:
            targetPlayer = selectionPlayers.stream().min(Comparator.comparing(EnemyUtil::getArmor)).orElse(null);
      }

      return targetPlayer;
   }

   public static List<EntityPlayer> getNearbyPlayers(double range) {
      if (mc.field_71441_e.func_72910_y().size() == 0) {
         return null;
      } else {
         List<EntityPlayer> nearbyPlayers = mc.field_71441_e
            .field_73010_i
            .stream()
            .filter(entityPlayer -> mc.field_71439_g != entityPlayer)
            .filter(entityPlayer -> mc.field_71439_g.func_70032_d(entityPlayer) <= range)
            .filter(entityPlayer -> !(EnemyUtil.getHealth(entityPlayer) < 0.0F))
            .collect(Collectors.toList());
         nearbyPlayers.removeIf(closestPlayer -> FriendManager.isFriend(closestPlayer.func_70005_c_()) && FriendManager.isFriendModuleEnabled());
         return nearbyPlayers;
      }
   }

   public static List<EntityPlayer> getNearbyTargets(double range, int mode) {
      if (mc.field_71441_e.func_72910_y().size() == 0) {
         return null;
      } else {
         List<EntityPlayer> nearbyTargets = null;
         switch (mode) {
            case 0:
               nearbyTargets = getNearbyPlayers(range);
               break;
            case 1:
               nearbyTargets = getNearbyPlayers(range).stream().sorted(Comparator.comparing(EnemyUtil::getHealth)).collect(Collectors.toList());
               break;
            case 2:
               nearbyTargets = getNearbyPlayers(range).stream().sorted(Comparator.comparing(EnemyUtil::getArmor)).collect(Collectors.toList());
         }

         nearbyTargets.removeIf(closestPlayer -> FriendManager.isFriend(closestPlayer.func_70005_c_()) && FriendManager.isFriendModuleEnabled());
         return nearbyTargets;
      }
   }

   public static List<EntityPlayer> getNearbyFriends(double range) {
      return mc.field_71441_e.func_72910_y().size() == 0
         ? null
         : mc.field_71441_e
            .field_73010_i
            .stream()
            .filter(entityPlayer -> mc.field_71439_g != entityPlayer)
            .filter(entityPlayer -> mc.field_71439_g.func_70032_d(entityPlayer) <= range)
            .filter(entityPlayer -> !entityPlayer.field_70128_L)
            .filter(entityPlayer -> FriendManager.isFriend(entityPlayer.func_70005_c_()))
            .collect(Collectors.toList());
   }

   public static void disconnectFromWorld(Module module) {
      module.disable();
      mc.field_71441_e.func_72882_A();
      mc.func_71403_a(null);
      mc.func_147108_a(new GuiMainMenu());
   }
}
