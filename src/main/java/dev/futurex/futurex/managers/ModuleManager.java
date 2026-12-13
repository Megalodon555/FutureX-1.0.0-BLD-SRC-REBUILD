package dev.futurex.futurex.managers;

import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.module.modules.bot.Milo;
import dev.futurex.futurex.module.modules.client.Baritone;
import dev.futurex.futurex.module.modules.client.Capes;
import dev.futurex.futurex.module.modules.client.ClickGUI;
import dev.futurex.futurex.module.modules.client.ClientFont;
import dev.futurex.futurex.module.modules.client.Colors;
import dev.futurex.futurex.module.modules.client.Console;
import dev.futurex.futurex.module.modules.client.HUD;
import dev.futurex.futurex.module.modules.client.Social;
import dev.futurex.futurex.module.modules.combat.AimBot;
import dev.futurex.futurex.module.modules.combat.AntiCrystal;
import dev.futurex.futurex.module.modules.combat.Aura;
import dev.futurex.futurex.module.modules.combat.AutoArmor;
import dev.futurex.futurex.module.modules.combat.AutoBed;
import dev.futurex.futurex.module.modules.combat.AutoCity;
import dev.futurex.futurex.module.modules.combat.AutoCrystal;
import dev.futurex.futurex.module.modules.combat.AutoTotem;
import dev.futurex.futurex.module.modules.combat.AutoTrap;
import dev.futurex.futurex.module.modules.combat.Burrow;
import dev.futurex.futurex.module.modules.combat.Criticals;
import dev.futurex.futurex.module.modules.combat.HoleFill;
import dev.futurex.futurex.module.modules.combat.Offhand;
import dev.futurex.futurex.module.modules.combat.QuickBow;
import dev.futurex.futurex.module.modules.combat.QuickEXP;
import dev.futurex.futurex.module.modules.combat.Quiver;
import dev.futurex.futurex.module.modules.combat.SelfTrap;
import dev.futurex.futurex.module.modules.combat.Surround;
import dev.futurex.futurex.module.modules.combat.Trigger;
import dev.futurex.futurex.module.modules.combat.Web;
import dev.futurex.futurex.module.modules.misc.AntiAFK;
import dev.futurex.futurex.module.modules.misc.AntiPacketKick;
import dev.futurex.futurex.module.modules.misc.AutoDisconnect;
import dev.futurex.futurex.module.modules.misc.AutoFish;
import dev.futurex.futurex.module.modules.misc.BuildHeight;
import dev.futurex.futurex.module.modules.misc.ChatLogger;
import dev.futurex.futurex.module.modules.misc.ChatSuffix;
import dev.futurex.futurex.module.modules.misc.ColoredText;
import dev.futurex.futurex.module.modules.misc.EnableMessage;
import dev.futurex.futurex.module.modules.misc.FakeGameMode;
import dev.futurex.futurex.module.modules.misc.FakePlayer;
import dev.futurex.futurex.module.modules.misc.MiddleClickFriend;
import dev.futurex.futurex.module.modules.misc.Notifier;
import dev.futurex.futurex.module.modules.misc.Portal;
import dev.futurex.futurex.module.modules.misc.SkinBlinker;
import dev.futurex.futurex.module.modules.misc.StashFinder;
import dev.futurex.futurex.module.modules.misc.Timer;
import dev.futurex.futurex.module.modules.movement.AirJump;
import dev.futurex.futurex.module.modules.movement.Anchor;
import dev.futurex.futurex.module.modules.movement.AntiLevitation;
import dev.futurex.futurex.module.modules.movement.AntiVoid;
import dev.futurex.futurex.module.modules.movement.AutoJump;
import dev.futurex.futurex.module.modules.movement.AutoWalk;
import dev.futurex.futurex.module.modules.movement.BoatFlight;
import dev.futurex.futurex.module.modules.movement.ElytraFlight;
import dev.futurex.futurex.module.modules.movement.Flight;
import dev.futurex.futurex.module.modules.movement.HighJump;
import dev.futurex.futurex.module.modules.movement.IceSpeed;
import dev.futurex.futurex.module.modules.movement.Jesus;
import dev.futurex.futurex.module.modules.movement.NoFall;
import dev.futurex.futurex.module.modules.movement.NoSlow;
import dev.futurex.futurex.module.modules.movement.Parkour;
import dev.futurex.futurex.module.modules.movement.ReverseStep;
import dev.futurex.futurex.module.modules.movement.RotationLock;
import dev.futurex.futurex.module.modules.movement.SafeWalk;
import dev.futurex.futurex.module.modules.movement.Scaffold;
import dev.futurex.futurex.module.modules.movement.Speed;
import dev.futurex.futurex.module.modules.movement.Sprint;
import dev.futurex.futurex.module.modules.movement.Step;
import dev.futurex.futurex.module.modules.movement.Velocity;
import dev.futurex.futurex.module.modules.movement.WebTeleport;
import dev.futurex.futurex.module.modules.player.AutoMine;
import dev.futurex.futurex.module.modules.player.Blink;
import dev.futurex.futurex.module.modules.player.ExtraSlots;
import dev.futurex.futurex.module.modules.player.FastPlace;
import dev.futurex.futurex.module.modules.player.HandProgress;
import dev.futurex.futurex.module.modules.player.LiquidInteract;
import dev.futurex.futurex.module.modules.player.NoEntityTrace;
import dev.futurex.futurex.module.modules.player.NoRotate;
import dev.futurex.futurex.module.modules.player.PacketEat;
import dev.futurex.futurex.module.modules.player.Reach;
import dev.futurex.futurex.module.modules.player.Rubberband;
import dev.futurex.futurex.module.modules.player.SpeedMine;
import dev.futurex.futurex.module.modules.player.Swing;
import dev.futurex.futurex.module.modules.render.BlockHighlight;
import dev.futurex.futurex.module.modules.render.BreakESP;
import dev.futurex.futurex.module.modules.render.CityESP;
import dev.futurex.futurex.module.modules.render.CrossHairs;
import dev.futurex.futurex.module.modules.render.CustomFOV;
import dev.futurex.futurex.module.modules.render.ESP;
import dev.futurex.futurex.module.modules.render.FullBright;
import dev.futurex.futurex.module.modules.render.HoleESP;
import dev.futurex.futurex.module.modules.render.ItemPreview;
import dev.futurex.futurex.module.modules.render.NameTags;
import dev.futurex.futurex.module.modules.render.NoBob;
import dev.futurex.futurex.module.modules.render.NoRender;
import dev.futurex.futurex.module.modules.render.Skeleton;
import dev.futurex.futurex.module.modules.render.SkyColor;
import dev.futurex.futurex.module.modules.render.StorageESP;
import dev.futurex.futurex.module.modules.render.Tracers;
import dev.futurex.futurex.module.modules.render.Trajectories;
import dev.futurex.futurex.module.modules.render.VoidESP;
import dev.futurex.futurex.module.modules.render.Weather;
import dev.futurex.futurex.util.client.color.ThemeColor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.ClientTickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.ServerTickEvent;
import org.lwjgl.input.Keyboard;

public class ModuleManager implements MixinInterface {
   static List<Module> modules = Arrays.asList(
      new Baritone(),
      new Capes(),
      new ClickGUI(),
      new Colors(),
      new Console(),
      new ClientFont(),
      new HUD(),
      new Social(),
      new AimBot(),
      new AntiCrystal(),
      new Aura(),
      new AutoArmor(),
      new AutoBed(),
      new AutoCity(),
      new AutoCrystal(),
      new AutoTotem(),
      new AutoTrap(),
      new Burrow(),
      new Criticals(),
      new HoleFill(),
      new Offhand(),
      new QuickBow(),
      new QuickEXP(),
      new Quiver(),
      new SelfTrap(),
      new Surround(),
      new Trigger(),
      new Web(),
      new AutoMine(),
      new Blink(),
      new ExtraSlots(),
      new FastPlace(),
      new HandProgress(),
      new LiquidInteract(),
      new NoEntityTrace(),
      new NoRotate(),
      new PacketEat(),
      new Reach(),
      new Rubberband(),
      new SpeedMine(),
      new Swing(),
      new AntiAFK(),
      new AntiPacketKick(),
      new AutoDisconnect(),
      new AutoFish(),
      new BuildHeight(),
      new ChatLogger(),
      new ChatSuffix(),
      new ColoredText(),
      new EnableMessage(),
      new FakeGameMode(),
      new FakePlayer(),
      new MiddleClickFriend(),
      new Notifier(),
      new Portal(),
      new SkinBlinker(),
      new StashFinder(),
      new Timer(),
      new AirJump(),
      new Anchor(),
      new AntiLevitation(),
      new AntiVoid(),
      new AutoJump(),
      new AutoWalk(),
      new BoatFlight(),
      new ElytraFlight(),
      new Flight(),
      new HighJump(),
      new IceSpeed(),
      new Jesus(),
      new NoFall(),
      new NoSlow(),
      new Parkour(),
      new ReverseStep(),
      new RotationLock(),
      new SafeWalk(),
      new Scaffold(),
      new Speed(),
      new Sprint(),
      new Step(),
      new Velocity(),
      new WebTeleport(),
      new BlockHighlight(),
      new BreakESP(),
      new CityESP(),
      new CrossHairs(),
      new CustomFOV(),
      new ESP(),
      new FullBright(),
      new HoleESP(),
      new ItemPreview(),
      new NameTags(),
      new NoBob(),
      new NoRender(),
      new Skeleton(),
      new SkyColor(),
      new StorageESP(),
      new Tracers(),
      new Trajectories(),
      new VoidESP(),
      new Weather(),
      new Milo()
   );

   public ModuleManager() {
      MinecraftForge.EVENT_BUS.register(this);
   }

   public static List<Module> getModules() {
      return new ArrayList<>(modules);
   }

   public static List<Module> getModulesInCategory(Module.Category cat) {
      List<Module> module = new ArrayList<>();

      for (Module m : modules) {
         if (m.getCategory().equals(cat)) {
            module.add(m);
         }
      }

      return module;
   }

   public static Module getModuleByName(String name) {
      return modules.stream().filter(module -> module.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
   }

   public static Module getModuleByClass(Class<?> clazz) {
      return modules.stream().filter(module -> module.getClass().equals(clazz)).findFirst().orElse(null);
   }

   @SubscribeEvent
   public void onTick(ClientTickEvent event) {
      onUpdate();
      keyListen();
      ThemeColor.updateColors();
   }

   @SubscribeEvent
   public void onFastTick(TickEvent event) {
      onFastUpdate();
   }

   @SubscribeEvent
   public void onServerTick(ServerTickEvent event) {
      onServerUpdate();
   }

   public static void onUpdate() {
      for (Module m : modules) {
         try {
            if (m.isEnabled()) {
               m.onUpdate();
            }
         } catch (Exception var3) {
            var3.printStackTrace();
         }
      }
   }

   public static void onFastUpdate() {
      for (Module m : modules) {
         try {
            if (m.isEnabled()) {
               m.onFastUpdate();
            }
         } catch (Exception var3) {
            var3.printStackTrace();
         }
      }
   }

   public static void onServerUpdate() {
      for (Module m : modules) {
         try {
            if (m.isEnabled()) {
               m.onServerUpdate();
            }
         } catch (Exception var3) {
            var3.printStackTrace();
         }
      }
   }

   public static void keyListen() {
      if (mc.field_71462_r == null) {
         for (Module m : modules) {
            try {
               if (Keyboard.isKeyDown(0) || Keyboard.isKeyDown(0)) {
                  return;
               }

               if (Keyboard.isKeyDown(m.getKeybind().func_151463_i()) && !m.isKeyDown) {
                  m.isKeyDown = true;
                  m.toggle();
               } else if (!Keyboard.isKeyDown(m.getKeybind().func_151463_i())) {
                  m.isKeyDown = false;
               }
            } catch (Exception var3) {
            }
         }
      }
   }
}
