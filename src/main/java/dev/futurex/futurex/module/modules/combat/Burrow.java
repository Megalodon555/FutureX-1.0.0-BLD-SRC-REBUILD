package dev.futurex.futurex.module.modules.combat;

import dev.futurex.futurex.managers.notification.Notification;
import dev.futurex.futurex.managers.notification.NotificationManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.util.player.InventoryUtil;
import dev.futurex.futurex.util.world.BlockUtil;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.CPacketPlayer.Position;
import net.minecraft.util.math.BlockPos;

public class Burrow extends Module {
   public static Mode mode = new Mode("Mode", "Rubberband", "Teleport", "Clip");
   public static Checkbox rotate = new Checkbox("Rotate", true);
   public static Checkbox instant = new Checkbox("Instant", true);
   public static Checkbox centerPlayer = new Checkbox("Center", false);
   public static Checkbox silent = new Checkbox("Silent", false);
   public static Checkbox onGround = new Checkbox("On Ground", false);
   BlockPos originalPos;

   public Burrow() {
      super("Burrow", Module.Category.COMBAT, "Rubberbands you into a block");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(rotate);
      this.addSetting(instant);
      this.addSetting(centerPlayer);
      this.addSetting(silent);
      this.addSetting(onGround);
   }

   @Override
   public void onEnable() {
      if (!this.nullCheck()) {
         this.originalPos = new BlockPos(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u, mc.field_71439_g.field_70161_v);
         NotificationManager.addNotification(new Notification("Attempting to trigger a rubberband!", Notification.Type.Info));
         if (silent.getValue()) {
            mc.field_71428_T.field_194149_e = 1.0F;
         }

         mc.field_71439_g
            .field_71174_a
            .func_147297_a(
               new Position(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + 0.41999998688698, mc.field_71439_g.field_70161_v, true)
            );
         mc.field_71439_g
            .field_71174_a
            .func_147297_a(
               new Position(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + 0.7531999805211997, mc.field_71439_g.field_70161_v, true)
            );
         mc.field_71439_g
            .field_71174_a
            .func_147297_a(
               new Position(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + 1.00133597911214, mc.field_71439_g.field_70161_v, true)
            );
         mc.field_71439_g
            .field_71174_a
            .func_147297_a(
               new Position(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + 1.16610926093821, mc.field_71439_g.field_70161_v, true)
            );
         mc.field_71439_g.func_70107_b(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + 1.16610926093821, mc.field_71439_g.field_70161_v);
         InventoryUtil.switchToSlot(Blocks.field_150343_Z);
         BlockUtil.placeBlock(this.originalPos, rotate.getValue(), false, true, false, true, false);
         mc.field_71439_g.func_70107_b(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u - 1.16610926093821, mc.field_71439_g.field_70161_v);
         mc.field_71439_g
            .field_71174_a
            .func_147297_a(new Position(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + 7.0, mc.field_71439_g.field_70161_v, true));
         this.disable();
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
