package dev.futurex.futurex.module.modules.player;

import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.setting.slider.SubSlider;
import dev.futurex.futurex.util.player.InventoryUtil;
import dev.futurex.futurex.util.player.PlayerUtil;
import net.minecraft.init.Items;
import net.minecraft.item.ItemAppleGold;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.util.EnumHand;
import net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickItem;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class PacketEat extends Module {
   public static Mode mode = new Mode("Mode", "Packet", "DeSync", "Auto");
   public static SubSlider health = new SubSlider(mode, "Health", 0.0, 28.0, 36.0, 0);
   public static Slider packetSize = new Slider("Packet Iteration", 0.0, 20.0, 40.0, 0);

   public PacketEat() {
      super("PacketEat", Module.Category.PLAYER, "Allows you to eat instantly");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(packetSize);
   }

   @Override
   public void onUpdate() {
      if (mc.field_71439_g.func_184587_cr()
         && mc.field_71439_g.func_184614_ca().func_77973_b() instanceof ItemAppleGold
         && (mode.getValue() == 0 || mode.getValue() == 2)) {
         for (int i = 0; i < packetSize.getValue(); i++) {
            mc.field_71439_g.field_71174_a.func_147297_a(new CPacketPlayer());
         }

         mc.field_71439_g.func_184597_cx();
      }

      if (mode.getValue() == 2 && PlayerUtil.getHealth() <= health.getValue()) {
         InventoryUtil.switchToSlotGhost(InventoryUtil.getHotbarItemSlot(Items.field_151153_ao));
         mc.field_71439_g.field_71174_a.func_147297_a(new CPacketPlayerTryUseItem(EnumHand.MAIN_HAND));
      }
   }

   @SubscribeEvent
   public void onPlayerRightClick(RightClickItem event) {
      if (event.getItemStack().func_77973_b().equals(Items.field_151153_ao) && mode.getValue() == 1) {
         event.setCanceled(true);
         event.getItemStack().func_77973_b().func_77654_b(event.getItemStack(), event.getWorld(), event.getEntityPlayer());
      }
   }
}
