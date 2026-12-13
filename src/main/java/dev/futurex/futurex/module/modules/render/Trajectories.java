package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemEgg;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemExpBottle;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemLingeringPotion;
import net.minecraft.item.ItemSnowball;
import net.minecraft.item.ItemSplashPotion;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult.Type;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Cylinder;

public class Trajectories extends Module {
   public static Checkbox color = new Checkbox("Color", true);
   public static ColorPicker colorPicker = new ColorPicker(color, "Color Picker", new Color(250, 0, 250));

   public Trajectories() {
      super("Trajectories", Module.Category.RENDER, "Shows the flight path of throwable objects");
   }

   @Override
   public void setup() {
      this.addSetting(color);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent renderEvent) {
      if (!this.nullCheck()) {
         double renderPosX = MixinInterface.mc.field_71439_g.field_70142_S
            + (MixinInterface.mc.field_71439_g.field_70165_t - MixinInterface.mc.field_71439_g.field_70142_S) * renderEvent.getPartialTicks();
         double renderPosY = MixinInterface.mc.field_71439_g.field_70137_T
            + (MixinInterface.mc.field_71439_g.field_70163_u - MixinInterface.mc.field_71439_g.field_70137_T) * renderEvent.getPartialTicks();
         double renderPosZ = MixinInterface.mc.field_71439_g.field_70136_U
            + (MixinInterface.mc.field_71439_g.field_70161_v - MixinInterface.mc.field_71439_g.field_70136_U) * renderEvent.getPartialTicks();
         MixinInterface.mc.field_71439_g.func_184586_b(EnumHand.MAIN_HAND);
         if (MixinInterface.mc.field_71474_y.field_74320_O == 0) {
            if ((
                  MixinInterface.mc.field_71439_g.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() instanceof ItemBow
                     || MixinInterface.mc.field_71439_g.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() instanceof ItemFishingRod
                     || MixinInterface.mc.field_71439_g.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() instanceof ItemEnderPearl
                     || MixinInterface.mc.field_71439_g.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() instanceof ItemEgg
                     || MixinInterface.mc.field_71439_g.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() instanceof ItemSnowball
                     || MixinInterface.mc.field_71439_g.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() instanceof ItemExpBottle
               )
               && !(MixinInterface.mc.field_71439_g.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() instanceof ItemLingeringPotion)
               && !(MixinInterface.mc.field_71439_g.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() instanceof ItemSplashPotion)) {
               GL11.glPushMatrix();
               Item item = MixinInterface.mc.field_71439_g.func_184586_b(EnumHand.MAIN_HAND).func_77973_b();
               double posX = renderPosX - MathHelper.func_76134_b(MixinInterface.mc.field_71439_g.field_70177_z / 180.0F * (float) Math.PI) * 0.16F;
               double posY = renderPosY + MixinInterface.mc.field_71439_g.func_70047_e() - 0.1000000014901161;
               double posZ = renderPosZ - MathHelper.func_76126_a(MixinInterface.mc.field_71439_g.field_70177_z / 180.0F * (float) Math.PI) * 0.16F;
               double motionX = -MathHelper.func_76126_a(MixinInterface.mc.field_71439_g.field_70177_z / 180.0F * (float) Math.PI)
                     * MathHelper.func_76134_b(MixinInterface.mc.field_71439_g.field_70125_A / 180.0F * (float) Math.PI)
                  * (item instanceof ItemBow ? 1.0 : 0.4);
               double motionY = -MathHelper.func_76126_a(MixinInterface.mc.field_71439_g.field_70125_A / 180.0F * (float) Math.PI)
                  * (item instanceof ItemBow ? 1.0 : 0.4);
               double motionZ = MathHelper.func_76134_b(MixinInterface.mc.field_71439_g.field_70177_z / 180.0F * (float) Math.PI)
                     * MathHelper.func_76134_b(MixinInterface.mc.field_71439_g.field_70125_A / 180.0F * (float) Math.PI)
                  * (item instanceof ItemBow ? 1.0 : 0.4);
               int useCount = 72000 - MixinInterface.mc.field_71439_g.func_184605_cv();
               float power = useCount / 20.0F;
               power = (power * power + power * 2.0F) / 3.0F;
               if (power > 1.0F) {
                  power = 1.0F;
               }

               float distance = MathHelper.func_76133_a(motionX * motionX + motionY * motionY + motionZ * motionZ);
               motionX /= distance;
               motionY /= distance;
               motionZ /= distance;
               float pow = item instanceof ItemBow
                  ? power * 2.0F
                  : (
                     item instanceof ItemFishingRod
                        ? 1.25F
                        : (MixinInterface.mc.field_71439_g.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() == Items.field_151062_by ? 0.9F : 1.0F)
                  );
               motionX *= pow
                  * (
                     item instanceof ItemFishingRod
                        ? 0.75F
                        : (MixinInterface.mc.field_71439_g.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() == Items.field_151062_by ? 0.75F : 1.5F)
                  );
               motionY *= pow
                  * (
                     item instanceof ItemFishingRod
                        ? 0.75F
                        : (MixinInterface.mc.field_71439_g.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() == Items.field_151062_by ? 0.75F : 1.5F)
                  );
               motionZ *= pow
                  * (
                     item instanceof ItemFishingRod
                        ? 0.75F
                        : (MixinInterface.mc.field_71439_g.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() == Items.field_151062_by ? 0.75F : 1.5F)
                  );
               GL11.glDisable(3008);
               GL11.glEnable(3042);
               GL11.glBlendFunc(770, 771);
               GL11.glDisable(3553);
               GL11.glDisable(2929);
               GL11.glDepthMask(false);
               GL11.glEnable(2884);
               MixinInterface.mc.field_71460_t.func_175072_h();
               GL11.glEnable(2848);
               GL11.glHint(3154, 4354);
               GL11.glHint(3155, 4354);
               GL11.glLineWidth(2.0F);
               GlStateManager.func_179131_c(
                  colorPicker.getColor().getRed() / 255.0F,
                  colorPicker.getColor().getGreen() / 255.0F,
                  colorPicker.getColor().getBlue() / 255.0F,
                  colorPicker.getColor().getAlpha() / 255.0F
               );
               GL11.glEnable(2848);
               float size = (float)(item instanceof ItemBow ? 0.3 : 0.25);
               boolean hasLanded = false;
               Entity landingOnEntity = null;
               RayTraceResult landingPosition = null;

               while (!hasLanded && posY > 0.0) {
                  Vec3d present = new Vec3d(posX, posY, posZ);
                  Vec3d future = new Vec3d(posX + motionX, posY + motionY, posZ + motionZ);
                  RayTraceResult possibleLandingStrip = MixinInterface.mc.field_71441_e.func_147447_a(present, future, false, true, false);
                  if (possibleLandingStrip != null && possibleLandingStrip.field_72313_a != Type.MISS) {
                     landingPosition = possibleLandingStrip;
                     hasLanded = true;
                  }

                  AxisAlignedBB arrowBox = new AxisAlignedBB(posX - size, posY - size, posZ - size, posX + size, posY + size, posZ + size);

                  for (Entity entity : this.getEntitiesWithinAABB(arrowBox.func_72317_d(motionX, motionY, motionZ).func_72321_a(1.0, 1.0, 1.0))) {
                     if (entity.func_70067_L() && entity != MixinInterface.mc.field_71439_g) {
                        float var7 = 0.3F;
                        AxisAlignedBB var8 = entity.func_174813_aQ().func_72321_a(var7, var7, var7);
                        RayTraceResult possibleEntityLanding = var8.func_72327_a(present, future);
                        if (possibleEntityLanding != null) {
                           hasLanded = true;
                           landingOnEntity = entity;
                           landingPosition = possibleEntityLanding;
                        }
                     }
                  }

                  if (landingOnEntity != null) {
                     GlStateManager.func_179131_c(
                        colorPicker.getColor().getRed() / 255.0F,
                        colorPicker.getColor().getGreen() / 255.0F,
                        colorPicker.getColor().getBlue() / 255.0F,
                        colorPicker.getColor().getAlpha() / 255.0F
                     );
                  }

                  posX += motionX;
                  posY += motionY;
                  posZ += motionZ;
                  float motionAdjustment = 0.99F;
                  motionX *= motionAdjustment;
                  motionY *= motionAdjustment;
                  motionZ *= motionAdjustment;
                  motionY -= item instanceof ItemBow ? 0.05 : 0.03;
                  this.drawLine3D(posX - renderPosX, posY - renderPosY, posZ - renderPosZ);
               }

               if (landingPosition != null && landingPosition.field_72313_a == Type.BLOCK) {
                  GlStateManager.func_179137_b(posX - renderPosX, posY - renderPosY, posZ - renderPosZ);
                  int side = landingPosition.field_178784_b.func_176745_a();
                  if (side == 2) {
                     GlStateManager.func_179114_b(90.0F, 1.0F, 0.0F, 0.0F);
                  } else if (side == 3) {
                     GlStateManager.func_179114_b(90.0F, 1.0F, 0.0F, 0.0F);
                  } else if (side == 4) {
                     GlStateManager.func_179114_b(90.0F, 0.0F, 0.0F, 1.0F);
                  } else if (side == 5) {
                     GlStateManager.func_179114_b(90.0F, 0.0F, 0.0F, 1.0F);
                  }

                  Cylinder c = new Cylinder();
                  GlStateManager.func_179114_b(-90.0F, 1.0F, 0.0F, 0.0F);
                  c.setDrawStyle(100011);
                  if (landingOnEntity != null) {
                     GlStateManager.func_179131_c(
                        colorPicker.getColor().getRed() / 255.0F,
                        colorPicker.getColor().getGreen() / 255.0F,
                        colorPicker.getColor().getBlue() / 255.0F,
                        colorPicker.getColor().getAlpha() / 255.0F
                     );
                     GL11.glLineWidth(2.5F);
                     c.draw(0.6F, 0.3F, 0.0F, 4, 1);
                     GL11.glLineWidth(0.1F);
                     GlStateManager.func_179131_c(
                        colorPicker.getColor().getRed() / 255.0F,
                        colorPicker.getColor().getGreen() / 255.0F,
                        colorPicker.getColor().getBlue() / 255.0F,
                        colorPicker.getColor().getAlpha() / 255.0F
                     );
                  }

                  c.draw(0.6F, 0.3F, 0.0F, 4, 1);
               }

               GL11.glEnable(3553);
               GL11.glEnable(2929);
               GL11.glDisable(3042);
               GL11.glEnable(3008);
               GL11.glDepthMask(true);
               GL11.glCullFace(1029);
               GL11.glDisable(2848);
               GL11.glHint(3154, 4352);
               GL11.glHint(3155, 4352);
               GL11.glPopMatrix();
            }
         }
      }
   }

   public void drawLine3D(double var1, double var2, double var3) {
      GL11.glVertex3d(var1, var2, var3);
   }

   List<Entity> getEntitiesWithinAABB(AxisAlignedBB bb) {
      ArrayList<Entity> list = new ArrayList<>();
      int chunkMinX = MathHelper.func_76128_c((bb.field_72340_a - 2.0) / 16.0);
      int chunkMaxX = MathHelper.func_76128_c((bb.field_72336_d + 2.0) / 16.0);
      int chunkMinZ = MathHelper.func_76128_c((bb.field_72339_c - 2.0) / 16.0);
      int chunkMaxZ = MathHelper.func_76128_c((bb.field_72334_f + 2.0) / 16.0);

      for (int x = chunkMinX; x <= chunkMaxX; x++) {
         for (int z = chunkMinZ; z <= chunkMaxZ; z++) {
            if (MixinInterface.mc.field_71441_e.func_72863_F().func_186026_b(x, z) != null) {
               MixinInterface.mc.field_71441_e.func_72964_e(x, z).func_177414_a(MixinInterface.mc.field_71439_g, bb, list, null);
            }
         }
      }

      return list;
   }
}
