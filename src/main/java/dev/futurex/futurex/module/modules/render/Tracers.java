package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.managers.ColorManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.render.RenderUtil;
import dev.futurex.futurex.util.world.EntityUtil;
import java.awt.Color;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Tracers extends Module {
   public static Checkbox players = new Checkbox("Players", true);
   public static ColorPicker playerPicker = new ColorPicker(players, "Player Picker", new Color(215, 46, 46));
   public static Checkbox animals = new Checkbox("Animals", true);
   public static ColorPicker animalPicker = new ColorPicker(animals, "Animal Picker", new Color(0, 200, 0));
   public static Checkbox mobs = new Checkbox("Mobs", true);
   public static ColorPicker mobsPicker = new ColorPicker(mobs, "Mob Picker", new Color(131, 19, 199));
   public static Checkbox items = new Checkbox("Items", true);
   public static ColorPicker itemsPicker = new ColorPicker(items, "Items Picker", new Color(199, 103, 19));
   public static Checkbox crystals = new Checkbox("Crystals", true);
   public static ColorPicker crystalPicker = new ColorPicker(crystals, "Crystal Picker", new Color(199, 19, 139));
   public static Slider lineWidth = new Slider("Line Width", 0.0, 0.75, 5.0, 2);
   ColorManager colorManager = new ColorManager();

   public Tracers() {
      super("Tracers", Module.Category.RENDER, "Draws a line to entities");
   }

   @Override
   public void setup() {
      this.addSetting(players);
      this.addSetting(animals);
      this.addSetting(mobs);
      this.addSetting(items);
      this.addSetting(crystals);
      this.addSetting(lineWidth);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent event) {
      if (!this.nullCheck()) {
         this.colorManager.registerAbstractColor(EntityOtherPlayerMP.class, playerPicker.getColor());
         this.colorManager.registerAbstractColorList(EntityUtil.getPassives(), animalPicker.getColor());
         this.colorManager.registerAbstractColorList(EntityUtil.getHostiles(), mobsPicker.getColor());
         this.colorManager.registerAbstractColor(EntityItem.class, itemsPicker.getColor());
         this.colorManager.registerAbstractColor(EntityEnderCrystal.class, crystalPicker.getColor());
         if (MixinInterface.mc.func_175598_ae().field_78733_k != null) {
            MixinInterface.mc
               .field_71441_e
               .field_72996_f
               .stream()
               .filter(entity -> MixinInterface.mc.field_71439_g != entity)
               .forEach(
                  entity -> {
                     Vec3d pos = EntityUtil.interpolateEntity(entity, event.getPartialTicks())
                        .func_178786_a(
                           MixinInterface.mc.func_175598_ae().field_78725_b,
                           MixinInterface.mc.func_175598_ae().field_78726_c,
                           MixinInterface.mc.func_175598_ae().field_78723_d
                        );
                     if (this.colorManager.abstractColorRegistry.containsKey(entity.getClass())) {
                        MixinInterface.mc.field_71460_t.func_78479_a(event.getPartialTicks(), 0);
                        Vec3d forward = new Vec3d(0.0, 0.0, 1.0)
                           .func_178789_a(-((float)Math.toRadians(MixinInterface.mc.field_71439_g.field_70125_A)))
                           .func_178785_b(-((float)Math.toRadians(MixinInterface.mc.field_71439_g.field_70177_z)));
                        RenderUtil.drawLine3D(
                           (float)forward.field_72450_a,
                           (float)forward.field_72448_b + MixinInterface.mc.field_71439_g.func_70047_e(),
                           (float)forward.field_72449_c,
                           (float)pos.field_72450_a,
                           (float)pos.field_72448_b,
                           (float)pos.field_72449_c,
                           (float)lineWidth.getValue(),
                           this.colorManager.abstractColorRegistry.get(entity.getClass())
                        );
                        MixinInterface.mc.field_71460_t.func_78479_a(event.getPartialTicks(), 0);
                     }
                  }
               );
         }
      }
   }
}
