package dev.futurex.futurex.util.world;

import dev.futurex.futurex.mixin.MixinInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityEvoker;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityIllusionIllager;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityShulker;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntitySnowman;
import net.minecraft.entity.monster.EntitySpellcasterIllager;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntityVex;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.entity.monster.EntityWitherSkeleton;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.monster.EntityZombieVillager;
import net.minecraft.entity.passive.EntityAmbientCreature;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntitySkeletonHorse;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class EntityUtil implements MixinInterface {
   public static List<Class<?>> getPassives() {
      return new ArrayList<>(
         Arrays.asList(
            EntityPigZombie.class,
            EntitySquid.class,
            EntityIronGolem.class,
            EntityWolf.class,
            EntityEnderman.class,
            EntityChicken.class,
            EntityCow.class,
            EntitySheep.class,
            EntityRabbit.class,
            EntityPig.class,
            EntityBat.class,
            EntityHorse.class,
            EntitySkeletonHorse.class,
            EntitySnowman.class
         )
      );
   }

   public static List<Class<?>> getHostiles() {
      return new ArrayList<>(
         Arrays.asList(
            EntitySpider.class,
            EntitySkeleton.class,
            EntityZombie.class,
            EntityShulker.class,
            EntityBlaze.class,
            EntityCreeper.class,
            EntityCaveSpider.class,
            EntityBlaze.class,
            EntityGhast.class,
            EntityZombieVillager.class,
            EntityWitch.class,
            EntityVex.class,
            EntitySlime.class,
            EntityEvoker.class,
            EntitySpellcasterIllager.class,
            EntityIllusionIllager.class,
            EntityWitherSkeleton.class,
            EntityWither.class
         )
      );
   }

   public static List<Class<?>> getVehicles() {
      return new ArrayList<>(Arrays.asList(EntityBoat.class, EntityMinecart.class));
   }

   public static boolean isPassive(Entity entity) {
      if (entity instanceof EntityWolf && ((EntityWolf)entity).func_70919_bu()) {
         return false;
      } else {
         return !(entity instanceof EntityAgeable) && !(entity instanceof EntityAmbientCreature) && !(entity instanceof EntitySquid)
            ? entity instanceof EntityIronGolem && ((EntityIronGolem)entity).func_70643_av() == null
            : true;
      }
   }

   public static boolean isVehicle(Entity entity) {
      return entity instanceof EntityBoat || entity instanceof EntityMinecart;
   }

   public static boolean isHostileMob(Entity entity) {
      return entity.isCreatureType(EnumCreatureType.MONSTER, false) && !isNeutralMob(entity) || entity instanceof EntitySpider;
   }

   public static boolean isNeutralMob(Entity entity) {
      return entity instanceof EntityPigZombie || entity instanceof EntityWolf || entity instanceof EntityEnderman;
   }

   public static boolean isLiving(Entity entity) {
      return entity instanceof EntityLivingBase;
   }

   public static boolean isIntercepted(BlockPos pos) {
      for (Entity entity : mc.field_71441_e.field_72996_f) {
         if (new AxisAlignedBB(pos).func_72326_a(entity.func_174813_aQ())) {
            return true;
         }
      }

      return false;
   }

   public static Vec3d interpolateEntity(Entity entity, float n) {
      return new Vec3d(
         entity.field_70142_S + (entity.field_70165_t - entity.field_70142_S) * n,
         entity.field_70137_T + (entity.field_70163_u - entity.field_70137_T) * n,
         entity.field_70136_U + (entity.field_70161_v - entity.field_70136_U) * n
      );
   }

   public static Vec3d interpolateEntityTime(Entity entity, float time) {
      return new Vec3d(
         entity.field_70142_S + (entity.field_70165_t - entity.field_70142_S) * time,
         entity.field_70137_T + (entity.field_70163_u - entity.field_70137_T) * time,
         entity.field_70136_U + (entity.field_70161_v - entity.field_70136_U) * time
      );
   }

   public static Vec3d getInterpolatedPos(Entity entity, float ticks) {
      return new Vec3d(entity.field_70142_S, entity.field_70137_T, entity.field_70136_U).func_178787_e(getInterpolatedAmount(entity, ticks));
   }

   public static Vec3d getInterpolatedAmount(Entity entity, double x, double y, double z) {
      return new Vec3d(
         (entity.field_70165_t - entity.field_70142_S) * x,
         (entity.field_70163_u - entity.field_70137_T) * y,
         (entity.field_70161_v - entity.field_70136_U) * z
      );
   }

   public static Vec3d getInterpolatedAmount(Entity entity, double ticks) {
      return getInterpolatedAmount(entity, ticks, ticks, ticks);
   }

   public static Vec3d getInterpolatedAmount(Entity entity, Vec3d vec) {
      return getInterpolatedAmount(entity, vec.field_72450_a, vec.field_72448_b, vec.field_72449_c);
   }

   public static double calculateDistanceWithPartialTicks(double originalPos, double finalPos, float renderPartialTicks) {
      return finalPos + (originalPos - finalPos) * mc.func_184121_ak();
   }

   public static Vec3d interpolateEntityByTicks(Entity entity, float renderPartialTicks) {
      return new Vec3d(
         calculateDistanceWithPartialTicks(entity.field_70165_t, entity.field_70142_S, renderPartialTicks) - mc.func_175598_ae().field_78725_b,
         calculateDistanceWithPartialTicks(entity.field_70163_u, entity.field_70137_T, renderPartialTicks) - mc.func_175598_ae().field_78726_c,
         calculateDistanceWithPartialTicks(entity.field_70161_v, entity.field_70136_U, renderPartialTicks) - mc.func_175598_ae().field_78723_d
      );
   }

   public static double getDistance(double x, double y, double z, double finalX, double finalY, double finalZ) {
      double interpolationX = x - finalX;
      double interpolationY = y - finalY;
      double interpolationZ = z - finalZ;
      return MathHelper.func_76133_a(interpolationX * interpolationX + interpolationY * interpolationY + interpolationZ * interpolationZ);
   }
}
