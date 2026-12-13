package dev.futurex.futurex.module.modules.player;

import dev.futurex.futurex.event.events.packet.PacketReceiveEvent;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.util.player.rotation.RotationUtil;
import net.minecraft.network.play.client.CPacketPlayer.Rotation;
import net.minecraft.network.play.server.SPacketPlayerPosLook;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class NoRotate extends Module {
   public static Checkbox strict = new Checkbox("Strict", false);

   public NoRotate() {
      super("NoRotate", Module.Category.PLAYER, "Prevents the server from rotating you");
   }

   @Override
   public void setup() {
      this.addSetting(strict);
   }

   @SubscribeEvent
   public void onPacketReceive(PacketReceiveEvent event) {
      if (event.getPacket() instanceof SPacketPlayerPosLook) {
         ((SPacketPlayerPosLook)event.getPacket()).field_148936_d = mc.field_71439_g.field_70177_z;
         ((SPacketPlayerPosLook)event.getPacket()).field_148937_e = mc.field_71439_g.field_70125_A;
         float lastYaw = ((SPacketPlayerPosLook)event.getPacket()).field_148936_d;
         float lastPitch = ((SPacketPlayerPosLook)event.getPacket()).field_148937_e;
         if (strict.getValue()) {
            mc.field_71439_g
               .field_71174_a
               .func_147297_a(
                  new Rotation(
                     ((SPacketPlayerPosLook)event.getPacket()).field_148936_d,
                     ((SPacketPlayerPosLook)event.getPacket()).field_148937_e,
                     mc.field_71439_g.field_70122_E
                  )
               );

            for (int i = 0; i <= 3; i++) {
               lastYaw = RotationUtil.calculateAngle(lastYaw, mc.field_71439_g.field_70177_z);
               lastPitch = RotationUtil.calculateAngle(lastPitch, mc.field_71439_g.field_70125_A);
               mc.field_71439_g
                  .field_71174_a
                  .func_147297_a(
                     new Rotation(
                        RotationUtil.calculateAngle(lastYaw, mc.field_71439_g.field_70177_z),
                        RotationUtil.calculateAngle(lastPitch, mc.field_71439_g.field_70125_A),
                        mc.field_71439_g.field_70122_E
                     )
                  );
            }

            mc.field_71439_g
               .field_71174_a
               .func_147297_a(new Rotation(mc.field_71439_g.field_70177_z, mc.field_71439_g.field_70125_A, mc.field_71439_g.field_70122_E));
         }
      }
   }
}
