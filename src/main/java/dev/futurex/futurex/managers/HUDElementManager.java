package dev.futurex.futurex.managers;

import com.google.common.collect.Lists;
import dev.futurex.futurex.gui.hud.element.HUDElement;
import dev.futurex.futurex.gui.hud.element.elements.ActiveModules;
import dev.futurex.futurex.gui.hud.element.elements.Armor;
import dev.futurex.futurex.gui.hud.element.elements.CombatInfo;
import dev.futurex.futurex.gui.hud.element.elements.Coordinates;
import dev.futurex.futurex.gui.hud.element.elements.Crystal;
import dev.futurex.futurex.gui.hud.element.elements.Direction;
import dev.futurex.futurex.gui.hud.element.elements.EXP;
import dev.futurex.futurex.gui.hud.element.elements.FPS;
import dev.futurex.futurex.gui.hud.element.elements.Inventory;
import dev.futurex.futurex.gui.hud.element.elements.LagNotifier;
import dev.futurex.futurex.gui.hud.element.elements.Notifications;
import dev.futurex.futurex.gui.hud.element.elements.Ping;
import dev.futurex.futurex.gui.hud.element.elements.PlayerViewer;
import dev.futurex.futurex.gui.hud.element.elements.PotionEffects;
import dev.futurex.futurex.gui.hud.element.elements.Server;
import dev.futurex.futurex.gui.hud.element.elements.Speed;
import dev.futurex.futurex.gui.hud.element.elements.TPS;
import dev.futurex.futurex.gui.hud.element.elements.TabGUI;
import dev.futurex.futurex.gui.hud.element.elements.TextRadar;
import dev.futurex.futurex.gui.hud.element.elements.Time;
import dev.futurex.futurex.gui.hud.element.elements.Totem;
import dev.futurex.futurex.gui.hud.element.elements.WaterMark;
import dev.futurex.futurex.gui.hud.element.elements.Welcomer;
import dev.futurex.futurex.gui.main.GUIScreen;
import dev.futurex.futurex.gui.main.HUDScreen;
import dev.futurex.futurex.gui.main.WindowScreen;
import dev.futurex.futurex.mixin.MixinInterface;
import java.util.ArrayList;
import java.util.List;
import net.minecraftforge.client.event.RenderGameOverlayEvent.Text;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class HUDElementManager implements MixinInterface {
   static List<HUDElement> components = Lists.newArrayList(
      new HUDElement[]{
         new ActiveModules(),
         new Armor(),
         new CombatInfo(),
         new Coordinates(),
         new Crystal(),
         new Direction(),
         new EXP(),
         new FPS(),
         new Inventory(),
         new LagNotifier(),
         new Notifications(),
         new Ping(),
         new PlayerViewer(),
         new PotionEffects(),
         new Server(),
         new Speed(),
         new TabGUI(),
         new TextRadar(),
         new Time(),
         new Totem(),
         new TPS(),
         new WaterMark(),
         new Welcomer()
      }
   );

   public HUDElementManager() {
      MinecraftForge.EVENT_BUS.register(this);
   }

   public static List<HUDElement> getComponents() {
      return components;
   }

   public static HUDElement getComponentByName(String name) {
      return components.stream().filter(component -> component.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
   }

   public static HUDElement getComponentByClass(Class<?> clazz) {
      return components.stream().filter(component -> component.getClass().equals(clazz)).findFirst().orElse(null);
   }

   public static List<HUDElement> getElementsInCategory(HUDElement.Category cat) {
      List<HUDElement> module = new ArrayList<>();

      for (HUDElement m : components) {
         if (m.category.equals(cat)) {
            module.add(m);
         }
      }

      return module;
   }

   @SubscribeEvent
   public void onRender2D(Text event) {
      if (!(mc.field_71462_r instanceof HUDScreen) && !(mc.field_71462_r instanceof GUIScreen) && !(mc.field_71462_r instanceof WindowScreen)) {
         for (HUDElement component : components) {
            if (component.isDrawn()) {
               try {
                  component.renderElement();
               } catch (Exception var5) {
                  var5.printStackTrace();
               }
            }
         }
      }
   }
}
