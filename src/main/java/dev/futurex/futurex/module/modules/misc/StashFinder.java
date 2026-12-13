package dev.futurex.futurex.module.modules.misc;

import dev.futurex.futurex.event.events.packet.PacketReceiveEvent;
import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.managers.config.ConfigManager;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.module.modules.movement.ElytraFlight;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.SubSlider;
import dev.futurex.futurex.util.client.MessageUtil;
import dev.futurex.futurex.util.player.rotation.RotationUtil;
import dev.futurex.futurex.util.render.RenderUtil;
import java.awt.Color;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.init.SoundEvents;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketChunkData;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class StashFinder extends Module {
   public static Mode mode = new Mode("Mode", "Find", "Log", "Both");
   public static Checkbox chests = new Checkbox("Chests", true);
   public static Checkbox shulkers = new Checkbox("Shulkers", true);
   public static Checkbox rotate = new Checkbox("Rotate", true);
   public static SubSlider delay = new SubSlider(rotate, "Delay Before Rotate", 0.0, 120.0, 600.0, 0);
   dev.futurex.futurex.util.world.Timer timer = new dev.futurex.futurex.util.world.Timer();
   private boolean stop = false;

   public StashFinder() {
      super("StashFinder", Module.Category.MISC, "Automatically finds stashes and logs them");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(chests);
      this.addSetting(shulkers);
      this.addSetting(rotate);
   }

   @Override
   public void onEnable() {
      if (!this.nullCheck()) {
         if (!mc.field_71439_g.func_184613_cA()) {
            MessageUtil.sendClientMessage("You are not elytra flying!");
            this.disable();
         } else if (!ModuleManager.getModuleByName("ElytraFlight").isEnabled()) {
            MessageUtil.sendClientMessage("Enable the module ElytraFlight!");
            this.toggle();
         } else {
            try {
               File stashLog = new File(ConfigManager.config.getAbsolutePath(), "StashFinder.txt");
               BufferedWriter bw = new BufferedWriter(new FileWriter(stashLog));
               bw.write(mc.func_147104_D() != null ? mc.func_147104_D().field_78845_b : "Singleplayer");
               bw.write("\r\n");
               bw.close();
            } catch (IOException var3) {
               var3.printStackTrace();
            }
         }
      }
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (mc.field_71439_g.func_184613_cA()) {
            if (rotate.getValue() && this.timer.passed((long)(1000.0 * delay.getValue()), dev.futurex.futurex.util.world.Timer.Format.System)) {
               MessageUtil.sendClientMessage("No stashes found! Rotated you 90 degrees!");
            }

            mc.field_71439_g.field_70177_z += 90.0F;
            this.timer.reset();
            RotationUtil.resetYaw(ElytraFlight.rotationNCP.getValue());
            if (mc.field_71439_g.field_70163_u <= 120.0) {
               KeyBinding.func_74510_a(mc.field_71474_y.field_74314_A.func_151463_i(), true);
            }

            KeyBinding.func_74510_a(mc.field_71474_y.field_74351_w.func_151463_i(), true);
         }

         if (this.stop && (mode.getValue() == 0 || mode.getValue() == 2)) {
            this.disable();
            ModuleManager.getModuleByName("ElytraFlight").disable();
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent renderEvent) {
      mc.field_71460_t.func_78479_a(renderEvent.getPartialTicks(), 0);
      Vec3d forward = new Vec3d(0.0, 0.0, 1.0)
         .func_178789_a(-((float)Math.toRadians(mc.field_71439_g.field_70125_A)))
         .func_178785_b(-((float)Math.toRadians(mc.field_71439_g.field_70177_z)));
      RenderUtil.drawLine3D(
         (float)forward.field_72450_a,
         (float)forward.field_72448_b + mc.field_71439_g.func_70047_e(),
         (float)forward.field_72449_c,
         (float)forward.field_72450_a,
         (float)forward.field_72448_b + mc.field_71439_g.func_70047_e(),
         (float)(forward.field_72449_c + 100.0),
         3.0F,
         new Color(0, 255, 0)
      );
      mc.field_71460_t.func_78479_a(renderEvent.getPartialTicks(), 0);
   }

   @SubscribeEvent
   public void onPacketRecieve(PacketReceiveEvent event) {
      if (event.getPacket() instanceof SPacketChunkData) {
         SPacketChunkData chunkPacket = (SPacketChunkData)event.getPacket();
         int chest = 0;
         int shulker = 0;

         for (NBTTagCompound nbtTagCompound : chunkPacket.func_189554_f()) {
            String id = nbtTagCompound.func_74779_i("id");
            if (id.equals("minecraft:chest") && chests.getValue()) {
               chest++;
            } else if (id.equals("minecraft:shulker_box") && shulkers.getValue()) {
               shulker++;
            }
         }

         this.notifyPlayer(chunkPacket.func_149273_e() * 16, chunkPacket.func_149271_f() * 16, chest, shulker);
      }
   }

   public void notifyPlayer(int x, int y, int chest, int shulker) {
      if (mode.getValue() == 0) {
         this.stop = true;
      }

      mc.func_147118_V().func_147682_a(PositionedSoundRecord.func_194007_a(SoundEvents.field_187604_bf, 1.0F, 1.0F));
      if (chest > 0) {
         MessageUtil.sendClientMessage("Found " + chest + " chests at " + x + " " + y + "!");
      }

      if (shulker > 0) {
         MessageUtil.sendClientMessage("Found " + shulker + " shulkers at " + x + " " + y + "!");
      }

      if (mode.getValue() == 1 || mode.getValue() == 2) {
         try {
            File stashLog = new File(ConfigManager.config.getAbsolutePath(), "StashFinder.txt");
            BufferedWriter bw = new BufferedWriter(new FileWriter(stashLog));
            bw.write("x:" + x);
            bw.write("\r\n");
            bw.write("y:" + y);
            bw.write("\r\n");
            bw.write("Chests:" + chest);
            bw.write("\r\n");
            bw.write("Shulkers:" + shulker);
            bw.write("\r\n");
            bw.write("\r\n");
            bw.close();
         } catch (IOException var7) {
            var7.printStackTrace();
         }
      }
   }
}
