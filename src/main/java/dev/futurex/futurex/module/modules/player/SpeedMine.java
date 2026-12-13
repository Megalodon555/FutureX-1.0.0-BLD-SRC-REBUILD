package dev.futurex.futurex.module.modules.player;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.util.render.RenderUtil;
import dev.futurex.futurex.util.render.builder.RenderBuilder;
import dev.futurex.futurex.util.world.BlockUtil;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.init.MobEffects;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketPlayerDigging.Action;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class SpeedMine extends Module {
   public static Mode mode = new Mode("Mode", "Packet", "Damage", "Creative", "Instant", "Delay", "Vanilla", "Fake");
   public static Mode renderMode = new Mode("Render Mode", "Claw", "Fill", "Outline", "Both");
   public static Checkbox color = new Checkbox("Color", true);
   public static ColorPicker colorPicker = new ColorPicker(color, "Color Picker", new Color(119, 0, 255, 255));
   List<BlockPos> renderBlocks = new ArrayList<>();

   public SpeedMine() {
      super("SpeedMine", Module.Category.PLAYER, "Allows you to mine faster");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(renderMode);
      this.addSetting(color);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         this.renderBlocks.removeIf(blockPos -> BlockUtil.getBlockResistance(blockPos) == BlockUtil.BlockResistance.Blank);
         if ((
               BlockUtil.getBlockResistance(mc.field_71476_x.func_178782_a()) == BlockUtil.BlockResistance.Breakable
                  || BlockUtil.getBlockResistance(mc.field_71476_x.func_178782_a()) == BlockUtil.BlockResistance.Resistant
            )
            && mc.field_71442_b.field_78778_j) {
            switch (mode.getValue()) {
               case 0:
                  this.renderBlocks.add(mc.field_71476_x.func_178782_a());
                  mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
                  mc.field_71439_g
                     .field_71174_a
                     .func_147297_a(new CPacketPlayerDigging(Action.START_DESTROY_BLOCK, mc.field_71476_x.func_178782_a(), mc.field_71476_x.field_178784_b));
                  mc.field_71439_g
                     .field_71174_a
                     .func_147297_a(new CPacketPlayerDigging(Action.STOP_DESTROY_BLOCK, mc.field_71476_x.func_178782_a(), mc.field_71476_x.field_178784_b));
                  break;
               case 1:
                  if (mc.field_71442_b.field_78770_f >= 0.5F) {
                     mc.field_71442_b.field_78770_f = 1.0F;
                  }
                  break;
               case 2:
                  mc.field_71442_b.field_78770_f = 1.0F;
                  break;
               case 3:
                  mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
                  mc.field_71439_g
                     .field_71174_a
                     .func_147297_a(new CPacketPlayerDigging(Action.START_DESTROY_BLOCK, mc.field_71476_x.func_178782_a(), mc.field_71476_x.field_178784_b));
                  mc.field_71439_g
                     .field_71174_a
                     .func_147297_a(new CPacketPlayerDigging(Action.STOP_DESTROY_BLOCK, mc.field_71476_x.func_178782_a(), mc.field_71476_x.field_178784_b));
                  mc.field_71442_b.func_187103_a(mc.field_71476_x.func_178782_a());
                  mc.field_71441_e.func_175698_g(mc.field_71476_x.func_178782_a());
                  break;
               case 4:
                  mc.field_71442_b.field_78781_i = 0;
                  break;
               case 5:
                  mc.field_71439_g.func_70690_d(new PotionEffect(new PotionEffect(MobEffects.field_76422_e, 10000, 1, false, false)));
                  break;
               case 6:
                  mc.field_71441_e.func_175698_g(mc.field_71476_x.func_178782_a());
            }
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent eventRender) {
      if (!this.nullCheck()) {
         for (BlockPos renderBlock : this.renderBlocks) {
            switch (renderMode.getValue()) {
               case 0:
                  RenderUtil.drawBoxBlockPos(renderBlock, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Claw);
                  break;
               case 1:
                  RenderUtil.drawBoxBlockPos(
                     renderBlock,
                     0.0,
                     0.0,
                     0.0,
                     new Color(colorPicker.getRed(), colorPicker.getGreen(), colorPicker.getBlue(), 144),
                     RenderBuilder.RenderMode.Outline
                  );
                  break;
               case 2:
                  RenderUtil.drawBoxBlockPos(renderBlock, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Fill);
                  break;
               case 3:
                  RenderUtil.drawBoxBlockPos(renderBlock, 0.0, 0.0, 0.0, colorPicker.getColor(), RenderBuilder.RenderMode.Both);
            }
         }
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
