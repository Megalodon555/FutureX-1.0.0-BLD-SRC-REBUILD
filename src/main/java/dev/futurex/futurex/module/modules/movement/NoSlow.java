package dev.futurex.futurex.module.modules.movement;

import dev.futurex.futurex.gui.main.GUIScreen;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.setting.mode.Mode;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPotion;
import net.minecraft.network.play.client.CPacketEntityAction;
import net.minecraft.network.play.client.CPacketEntityAction.Action;
import net.minecraftforge.client.event.InputUpdateEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.input.Keyboard;

public class NoSlow extends Module {
   public static Mode mode = new Mode("Mode", "Normal", "2b2t");
   public static Checkbox inventoryMove = new Checkbox("Inventory Move", true);
   public static SubCheckbox guiMove = new SubCheckbox(inventoryMove, "Custom GUI's", true);
   boolean sneaking;

   public NoSlow() {
      super("NoSlow", Module.Category.MOVEMENT, "Allows you to move at normal speeds when using an item");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(inventoryMove);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         if (mode.getValue() == 1) {
            Item item = MixinInterface.mc.field_71439_g.func_184607_cu().func_77973_b();
            if (this.sneaking
               && (
                  !MixinInterface.mc.field_71439_g.func_184587_cr() && item instanceof ItemFood
                     || item instanceof ItemBow
                     || item instanceof ItemPotion
                     || !(item instanceof ItemFood)
                     || !(item instanceof ItemBow)
                     || !(item instanceof ItemPotion)
               )) {
               MixinInterface.mc.field_71439_g.field_71174_a.func_147297_a(new CPacketEntityAction(MixinInterface.mc.field_71439_g, Action.STOP_SNEAKING));
               this.sneaking = false;
            }
         }

         if (MixinInterface.mc.field_71462_r != null && !(MixinInterface.mc.field_71462_r instanceof GuiChat) && inventoryMove.getValue()) {
            if (MixinInterface.mc.field_71462_r instanceof GUIScreen && !guiMove.getValue()) {
               return;
            }

            if (Keyboard.isKeyDown(200)) {
               MixinInterface.mc.field_71439_g.field_70125_A -= 5.0F;
            }

            if (Keyboard.isKeyDown(208)) {
               MixinInterface.mc.field_71439_g.field_70125_A += 5.0F;
            }

            if (Keyboard.isKeyDown(205)) {
               MixinInterface.mc.field_71439_g.field_70177_z += 5.0F;
            }

            if (Keyboard.isKeyDown(203)) {
               MixinInterface.mc.field_71439_g.field_70177_z -= 5.0F;
            }

            if (MixinInterface.mc.field_71439_g.field_70125_A > 90.0F) {
               MixinInterface.mc.field_71439_g.field_70125_A = 90.0F;
            }

            if (MixinInterface.mc.field_71439_g.field_70125_A < -90.0F) {
               MixinInterface.mc.field_71439_g.field_70125_A = -90.0F;
            }
         }
      }
   }

   @SubscribeEvent
   public void onUseItem(LivingEntityUseItemEvent event) {
      if (mode.getValue() == 1 && !this.sneaking) {
         MixinInterface.mc.field_71439_g.field_71174_a.func_147297_a(new CPacketEntityAction(MixinInterface.mc.field_71439_g, Action.START_SNEAKING));
         this.sneaking = true;
      }
   }

   @SubscribeEvent
   public void onInputUpdate(InputUpdateEvent event) {
      if (mode.getValue() == 0 && MixinInterface.mc.field_71439_g.func_184587_cr() && !MixinInterface.mc.field_71439_g.func_184218_aH()) {
         event.getMovementInput().field_78902_a *= 5.0F;
         event.getMovementInput().field_192832_b *= 5.0F;
      }
   }
}
