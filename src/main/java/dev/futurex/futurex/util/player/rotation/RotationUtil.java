package dev.futurex.futurex.util.player.rotation;

import dev.futurex.futurex.event.events.player.RotationEvent;
import dev.futurex.futurex.managers.RotationManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.util.client.MathUtil;
import dev.futurex.futurex.util.world.EntityUtil;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.client.CPacketEntityAction;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraft.network.play.client.CPacketEntityAction.Action;
import net.minecraft.network.play.client.CPacketPlayer.Position;
import net.minecraft.network.play.client.CPacketPlayer.PositionRotation;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult.Type;

public class RotationUtil implements MixinInterface {
   public static Rotation rotationStep(Rotation currentRotation, Rotation targetRotation, float rotationStep, int mode) {
      float yawDifference = ((targetRotation.yaw - currentRotation.yaw) % 360.0F + 540.0F) % 360.0F - 180.0F;
      float pitchDifference = ((targetRotation.pitch - currentRotation.pitch) % 360.0F + 540.0F) % 360.0F - 180.0F;
      switch (mode) {
         case 0:
            return targetRotation;
         case 1:
            return new Rotation(
               currentRotation.yaw + (yawDifference > rotationStep ? rotationStep : Math.max(yawDifference, -rotationStep)),
               currentRotation.pitch + (pitchDifference > rotationStep ? rotationStep : Math.max(pitchDifference, -rotationStep)),
               Rotation.RotationMode.Packet,
               targetRotation.rotationPriority
            );
         case 2:
            RotationManager.yawleftOver = yawDifference > rotationStep ? yawDifference - rotationStep : 0.0F;
            RotationManager.pitchleftOver = pitchDifference > rotationStep ? pitchDifference - rotationStep : 0.0F;
            RotationManager.resetTicks();
            return new Rotation(
               currentRotation.yaw + (yawDifference > rotationStep ? rotationStep : Math.max(yawDifference, -rotationStep)),
               currentRotation.pitch + (pitchDifference > rotationStep ? rotationStep : Math.max(pitchDifference, -rotationStep)),
               Rotation.RotationMode.Packet,
               targetRotation.rotationPriority
            );
         default:
            return targetRotation;
      }
   }

   public static void updateRotationPackets(RotationEvent event) {
      if (mc.field_71439_g.func_70051_ag() != mc.field_71439_g.field_175171_bO) {
         if (mc.field_71439_g.func_70051_ag()) {
            mc.field_71439_g.field_71174_a.func_147297_a(new CPacketEntityAction(mc.field_71439_g, Action.START_SPRINTING));
         } else {
            mc.field_71439_g.field_71174_a.func_147297_a(new CPacketEntityAction(mc.field_71439_g, Action.STOP_SPRINTING));
         }

         mc.field_71439_g.field_175171_bO = mc.field_71439_g.func_70051_ag();
      }

      if (mc.field_71439_g.func_70093_af() != mc.field_71439_g.field_175170_bN) {
         if (mc.field_71439_g.func_70093_af()) {
            mc.field_71439_g.field_71174_a.func_147297_a(new CPacketEntityAction(mc.field_71439_g, Action.START_SNEAKING));
         } else {
            mc.field_71439_g.field_71174_a.func_147297_a(new CPacketEntityAction(mc.field_71439_g, Action.STOP_SNEAKING));
         }

         mc.field_71439_g.field_175170_bN = mc.field_71439_g.func_70093_af();
      }

      double updatedPosX = mc.field_71439_g.field_70165_t - mc.field_71439_g.field_175172_bI;
      double updatedPosY = mc.field_71439_g.func_174813_aQ().field_72338_b - mc.field_71439_g.field_175166_bJ;
      double updatedPosZ = mc.field_71439_g.field_70161_v - mc.field_71439_g.field_175167_bK;
      double updatedRotationYaw = event.getYaw() - mc.field_71439_g.field_175164_bL;
      double updatedRotationPitch = event.getPitch() - mc.field_71439_g.field_175165_bM;
      mc.field_71439_g.field_175168_bP++;
      boolean positionUpdate = updatedPosX * updatedPosX + updatedPosY * updatedPosY + updatedPosZ * updatedPosZ > 9.0E-4
         || mc.field_71439_g.field_175168_bP >= 20;
      boolean rotationUpdate = updatedRotationYaw != 0.0 || updatedRotationPitch != 0.0;
      if (mc.field_71439_g.func_184218_aH()) {
         mc.field_71439_g
            .field_71174_a
            .func_147297_a(
               new PositionRotation(
                  mc.field_71439_g.field_70159_w, -999.0, mc.field_71439_g.field_70179_y, event.getYaw(), event.getPitch(), mc.field_71439_g.field_70122_E
               )
            );
         positionUpdate = false;
      } else if (positionUpdate && rotationUpdate) {
         mc.field_71439_g
            .field_71174_a
            .func_147297_a(
               new PositionRotation(
                  mc.field_71439_g.field_70165_t,
                  mc.field_71439_g.func_174813_aQ().field_72338_b,
                  mc.field_71439_g.field_70161_v,
                  event.getYaw(),
                  event.getPitch(),
                  mc.field_71439_g.field_70122_E
               )
            );
      } else if (positionUpdate) {
         mc.field_71439_g
            .field_71174_a
            .func_147297_a(
               new Position(
                  mc.field_71439_g.field_70165_t,
                  mc.field_71439_g.func_174813_aQ().field_72338_b,
                  mc.field_71439_g.field_70161_v,
                  mc.field_71439_g.field_70122_E
               )
            );
      } else if (rotationUpdate) {
         mc.field_71439_g
            .field_71174_a
            .func_147297_a(new net.minecraft.network.play.client.CPacketPlayer.Rotation(event.getYaw(), event.getPitch(), mc.field_71439_g.field_70122_E));
      } else if (mc.field_71439_g.field_184841_cd != mc.field_71439_g.field_70122_E) {
         mc.field_71439_g.field_71174_a.func_147297_a(new CPacketPlayer(mc.field_71439_g.field_70122_E));
      }

      if (positionUpdate) {
         mc.field_71439_g.field_175172_bI = mc.field_71439_g.field_70165_t;
         mc.field_71439_g.field_175166_bJ = mc.field_71439_g.func_174813_aQ().field_72338_b;
         mc.field_71439_g.field_175167_bK = mc.field_71439_g.field_70161_v;
         mc.field_71439_g.field_175168_bP = 0;
      }

      if (rotationUpdate) {
         mc.field_71439_g.field_175164_bL = event.getYaw();
         mc.field_71439_g.field_175165_bM = event.getPitch();
      }

      mc.field_71439_g.field_184841_cd = mc.field_71439_g.field_70122_E;
      mc.field_71439_g.field_189811_cr = mc.field_71439_g.field_71159_c.field_71474_y.field_189989_R;
   }

   public static float[] getAngles(Entity entity) {
      return calcAngle(EntityUtil.interpolateEntityTime(mc.field_71439_g, mc.func_184121_ak()), EntityUtil.interpolateEntityTime(entity, mc.func_184121_ak()));
   }

   public static float[] getPositionAngles(BlockPos blockPos) {
      return calcAngle(EntityUtil.interpolateEntityTime(mc.field_71439_g, mc.func_184121_ak()), new Vec3d(blockPos));
   }

   public static RotationVector searchCenter(AxisAlignedBB axisAlignedBB, boolean outBorder, boolean random, boolean predict, boolean throughWalls) {
      Random randomDouble = new Random();
      double x = randomDouble.nextDouble();
      double y = randomDouble.nextDouble();
      double z = randomDouble.nextDouble();
      if (outBorder) {
         Vec3d outVector = new Vec3d(
            axisAlignedBB.field_72340_a + (axisAlignedBB.field_72336_d - axisAlignedBB.field_72340_a) * (x * 0.3 + 1.0),
            axisAlignedBB.field_72338_b + (axisAlignedBB.field_72337_e - axisAlignedBB.field_72338_b) * (y * 0.3 + 1.0),
            axisAlignedBB.field_72339_c + (axisAlignedBB.field_72334_f - axisAlignedBB.field_72339_c) * (z * 0.3 + 1.0)
         );
         return new RotationVector(outVector, toRotation(outVector, predict));
      } else {
         Vec3d randomVector = new Vec3d(
            axisAlignedBB.field_72340_a + (axisAlignedBB.field_72336_d - axisAlignedBB.field_72340_a) * x * 0.8,
            axisAlignedBB.field_72338_b + (axisAlignedBB.field_72337_e - axisAlignedBB.field_72338_b) * y * 0.8,
            axisAlignedBB.field_72339_c + (axisAlignedBB.field_72334_f - axisAlignedBB.field_72339_c) * z * 0.8
         );
         float[] randomRotation = toRotation(randomVector, predict);
         RotationVector finalRotation = null;

         for (double xSearch = 0.15; xSearch < 0.85; xSearch += 0.1) {
            for (double ySearch = 0.15; ySearch < 1.0; ySearch += 0.1) {
               for (double zSearch = 0.15; zSearch < 0.85; zSearch += 0.1) {
                  Vec3d inVector = new Vec3d(
                     axisAlignedBB.field_72340_a + (axisAlignedBB.field_72336_d - axisAlignedBB.field_72340_a) * xSearch,
                     axisAlignedBB.field_72338_b + (axisAlignedBB.field_72337_e - axisAlignedBB.field_72338_b) * ySearch,
                     axisAlignedBB.field_72339_c + (axisAlignedBB.field_72334_f - axisAlignedBB.field_72339_c) * zSearch
                  );
                  float[] currentRotation = toRotation(inVector, predict);
                  if (throughWalls || isVisible(inVector)) {
                     RotationVector currentVector = new RotationVector(inVector, currentRotation);
                     if (finalRotation == null
                        || (
                           random
                              ? !(
                                 getRotationDifference(currentVector.getRotation(), randomRotation)
                                    >= getRotationDifference(finalRotation.getRotation(), randomRotation)
                              )
                              : !(getRotationDifference(currentVector.getRotation()) >= getRotationDifference(finalRotation.getRotation()))
                        )) {
                        finalRotation = currentVector;
                     }
                  }
               }
            }
         }

         return finalRotation;
      }
   }

   public static RotationVector searchCenter(BlockPos blockPos) {
      RotationVector rotation = null;

      for (double xSearch = 0.1; xSearch < 0.9; xSearch += 0.1) {
         for (double ySearch = 0.1; ySearch < 0.9; ySearch += 0.1) {
            for (double zSearch = 0.1; zSearch < 0.9; zSearch += 0.1) {
               Vec3d eyesPos = new Vec3d(
                  mc.field_71439_g.field_70165_t,
                  mc.field_71439_g.func_174813_aQ().field_72338_b + mc.field_71439_g.func_70047_e(),
                  mc.field_71439_g.field_70161_v
               );
               Vec3d posVec = new Vec3d(blockPos).func_72441_c(xSearch, ySearch, zSearch);
               double dist = eyesPos.func_72438_d(posVec);
               double diffX = posVec.field_72450_a - eyesPos.field_72450_a;
               double diffY = posVec.field_72448_b - eyesPos.field_72448_b;
               double diffZ = posVec.field_72449_c - eyesPos.field_72449_c;
               double diffXZ = MathHelper.func_76133_a(diffX * diffX + diffZ * diffZ);
               float[] calculatedRotation = new float[]{
                  MathHelper.func_76142_g((float)Math.toDegrees(Math.atan2(diffZ, diffX)) - 90.0F),
                  MathHelper.func_76142_g((float)(-Math.toDegrees(Math.atan2(diffY, diffXZ))))
               };
               Vec3d rotationVector = toVector(calculatedRotation);
               Vec3d vector = eyesPos.func_72441_c(
                  rotationVector.field_72450_a * dist, rotationVector.field_72448_b * dist, rotationVector.field_72449_c * dist
               );
               RayTraceResult obj = mc.field_71441_e.func_147447_a(eyesPos, vector, false, false, true);
               if (obj.field_72313_a == Type.BLOCK) {
                  RotationVector currentVector = new RotationVector(posVec, rotation.getRotation());
                  if (rotation == null || getRotationDifference(currentVector.getRotation()) < getRotationDifference(rotation.getRotation())) {
                     rotation = currentVector;
                  }
               }
            }
         }
      }

      return rotation;
   }

   public static float[] getTileAngles(TileEntity tileEntity) {
      return calcAngle(
         new Vec3d(tileEntity.func_174877_v().field_177962_a, tileEntity.func_174877_v().field_177960_b, tileEntity.func_174877_v().field_177961_c),
         new Vec3d(tileEntity.func_174877_v().field_177962_a, tileEntity.func_174877_v().field_177960_b, tileEntity.func_174877_v().field_177961_c)
      );
   }

   public static void resetYaw(double rotation) {
      mc.field_71439_g.field_70177_z = MathUtil.clamp(mc.field_71439_g.field_70177_z, (float)(-rotation), (float)rotation);
   }

   public static void resetPitch(double rotation) {
      mc.field_71439_g.field_70125_A = MathUtil.clamp(mc.field_71439_g.field_70125_A, (float)(-rotation), (float)rotation);
   }

   public static float[] calcAngle(Vec3d from, Vec3d to) {
      return new float[]{
         (float)MathHelper.func_76138_g(Math.toDegrees(Math.atan2(to.field_72449_c - from.field_72449_c, to.field_72450_a - from.field_72450_a)) - 90.0),
         (float)MathHelper.func_76138_g(
            Math.toDegrees(
               Math.atan2(
                  (to.field_72448_b - from.field_72448_b) * -1.0,
                  MathHelper.func_76133_a(Math.pow(to.field_72450_a - from.field_72450_a, 2.0) + Math.pow(to.field_72449_c - from.field_72449_c, 2.0))
               )
            )
         )
      };
   }

   public static double degToRad(double deg) {
      return deg * (float) (Math.PI / 180.0);
   }

   public static float calculateAngle(float serverValue, float currentValue) {
      return (currentValue - serverValue) / 4.0F;
   }

   public static boolean isVisible(Vec3d Vec3d) {
      Vec3d eyesPos = new Vec3d(
         mc.field_71439_g.field_70165_t, mc.field_71439_g.func_174813_aQ().field_72338_b + mc.field_71439_g.func_70047_e(), mc.field_71439_g.field_70161_v
      );
      return mc.field_71441_e.func_72933_a(eyesPos, Vec3d) == null;
   }

   public static double getRotationDifference(float[] rotation) {
      assert RotationManager.serverRotation != null;

      return getRotationDifference(rotation, new float[]{RotationManager.serverRotation.yaw, RotationManager.serverRotation.pitch});
   }

   public static double getRotationDifference(float[] from, float[] to) {
      return Math.hypot(getAngleDifference(from[0], to[0]), from[1] - to[1]);
   }

   public static float getAngleDifference(float from, float to) {
      return ((from - to) % 360.0F + 540.0F) % 360.0F - 180.0F;
   }

   public static Vec3d toVector(float[] rotation) {
      float yawCos = MathHelper.func_76134_b(-rotation[0] * (float) (Math.PI / 180.0) - (float) Math.PI);
      float yawSin = MathHelper.func_76126_a(-rotation[0] * (float) (Math.PI / 180.0) - (float) Math.PI);
      float pitchCos = -MathHelper.func_76134_b(-rotation[1] * (float) (Math.PI / 180.0));
      float pitchSin = MathHelper.func_76126_a(-rotation[1] * (float) (Math.PI / 180.0));
      return new Vec3d(yawSin * pitchCos, pitchSin, yawCos * pitchCos);
   }

   public static float[] toRotation(Vec3d vec, boolean predict) {
      Vec3d eyesPos = new Vec3d(
         mc.field_71439_g.field_70165_t, mc.field_71439_g.func_174813_aQ().field_72338_b + mc.field_71439_g.func_70047_e(), mc.field_71439_g.field_70161_v
      );
      if (predict) {
         eyesPos.func_72441_c(mc.field_71439_g.field_70159_w, mc.field_71439_g.field_70181_x, mc.field_71439_g.field_70179_y);
      }

      return new float[]{
         MathHelper.func_76142_g(
            (float)Math.toDegrees(Math.atan2(vec.field_72449_c - eyesPos.field_72449_c, vec.field_72450_a - eyesPos.field_72450_a)) - 90.0F
         ),
         MathHelper.func_76142_g(
            (float)(
               -Math.toDegrees(
                  Math.atan2(
                     vec.field_72448_b - eyesPos.field_72448_b,
                     Math.sqrt(Math.pow(vec.field_72450_a - eyesPos.field_72450_a, 2.0) + Math.pow(vec.field_72449_c - eyesPos.field_72449_c, 2.0))
                  )
               )
            )
         )
      };
   }

   public static String getFacing() {
      switch (MathHelper.func_76128_c(mc.field_71439_g.field_70177_z * 8.0F / 360.0F + 0.5) & 7) {
         case 0:
            return "South";
         case 1:
            return "South West";
         case 2:
            return "West";
         case 3:
            return "North West";
         case 4:
            return "North";
         case 5:
            return "North East";
         case 6:
            return "East";
         case 7:
            return "South East";
         default:
            return "";
      }
   }

   public static String getTowards() {
      switch (MathHelper.func_76128_c(mc.field_71439_g.field_70177_z * 8.0F / 360.0F + 0.5) & 7) {
         case 0:
            return "+Z";
         case 1:
            return "-X +Z";
         case 2:
            return "-X";
         case 3:
            return "-X -Z";
         case 4:
            return "-Z";
         case 5:
            return "+X -Z";
         case 6:
            return "+X";
         case 7:
            return "+X +Z";
         default:
            return "";
      }
   }
}
