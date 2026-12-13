package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.world.Timer;
import java.util.Arrays;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLiquid;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.init.MobEffects;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Container;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.CPacketAnimation;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Scaffold extends Module {
   public static Mode mode = new Mode("Mode", "Tower", "Static");
   public static Checkbox swing = new Checkbox("Swing Arm", false);
   public static Checkbox bSwitch = new Checkbox("Switch", false);
   public static Checkbox center = new Checkbox("Center", false);
   public static Checkbox keepY = new Checkbox("KeepYLevel", false);
   public static Checkbox sprint = new Checkbox("UseSprint", true);
   public static Checkbox replenishBlocks = new Checkbox("ReplenishBlocks", true);
   public static Checkbox down = new Checkbox("Down", false);
   public static Slider expand = new Slider("Expand", 1.0, 1.0, 6.0, 0);
   private final List<Block> invalid = Arrays.asList(
      Blocks.field_150381_bn,
      Blocks.field_150460_al,
      Blocks.field_150404_cg,
      Blocks.field_150462_ai,
      Blocks.field_150447_bR,
      Blocks.field_150486_ae,
      Blocks.field_150367_z,
      Blocks.field_150350_a,
      Blocks.field_150355_j,
      Blocks.field_150353_l,
      Blocks.field_150358_i,
      Blocks.field_150356_k,
      Blocks.field_150431_aC,
      Blocks.field_150478_aa,
      Blocks.field_150467_bQ,
      Blocks.field_150421_aI,
      Blocks.field_150430_aB,
      Blocks.field_150471_bO,
      Blocks.field_150442_at,
      Blocks.field_150323_B,
      Blocks.field_150456_au,
      Blocks.field_150445_bS,
      Blocks.field_150452_aw,
      Blocks.field_150443_bT,
      Blocks.field_150337_Q,
      Blocks.field_150338_P,
      Blocks.field_150327_N,
      Blocks.field_150328_O,
      Blocks.field_150467_bQ,
      Blocks.field_150434_aF,
      Blocks.field_150468_ap,
      Blocks.field_150477_bB
   );
   private final Timer timerMotion = new Timer();
   private final Timer itemTimer = new Timer();
   private Scaffold.BlockData blockData;
   private int lastY;
   private BlockPos pos;
   private boolean teleported;

   public Scaffold() {
      super("Scaffold", Module.Category.MOVEMENT, "Rapidly places blocks underneath you");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(swing);
      this.addSetting(bSwitch);
      this.addSetting(center);
      this.addSetting(keepY);
      this.addSetting(sprint);
      this.addSetting(replenishBlocks);
      this.addSetting(down);
      this.addSetting(expand);
   }

   @Override
   public void onUpdate() {
      if (ModuleManager.getModuleByClass(Sprint.class).isEnabled()
         && (down.getValue() && MixinInterface.mc.field_71474_y.field_74311_E.func_151470_d() || !sprint.getValue())) {
         MixinInterface.mc.field_71439_g.func_70031_b(false);
         ModuleManager.getModuleByClass(Sprint.class).toggle();
      }

      if (replenishBlocks.getValue()
         && !(MixinInterface.mc.field_71439_g.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() instanceof ItemBlock)
         && this.getBlockCountHotbar() <= 0
         && this.itemTimer.passed(100L, Timer.Format.System)) {
         for (int i = 9; i < 45; i++) {
            if (MixinInterface.mc.field_71439_g.field_71069_bz.func_75139_a(i).func_75216_d()) {
               ItemStack is = MixinInterface.mc.field_71439_g.field_71069_bz.func_75139_a(i).func_75211_c();
               if (is.func_77973_b() instanceof ItemBlock && !this.invalid.contains(Block.func_149634_a(is.func_77973_b())) && i < 36) {
                  swap(getItemSlot(MixinInterface.mc.field_71439_g.field_71069_bz, is.func_77973_b()), 44);
               }
            }
         }
      }

      if (keepY.getValue()) {
         if (!isMoving(MixinInterface.mc.field_71439_g) && MixinInterface.mc.field_71474_y.field_74314_A.func_151470_d()
            || MixinInterface.mc.field_71439_g.field_70124_G
            || MixinInterface.mc.field_71439_g.field_70122_E) {
            this.lastY = MathHelper.func_76128_c(MixinInterface.mc.field_71439_g.field_70163_u);
         }
      } else {
         this.lastY = MathHelper.func_76128_c(MixinInterface.mc.field_71439_g.field_70163_u);
      }

      this.blockData = null;
      double x = MixinInterface.mc.field_71439_g.field_70165_t;
      double z = MixinInterface.mc.field_71439_g.field_70161_v;
      double y = keepY.getValue() ? this.lastY : MixinInterface.mc.field_71439_g.field_70163_u;
      double forward = MixinInterface.mc.field_71439_g.field_71158_b.field_192832_b;
      double strafe = MixinInterface.mc.field_71439_g.field_71158_b.field_78902_a;
      float yaw = MixinInterface.mc.field_71439_g.field_70177_z;
      if (!MixinInterface.mc.field_71439_g.field_70123_F) {
         double[] coords = this.getExpandCoords(x, z, forward, strafe, yaw);
         x = coords[0];
         z = coords[1];
      }

      if (this.canPlace(
         MixinInterface.mc
            .field_71441_e
            .func_180495_p(
               new BlockPos(
                  MixinInterface.mc.field_71439_g.field_70165_t,
                  MixinInterface.mc.field_71439_g.field_70163_u - (MixinInterface.mc.field_71474_y.field_74311_E.func_151470_d() && down.getValue() ? 2 : 1),
                  MixinInterface.mc.field_71439_g.field_70161_v
               )
            )
            .func_177230_c()
      )) {
         x = MixinInterface.mc.field_71439_g.field_70165_t;
         z = MixinInterface.mc.field_71439_g.field_70161_v;
      }

      BlockPos blockBelow = new BlockPos(x, y - 1.0, z);
      if (MixinInterface.mc.field_71474_y.field_74311_E.func_151470_d() && down.getValue()) {
         blockBelow = new BlockPos(x, y - 2.0, z);
      }

      this.pos = blockBelow;
      if (MixinInterface.mc.field_71441_e.func_180495_p(blockBelow).func_177230_c() == Blocks.field_150350_a) {
         this.blockData = this.getBlockData2(blockBelow);
      }

      if (this.blockData != null) {
         if (this.getBlockCountHotbar() <= 0 || !bSwitch.getValue() && !(MixinInterface.mc.field_71439_g.func_184614_ca().func_77973_b() instanceof ItemBlock)) {
            return;
         }

         int heldItem = MixinInterface.mc.field_71439_g.field_71071_by.field_70461_c;
         if (bSwitch.getValue()) {
            for (int j = 0; j < 9; j++) {
               MixinInterface.mc.field_71439_g.field_71071_by.func_70301_a(j);
               if (MixinInterface.mc.field_71439_g.field_71071_by.func_70301_a(j).func_190916_E() != 0
                  && MixinInterface.mc.field_71439_g.field_71071_by.func_70301_a(j).func_77973_b() instanceof ItemBlock
                  && !this.invalid.contains(((ItemBlock)MixinInterface.mc.field_71439_g.field_71071_by.func_70301_a(j).func_77973_b()).func_179223_d())) {
                  MixinInterface.mc.field_71439_g.field_71071_by.field_70461_c = j;
                  break;
               }
            }
         }

         if (mode.getValue() == 0) {
            if (MixinInterface.mc.field_71474_y.field_74314_A.func_151470_d()
               && MixinInterface.mc.field_71439_g.field_191988_bg == 0.0F
               && MixinInterface.mc.field_71439_g.field_70702_br == 0.0F
               && !MixinInterface.mc.field_71439_g.func_70644_a(MobEffects.field_76430_j)) {
               if (!this.teleported && center.getValue()) {
                  this.teleported = true;
                  BlockPos pos = new BlockPos(
                     MixinInterface.mc.field_71439_g.field_70165_t,
                     MixinInterface.mc.field_71439_g.field_70163_u,
                     MixinInterface.mc.field_71439_g.field_70161_v
                  );
                  MixinInterface.mc.field_71439_g.func_70107_b(pos.func_177958_n() + 0.5, pos.func_177956_o(), pos.func_177952_p() + 0.5);
               }

               if (center.getValue() && !this.teleported) {
                  return;
               }

               MixinInterface.mc.field_71439_g.field_70181_x = 0.42F;
               MixinInterface.mc.field_71439_g.field_70179_y = 0.0;
               MixinInterface.mc.field_71439_g.field_70159_w = 0.0;
               if (this.timerMotion.sleep(1500L)) {
                  MixinInterface.mc.field_71439_g.field_70181_x = -0.28;
               }
            } else {
               this.timerMotion.reset();
               if (this.teleported && center.getValue()) {
                  this.teleported = false;
               }
            }
         }

         if (MixinInterface.mc
               .field_71442_b
               .func_187099_a(
                  MixinInterface.mc.field_71439_g,
                  MixinInterface.mc.field_71441_e,
                  this.blockData.position,
                  this.blockData.face,
                  new Vec3d(
                     this.blockData.position.func_177958_n() + Math.random(),
                     this.blockData.position.func_177956_o() + Math.random(),
                     this.blockData.position.func_177952_p() + Math.random()
                  ),
                  EnumHand.MAIN_HAND
               )
            != EnumActionResult.FAIL) {
            if (swing.getValue()) {
               MixinInterface.mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            } else {
               MixinInterface.mc.field_71439_g.field_71174_a.func_147297_a(new CPacketAnimation(EnumHand.MAIN_HAND));
            }
         }

         MixinInterface.mc.field_71439_g.field_71071_by.field_70461_c = heldItem;
      }
   }

   public static void swap(int slot, int hotbarNum) {
      MixinInterface.mc
         .field_71442_b
         .func_187098_a(MixinInterface.mc.field_71439_g.field_71069_bz.field_75152_c, slot, 0, ClickType.PICKUP, MixinInterface.mc.field_71439_g);
      MixinInterface.mc
         .field_71442_b
         .func_187098_a(MixinInterface.mc.field_71439_g.field_71069_bz.field_75152_c, hotbarNum, 0, ClickType.PICKUP, MixinInterface.mc.field_71439_g);
      MixinInterface.mc
         .field_71442_b
         .func_187098_a(MixinInterface.mc.field_71439_g.field_71069_bz.field_75152_c, slot, 0, ClickType.PICKUP, MixinInterface.mc.field_71439_g);
      MixinInterface.mc.field_71442_b.func_78765_e();
   }

   public static int getItemSlot(Container container, Item item) {
      int slot = 0;

      for (int i = 9; i < 45; i++) {
         if (container.func_75139_a(i).func_75216_d()) {
            ItemStack is = container.func_75139_a(i).func_75211_c();
            if (is.func_77973_b() == item) {
               slot = i;
            }
         }
      }

      return slot;
   }

   public static boolean isMoving(EntityLivingBase entity) {
      return entity.field_191988_bg != 0.0F || entity.field_70702_br != 0.0F;
   }

   public double[] getExpandCoords(double x, double z, double forward, double strafe, float YAW) {
      BlockPos underPos = new BlockPos(
         x, MixinInterface.mc.field_71439_g.field_70163_u - (MixinInterface.mc.field_71474_y.field_74311_E.func_151470_d() && down.getValue() ? 2 : 1), z
      );
      Block underBlock = MixinInterface.mc.field_71441_e.func_180495_p(underPos).func_177230_c();
      double xCalc = -999.0;
      double zCalc = -999.0;
      double dist = 0.0;
      double expandDist = expand.getValue() * 2.0;

      while (!this.canPlace(underBlock)) {
         if (++dist > expandDist) {
            dist = expandDist;
         }

         xCalc = x + (forward * 0.45 * Math.cos(Math.toRadians(YAW + 90.0F)) + strafe * 0.45 * Math.sin(Math.toRadians(YAW + 90.0F))) * dist;
         zCalc = z + (forward * 0.45 * Math.sin(Math.toRadians(YAW + 90.0F)) - strafe * 0.45 * Math.cos(Math.toRadians(YAW + 90.0F))) * dist;
         if (dist == expandDist) {
            break;
         }

         underPos = new BlockPos(
            xCalc,
            MixinInterface.mc.field_71439_g.field_70163_u - (MixinInterface.mc.field_71474_y.field_74311_E.func_151470_d() && down.getValue() ? 2 : 1),
            zCalc
         );
         underBlock = MixinInterface.mc.field_71441_e.func_180495_p(underPos).func_177230_c();
      }

      return new double[]{xCalc, zCalc};
   }

   public boolean canPlace(Block block) {
      return (block instanceof BlockAir || block instanceof BlockLiquid)
         && MixinInterface.mc.field_71441_e != null
         && MixinInterface.mc.field_71439_g != null
         && this.pos != null
         && MixinInterface.mc.field_71441_e.func_72839_b(null, new AxisAlignedBB(this.pos)).isEmpty();
   }

   private int getBlockCountHotbar() {
      int blockCount = 0;

      for (int i = 36; i < 45; i++) {
         if (MixinInterface.mc.field_71439_g.field_71069_bz.func_75139_a(i).func_75216_d()) {
            ItemStack is = MixinInterface.mc.field_71439_g.field_71069_bz.func_75139_a(i).func_75211_c();
            Item item = is.func_77973_b();
            if (is.func_77973_b() instanceof ItemBlock && !this.invalid.contains(((ItemBlock)item).func_179223_d())) {
               blockCount += is.func_190916_E();
            }
         }
      }

      return blockCount;
   }

   private Scaffold.BlockData getBlockData2(BlockPos pos) {
      if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos.func_177982_a(0, -1, 0)).func_177230_c())) {
         return new Scaffold.BlockData(pos.func_177982_a(0, -1, 0), EnumFacing.UP);
      } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos.func_177982_a(-1, 0, 0)).func_177230_c())) {
         return new Scaffold.BlockData(pos.func_177982_a(-1, 0, 0), EnumFacing.EAST);
      } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos.func_177982_a(1, 0, 0)).func_177230_c())) {
         return new Scaffold.BlockData(pos.func_177982_a(1, 0, 0), EnumFacing.WEST);
      } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos.func_177982_a(0, 0, 1)).func_177230_c())) {
         return new Scaffold.BlockData(pos.func_177982_a(0, 0, 1), EnumFacing.NORTH);
      } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos.func_177982_a(0, 0, -1)).func_177230_c())) {
         return new Scaffold.BlockData(pos.func_177982_a(0, 0, -1), EnumFacing.SOUTH);
      } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos.func_177982_a(0, 1, 0)).func_177230_c())) {
         return new Scaffold.BlockData(pos.func_177982_a(0, 1, 0), EnumFacing.DOWN);
      } else {
         BlockPos pos2 = pos.func_177982_a(-1, 0, 0);
         if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos2.func_177982_a(0, -1, 0)).func_177230_c())) {
            return new Scaffold.BlockData(pos2.func_177982_a(0, -1, 0), EnumFacing.UP);
         } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos2.func_177982_a(0, 1, 0)).func_177230_c())) {
            return new Scaffold.BlockData(pos2.func_177982_a(0, 1, 0), EnumFacing.DOWN);
         } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos2.func_177982_a(-1, 0, 0)).func_177230_c())) {
            return new Scaffold.BlockData(pos2.func_177982_a(-1, 0, 0), EnumFacing.EAST);
         } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos2.func_177982_a(1, 0, 0)).func_177230_c())) {
            return new Scaffold.BlockData(pos2.func_177982_a(1, 0, 0), EnumFacing.WEST);
         } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos2.func_177982_a(0, 0, 1)).func_177230_c())) {
            return new Scaffold.BlockData(pos2.func_177982_a(0, 0, 1), EnumFacing.NORTH);
         } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos2.func_177982_a(0, 0, -1)).func_177230_c())) {
            return new Scaffold.BlockData(pos2.func_177982_a(0, 0, -1), EnumFacing.SOUTH);
         } else {
            BlockPos pos3 = pos.func_177982_a(1, 0, 0);
            if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos3.func_177982_a(0, -1, 0)).func_177230_c())) {
               return new Scaffold.BlockData(pos3.func_177982_a(0, -1, 0), EnumFacing.UP);
            } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos3.func_177982_a(0, 1, 0)).func_177230_c())) {
               return new Scaffold.BlockData(pos3.func_177982_a(0, 1, 0), EnumFacing.DOWN);
            } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos3.func_177982_a(-1, 0, 0)).func_177230_c())) {
               return new Scaffold.BlockData(pos3.func_177982_a(-1, 0, 0), EnumFacing.EAST);
            } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos3.func_177982_a(1, 0, 0)).func_177230_c())) {
               return new Scaffold.BlockData(pos3.func_177982_a(1, 0, 0), EnumFacing.WEST);
            } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos3.func_177982_a(0, 0, 1)).func_177230_c())) {
               return new Scaffold.BlockData(pos3.func_177982_a(0, 0, 1), EnumFacing.NORTH);
            } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos3.func_177982_a(0, 0, -1)).func_177230_c())) {
               return new Scaffold.BlockData(pos3.func_177982_a(0, 0, -1), EnumFacing.SOUTH);
            } else {
               BlockPos pos4 = pos.func_177982_a(0, 0, 1);
               if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos4.func_177982_a(0, -1, 0)).func_177230_c())) {
                  return new Scaffold.BlockData(pos4.func_177982_a(0, -1, 0), EnumFacing.UP);
               } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos4.func_177982_a(0, 1, 0)).func_177230_c())) {
                  return new Scaffold.BlockData(pos4.func_177982_a(0, 1, 0), EnumFacing.DOWN);
               } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos4.func_177982_a(-1, 0, 0)).func_177230_c())) {
                  return new Scaffold.BlockData(pos4.func_177982_a(-1, 0, 0), EnumFacing.EAST);
               } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos4.func_177982_a(1, 0, 0)).func_177230_c())) {
                  return new Scaffold.BlockData(pos4.func_177982_a(1, 0, 0), EnumFacing.WEST);
               } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos4.func_177982_a(0, 0, 1)).func_177230_c())) {
                  return new Scaffold.BlockData(pos4.func_177982_a(0, 0, 1), EnumFacing.NORTH);
               } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos4.func_177982_a(0, 0, -1)).func_177230_c())) {
                  return new Scaffold.BlockData(pos4.func_177982_a(0, 0, -1), EnumFacing.SOUTH);
               } else {
                  BlockPos pos5 = pos.func_177982_a(0, 0, -1);
                  if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos5.func_177982_a(0, -1, 0)).func_177230_c())) {
                     return new Scaffold.BlockData(pos5.func_177982_a(0, -1, 0), EnumFacing.UP);
                  } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos5.func_177982_a(0, 1, 0)).func_177230_c())) {
                     return new Scaffold.BlockData(pos5.func_177982_a(0, 1, 0), EnumFacing.DOWN);
                  } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos5.func_177982_a(-1, 0, 0)).func_177230_c())) {
                     return new Scaffold.BlockData(pos5.func_177982_a(-1, 0, 0), EnumFacing.EAST);
                  } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos5.func_177982_a(1, 0, 0)).func_177230_c())) {
                     return new Scaffold.BlockData(pos5.func_177982_a(1, 0, 0), EnumFacing.WEST);
                  } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos5.func_177982_a(0, 0, 1)).func_177230_c())) {
                     return new Scaffold.BlockData(pos5.func_177982_a(0, 0, 1), EnumFacing.NORTH);
                  } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos5.func_177982_a(0, 0, -1)).func_177230_c())) {
                     return new Scaffold.BlockData(pos5.func_177982_a(0, 0, -1), EnumFacing.SOUTH);
                  } else {
                     BlockPos pos6 = pos.func_177982_a(-2, 0, 0);
                     if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos2.func_177982_a(0, -1, 0)).func_177230_c())) {
                        return new Scaffold.BlockData(pos2.func_177982_a(0, -1, 0), EnumFacing.UP);
                     } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos2.func_177982_a(0, 1, 0)).func_177230_c())) {
                        return new Scaffold.BlockData(pos2.func_177982_a(0, 1, 0), EnumFacing.DOWN);
                     } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos2.func_177982_a(-1, 0, 0)).func_177230_c())) {
                        return new Scaffold.BlockData(pos2.func_177982_a(-1, 0, 0), EnumFacing.EAST);
                     } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos2.func_177982_a(1, 0, 0)).func_177230_c())) {
                        return new Scaffold.BlockData(pos2.func_177982_a(1, 0, 0), EnumFacing.WEST);
                     } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos2.func_177982_a(0, 0, 1)).func_177230_c())) {
                        return new Scaffold.BlockData(pos2.func_177982_a(0, 0, 1), EnumFacing.NORTH);
                     } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos2.func_177982_a(0, 0, -1)).func_177230_c())) {
                        return new Scaffold.BlockData(pos2.func_177982_a(0, 0, -1), EnumFacing.SOUTH);
                     } else {
                        BlockPos pos7 = pos.func_177982_a(2, 0, 0);
                        if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos3.func_177982_a(0, -1, 0)).func_177230_c())) {
                           return new Scaffold.BlockData(pos3.func_177982_a(0, -1, 0), EnumFacing.UP);
                        } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos3.func_177982_a(0, 1, 0)).func_177230_c())) {
                           return new Scaffold.BlockData(pos3.func_177982_a(0, 1, 0), EnumFacing.DOWN);
                        } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos3.func_177982_a(-1, 0, 0)).func_177230_c())) {
                           return new Scaffold.BlockData(pos3.func_177982_a(-1, 0, 0), EnumFacing.EAST);
                        } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos3.func_177982_a(1, 0, 0)).func_177230_c())) {
                           return new Scaffold.BlockData(pos3.func_177982_a(1, 0, 0), EnumFacing.WEST);
                        } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos3.func_177982_a(0, 0, 1)).func_177230_c())) {
                           return new Scaffold.BlockData(pos3.func_177982_a(0, 0, 1), EnumFacing.NORTH);
                        } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos3.func_177982_a(0, 0, -1)).func_177230_c())) {
                           return new Scaffold.BlockData(pos3.func_177982_a(0, 0, -1), EnumFacing.SOUTH);
                        } else {
                           BlockPos pos8 = pos.func_177982_a(0, 0, 2);
                           if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos4.func_177982_a(0, -1, 0)).func_177230_c())) {
                              return new Scaffold.BlockData(pos4.func_177982_a(0, -1, 0), EnumFacing.UP);
                           } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos4.func_177982_a(0, 1, 0)).func_177230_c())) {
                              return new Scaffold.BlockData(pos4.func_177982_a(0, 1, 0), EnumFacing.DOWN);
                           } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos4.func_177982_a(-1, 0, 0)).func_177230_c())) {
                              return new Scaffold.BlockData(pos4.func_177982_a(-1, 0, 0), EnumFacing.EAST);
                           } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos4.func_177982_a(1, 0, 0)).func_177230_c())) {
                              return new Scaffold.BlockData(pos4.func_177982_a(1, 0, 0), EnumFacing.WEST);
                           } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos4.func_177982_a(0, 0, 1)).func_177230_c())) {
                              return new Scaffold.BlockData(pos4.func_177982_a(0, 0, 1), EnumFacing.NORTH);
                           } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos4.func_177982_a(0, 0, -1)).func_177230_c())) {
                              return new Scaffold.BlockData(pos4.func_177982_a(0, 0, -1), EnumFacing.SOUTH);
                           } else {
                              BlockPos pos9 = pos.func_177982_a(0, 0, -2);
                              if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos5.func_177982_a(0, -1, 0)).func_177230_c())) {
                                 return new Scaffold.BlockData(pos5.func_177982_a(0, -1, 0), EnumFacing.UP);
                              } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos5.func_177982_a(0, 1, 0)).func_177230_c())) {
                                 return new Scaffold.BlockData(pos5.func_177982_a(0, 1, 0), EnumFacing.DOWN);
                              } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos5.func_177982_a(-1, 0, 0)).func_177230_c())) {
                                 return new Scaffold.BlockData(pos5.func_177982_a(-1, 0, 0), EnumFacing.EAST);
                              } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos5.func_177982_a(1, 0, 0)).func_177230_c())) {
                                 return new Scaffold.BlockData(pos5.func_177982_a(1, 0, 0), EnumFacing.WEST);
                              } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos5.func_177982_a(0, 0, 1)).func_177230_c())) {
                                 return new Scaffold.BlockData(pos5.func_177982_a(0, 0, 1), EnumFacing.NORTH);
                              } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos5.func_177982_a(0, 0, -1)).func_177230_c())) {
                                 return new Scaffold.BlockData(pos5.func_177982_a(0, 0, -1), EnumFacing.SOUTH);
                              } else {
                                 BlockPos pos10 = pos.func_177982_a(0, -1, 0);
                                 if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos10.func_177982_a(0, -1, 0)).func_177230_c())) {
                                    return new Scaffold.BlockData(pos10.func_177982_a(0, -1, 0), EnumFacing.UP);
                                 } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos10.func_177982_a(0, 1, 0)).func_177230_c())
                                    )
                                  {
                                    return new Scaffold.BlockData(pos10.func_177982_a(0, 1, 0), EnumFacing.DOWN);
                                 } else if (!this.invalid
                                    .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos10.func_177982_a(-1, 0, 0)).func_177230_c())) {
                                    return new Scaffold.BlockData(pos10.func_177982_a(-1, 0, 0), EnumFacing.EAST);
                                 } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos10.func_177982_a(1, 0, 0)).func_177230_c())
                                    )
                                  {
                                    return new Scaffold.BlockData(pos10.func_177982_a(1, 0, 0), EnumFacing.WEST);
                                 } else if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos10.func_177982_a(0, 0, 1)).func_177230_c())
                                    )
                                  {
                                    return new Scaffold.BlockData(pos10.func_177982_a(0, 0, 1), EnumFacing.NORTH);
                                 } else if (!this.invalid
                                    .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos10.func_177982_a(0, 0, -1)).func_177230_c())) {
                                    return new Scaffold.BlockData(pos10.func_177982_a(0, 0, -1), EnumFacing.SOUTH);
                                 } else {
                                    BlockPos pos11 = pos10.func_177982_a(1, 0, 0);
                                    if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos11.func_177982_a(0, -1, 0)).func_177230_c())) {
                                       return new Scaffold.BlockData(pos11.func_177982_a(0, -1, 0), EnumFacing.UP);
                                    } else if (!this.invalid
                                       .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos11.func_177982_a(0, 1, 0)).func_177230_c())) {
                                       return new Scaffold.BlockData(pos11.func_177982_a(0, 1, 0), EnumFacing.DOWN);
                                    } else if (!this.invalid
                                       .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos11.func_177982_a(-1, 0, 0)).func_177230_c())) {
                                       return new Scaffold.BlockData(pos11.func_177982_a(-1, 0, 0), EnumFacing.EAST);
                                    } else if (!this.invalid
                                       .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos11.func_177982_a(1, 0, 0)).func_177230_c())) {
                                       return new Scaffold.BlockData(pos11.func_177982_a(1, 0, 0), EnumFacing.WEST);
                                    } else if (!this.invalid
                                       .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos11.func_177982_a(0, 0, 1)).func_177230_c())) {
                                       return new Scaffold.BlockData(pos11.func_177982_a(0, 0, 1), EnumFacing.NORTH);
                                    } else if (!this.invalid
                                       .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos11.func_177982_a(0, 0, -1)).func_177230_c())) {
                                       return new Scaffold.BlockData(pos11.func_177982_a(0, 0, -1), EnumFacing.SOUTH);
                                    } else {
                                       BlockPos pos12 = pos10.func_177982_a(-1, 0, 0);
                                       if (!this.invalid.contains(MixinInterface.mc.field_71441_e.func_180495_p(pos12.func_177982_a(0, -1, 0)).func_177230_c())
                                          )
                                        {
                                          return new Scaffold.BlockData(pos12.func_177982_a(0, -1, 0), EnumFacing.UP);
                                       } else if (!this.invalid
                                          .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos12.func_177982_a(0, 1, 0)).func_177230_c())) {
                                          return new Scaffold.BlockData(pos12.func_177982_a(0, 1, 0), EnumFacing.DOWN);
                                       } else if (!this.invalid
                                          .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos12.func_177982_a(-1, 0, 0)).func_177230_c())) {
                                          return new Scaffold.BlockData(pos12.func_177982_a(-1, 0, 0), EnumFacing.EAST);
                                       } else if (!this.invalid
                                          .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos12.func_177982_a(1, 0, 0)).func_177230_c())) {
                                          return new Scaffold.BlockData(pos12.func_177982_a(1, 0, 0), EnumFacing.WEST);
                                       } else if (!this.invalid
                                          .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos12.func_177982_a(0, 0, 1)).func_177230_c())) {
                                          return new Scaffold.BlockData(pos12.func_177982_a(0, 0, 1), EnumFacing.NORTH);
                                       } else if (!this.invalid
                                          .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos12.func_177982_a(0, 0, -1)).func_177230_c())) {
                                          return new Scaffold.BlockData(pos12.func_177982_a(0, 0, -1), EnumFacing.SOUTH);
                                       } else {
                                          BlockPos pos13 = pos10.func_177982_a(0, 0, 1);
                                          if (!this.invalid
                                             .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos13.func_177982_a(0, -1, 0)).func_177230_c())) {
                                             return new Scaffold.BlockData(pos13.func_177982_a(0, -1, 0), EnumFacing.UP);
                                          } else if (!this.invalid
                                             .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos13.func_177982_a(-1, 0, 0)).func_177230_c())) {
                                             return new Scaffold.BlockData(pos13.func_177982_a(-1, 0, 0), EnumFacing.EAST);
                                          } else if (!this.invalid
                                             .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos13.func_177982_a(0, 1, 0)).func_177230_c())) {
                                             return new Scaffold.BlockData(pos13.func_177982_a(0, 1, 0), EnumFacing.DOWN);
                                          } else if (!this.invalid
                                             .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos13.func_177982_a(1, 0, 0)).func_177230_c())) {
                                             return new Scaffold.BlockData(pos13.func_177982_a(1, 0, 0), EnumFacing.WEST);
                                          } else if (!this.invalid
                                             .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos13.func_177982_a(0, 0, 1)).func_177230_c())) {
                                             return new Scaffold.BlockData(pos13.func_177982_a(0, 0, 1), EnumFacing.NORTH);
                                          } else if (!this.invalid
                                             .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos13.func_177982_a(0, 0, -1)).func_177230_c())) {
                                             return new Scaffold.BlockData(pos13.func_177982_a(0, 0, -1), EnumFacing.SOUTH);
                                          } else {
                                             BlockPos pos14 = pos10.func_177982_a(0, 0, -1);
                                             if (!this.invalid
                                                .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos14.func_177982_a(0, -1, 0)).func_177230_c())) {
                                                return new Scaffold.BlockData(pos14.func_177982_a(0, -1, 0), EnumFacing.UP);
                                             } else if (!this.invalid
                                                .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos14.func_177982_a(0, 1, 0)).func_177230_c())) {
                                                return new Scaffold.BlockData(pos14.func_177982_a(0, 1, 0), EnumFacing.DOWN);
                                             } else if (!this.invalid
                                                .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos14.func_177982_a(-1, 0, 0)).func_177230_c())) {
                                                return new Scaffold.BlockData(pos14.func_177982_a(-1, 0, 0), EnumFacing.EAST);
                                             } else if (!this.invalid
                                                .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos14.func_177982_a(1, 0, 0)).func_177230_c())) {
                                                return new Scaffold.BlockData(pos14.func_177982_a(1, 0, 0), EnumFacing.WEST);
                                             } else if (!this.invalid
                                                .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos14.func_177982_a(0, 0, 1)).func_177230_c())) {
                                                return new Scaffold.BlockData(pos14.func_177982_a(0, 0, 1), EnumFacing.NORTH);
                                             } else {
                                                return !this.invalid
                                                      .contains(MixinInterface.mc.field_71441_e.func_180495_p(pos14.func_177982_a(0, 0, -1)).func_177230_c())
                                                   ? new Scaffold.BlockData(pos14.func_177982_a(0, 0, -1), EnumFacing.SOUTH)
                                                   : null;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static class BlockData {
      public BlockPos position;
      public EnumFacing face;

      public BlockData(BlockPos position, EnumFacing face) {
         this.position = position;
         this.face = face;
      }
   }
}
