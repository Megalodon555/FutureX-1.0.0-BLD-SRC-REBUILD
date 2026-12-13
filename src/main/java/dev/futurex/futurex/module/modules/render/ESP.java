package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.managers.ColorManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.module.modules.render.esp.ESPMode;
import dev.futurex.futurex.module.modules.render.esp.modes.CSGO;
import dev.futurex.futurex.module.modules.render.esp.modes.Glow;
import dev.futurex.futurex.module.modules.render.esp.modes.Outline;
import dev.futurex.futurex.module.modules.render.esp.modes.TwoD;
import dev.futurex.futurex.module.modules.render.esp.modes.Wireframe;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.mode.Mode;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.world.EntityUtil;
import java.awt.Color;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class ESP extends Module {
   public static Mode mode = new Mode("Mode", "Outline", "Glow", "2D", "CS:GO", "Wireframe", "Shader");
   public static Checkbox players = new Checkbox("Players", true);
   public static ColorPicker playerPicker = new ColorPicker(players, "Player Picker", new Color(215, 46, 46));
   public static Checkbox animals = new Checkbox("Animals", true);
   public static ColorPicker animalPicker = new ColorPicker(animals, "Animal Picker", new Color(0, 200, 0));
   public static Checkbox mobs = new Checkbox("Mobs", true);
   public static ColorPicker mobsPicker = new ColorPicker(mobs, "Mob Picker", new Color(131, 19, 199));
   public static Checkbox items = new Checkbox("Items", true);
   public static ColorPicker itemsPicker = new ColorPicker(items, "Item Picker", new Color(199, 196, 19));
   public static Checkbox vehicles = new Checkbox("Vehicles", true);
   public static ColorPicker vehiclePicker = new ColorPicker(vehicles, "Vehicle Picker", new Color(199, 103, 19));
   public static Checkbox crystals = new Checkbox("Crystals", true);
   public static ColorPicker crystalPicker = new ColorPicker(crystals, "Crystal Picker", new Color(199, 19, 139, 255));
   public static Checkbox xqz = new Checkbox("XQZ", false);
   public static ColorPicker xqzPicker = new ColorPicker(xqz, "XQZ Picker", new Color(19, 70, 199, 255));
   public static Slider lineWidth = new Slider("Width", 0.0, 2.5, 5.0, 1);
   public static ESPMode espMode;
   public static ColorManager colorManager = new ColorManager();

   public ESP() {
      super("ESP", Module.Category.RENDER, "Highlights entities");
   }

   @Override
   public void setup() {
      this.addSetting(mode);
      this.addSetting(players);
      this.addSetting(animals);
      this.addSetting(mobs);
      this.addSetting(items);
      this.addSetting(vehicles);
      this.addSetting(crystals);
      this.addSetting(xqz);
      this.addSetting(lineWidth);
   }

   @Override
   public void onUpdate() {
      if (!this.nullCheck()) {
         colorManager.registerAbstractColor(EntityOtherPlayerMP.class, playerPicker.getColor());
         colorManager.registerAbstractColorList(EntityUtil.getPassives(), animalPicker.getColor());
         colorManager.registerAbstractColorList(EntityUtil.getHostiles(), mobsPicker.getColor());
         colorManager.registerAbstractColor(EntityItem.class, itemsPicker.getColor());
         colorManager.registerAbstractColorList(EntityUtil.getVehicles(), vehiclePicker.getColor());
         colorManager.registerAbstractColor(EntityEnderCrystal.class, crystalPicker.getColor());
         colorManager.registerColor("XQZ", xqzPicker.getColor());
         colorManager.registerColor("Friend", Color.CYAN);
         switch (mode.getValue()) {
            case 0:
               espMode = new Outline();
               break;
            case 1:
               espMode = new Glow();
               break;
            case 2:
               espMode = new TwoD();
               break;
            case 3:
               espMode = new CSGO();
               break;
            case 4:
               espMode = new Wireframe();
         }

         if (mode.getValue() == 1) {
            ShaderGroup outlineShaderGroup = MixinInterface.mc.field_71438_f.field_174991_A;
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent eventRender) {
      if (!this.nullCheck()) {
         try {
            espMode.drawESP();
            espMode.drawESPOverlay(eventRender);
         } catch (Exception var3) {
         }
      }
   }

   @Override
   public String getHUDData() {
      return " " + mode.getMode(mode.getValue());
   }
}
