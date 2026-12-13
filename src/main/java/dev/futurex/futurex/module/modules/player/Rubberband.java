package dev.futurex.futurex.module.modules.player;

import dev.futurex.futurex.managers.notification.Notification;
import dev.futurex.futurex.managers.notification.NotificationManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import net.minecraft.network.play.client.CPacketPlayer.Position;
import net.minecraft.util.math.BlockPos;

public class Rubberband extends Module {
   public static Mode mode = new Mode("Mode", "Teleport", "Jump", "Packet", "Explosion");
   public static Slider distance = new Slider("Distance", 0.0, 4.0, 20.0, 1);
   BlockPos preRubberbandPos;

   public Rubberband() {
      super("Rubberband", Module.Category.PLAYER, "Triggers a manual rubberband");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(distance);
   }

   @Override
   public void onEnable() {
      if (!this.nullCheck()) {
         this.preRubberbandPos = new BlockPos(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u, mc.field_71439_g.field_70161_v);
      }
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (mc.field_71439_g.func_174818_b(this.preRubberbandPos) <= Math.pow(distance.getValue(), 2.0)) {
            NotificationManager.addNotification(new Notification("Move " + distance.getValue() + " blocks to trigger a rubberband!", Notification.Type.Info));
         }

         if (mc.field_71439_g.func_174818_b(this.preRubberbandPos) > Math.pow(distance.getValue(), 2.0)) {
            switch (mode.getValue()) {
               case 0:
                  mc.field_71439_g.func_70107_b(this.preRubberbandPos.field_177962_a, mc.field_71439_g.field_70167_r, mc.field_71439_g.field_70166_s);
                  break;
               case 1:
                  mc.field_71439_g.func_70664_aZ();
                  mc.field_71439_g.func_70664_aZ();
                  break;
               case 2:
                  mc.field_71439_g
                     .field_71174_a
                     .func_147297_a(new Position(mc.field_71439_g.field_70169_q, mc.field_71439_g.field_70167_r, mc.field_71439_g.field_70166_s, true));
                  break;
               case 3:
                  mc.field_71441_e
                     .func_72876_a(null, mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u, mc.field_71439_g.field_70161_v, 6.0F, true);
            }
         }
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
