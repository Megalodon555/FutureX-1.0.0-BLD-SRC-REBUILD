package dev.futurex.futurex.module.modules.combat;

import dev.futurex.futurex.event.events.packet.PacketSendEvent;
import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.util.world.Timer;
import java.util.Objects;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraft.network.play.client.CPacketUseEntity;
import net.minecraft.network.play.client.CPacketPlayer.Position;
import net.minecraft.network.play.client.CPacketUseEntity.Action;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Criticals extends Module {
   public static Mode mode = new Mode("Mode", "Packet", "Strict", "Jump", "MiniJump");
   public static Checkbox pause = new Checkbox("Pause", true);
   public static SubCheckbox crystalTarget = new SubCheckbox(pause, "Crystal", false);
   public static SubCheckbox auraNotEnabled = new SubCheckbox(pause, "Aura Only", false);
   public static SubCheckbox whenFalling = new SubCheckbox(pause, "When Falling", true);
   public static SubCheckbox waterPause = new SubCheckbox(pause, "When in Liquid", true);
   Timer critTimer = new Timer();

   public Criticals() {
      super("Criticals", Module.Category.COMBAT, "Makes every attack a critical");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(pause);
   }

   @SubscribeEvent
   public void onPacketSend(PacketSendEvent event) {
      if (event.getPacket() instanceof CPacketUseEntity
         && ((CPacketUseEntity)event.getPacket()).func_149565_c() == Action.ATTACK
         && mc.field_71439_g.field_70122_E
         && ((CPacketUseEntity)event.getPacket()).func_149564_a(mc.field_71441_e) != null) {
         if (mc.field_71439_g.field_70143_R > 4.0F && whenFalling.getValue()) {
            return;
         }

         if ((mc.field_71439_g.func_180799_ab() || mc.field_71439_g.func_70090_H()) && waterPause.getValue()) {
            return;
         }

         if (auraNotEnabled.getValue() && !ModuleManager.getModuleByName("Aura").isEnabled()) {
            return;
         }

         if (((CPacketUseEntity)event.getPacket()).func_149564_a(mc.field_71441_e) instanceof EntityEnderCrystal && crystalTarget.getValue()) {
            return;
         }

         switch (mode.getValue()) {
            case 0:
               mc.field_71439_g
                  .field_71174_a
                  .func_147297_a(new Position(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + 0.1F, mc.field_71439_g.field_70161_v, false));
               mc.field_71439_g
                  .field_71174_a
                  .func_147297_a(new Position(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u, mc.field_71439_g.field_70161_v, false));
               mc.field_71439_g.field_71174_a.func_147297_a(new CPacketPlayer());
               mc.field_71439_g.func_71009_b(Objects.requireNonNull(((CPacketUseEntity)event.getPacket()).func_149564_a(mc.field_71441_e)));
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            default:
               break;
            case 2:
               if (this.critTimer.passed(1000L, Timer.Format.System)) {
                  mc.field_71439_g
                     .field_71174_a
                     .func_147297_a(new Position(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + 0.11, mc.field_71439_g.field_70161_v, false));
                  mc.field_71439_g
                     .field_71174_a
                     .func_147297_a(
                        new Position(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + 0.1100013579, mc.field_71439_g.field_70161_v, false)
                     );
                  mc.field_71439_g
                     .field_71174_a
                     .func_147297_a(
                        new Position(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + 1.3579E-6, mc.field_71439_g.field_70161_v, false)
                     );
                  mc.field_71439_g.field_71174_a.func_147297_a(new CPacketPlayer());
                  mc.field_71439_g.func_71009_b(Objects.requireNonNull(((CPacketUseEntity)event.getPacket()).func_149564_a(mc.field_71441_e)));
                  this.critTimer.reset();
               }
               break;
            case 8:
               mc.field_71439_g.func_70664_aZ();
               break;
            case 9:
               mc.field_71439_g.func_70664_aZ();
               mc.field_71439_g.field_70181_x /= 2.0;
         }
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
