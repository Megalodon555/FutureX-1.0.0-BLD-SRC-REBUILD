package dev.futurex.futurex;

import dev.futurex.futurex.gui.click.Frame;
import dev.futurex.futurex.gui.hud.HUDFrame;
import dev.futurex.futurex.gui.window.Window;
import dev.futurex.futurex.managers.CapeManager;
import dev.futurex.futurex.managers.CommandManager;
import dev.futurex.futurex.managers.CrystalManager;
import dev.futurex.futurex.managers.GearManager;
import dev.futurex.futurex.managers.HUDElementManager;
import dev.futurex.futurex.managers.ModuleManager;
import dev.futurex.futurex.managers.ReloadManager;
import dev.futurex.futurex.managers.RotationManager;
import dev.futurex.futurex.managers.SwitchManager;
import dev.futurex.futurex.managers.TickManager;
import dev.futurex.futurex.managers.config.ConfigManagerJSON;
import dev.futurex.futurex.managers.social.enemy.EnemyManager;
import dev.futurex.futurex.managers.social.friend.FriendManager;
import dev.futurex.futurex.util.render.FontUtil;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.Mod.Instance;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.Display;

@Mod(
   modid = "futurex",
   name = "FutureX",
   version = "1.0.0",
   acceptedMinecraftVersions = "[1.12.2]"
)
public class FutureX {
   public static final String MODID = "futurex";
   public static final String CLIENTNAME = "FutureX";
   public static final String VERSION = "1.0.0";
   public static String NAME = "FutureX";
   public static final Logger LOGGER = LogManager.getLogger("FutureX");
   public static ModuleManager moduleManager;
   public static CommandManager commandManager;
   public static FriendManager friendManager;
   public static EnemyManager enemyManager;
   public static HUDElementManager componentManager;
   public static RotationManager rotationManager;
   public static CrystalManager crystalManager;
   public static TickManager tickManager;
   public static FontUtil fontManager;
   public static CapeManager capeManager;
   public static ReloadManager reloadManager;
   public static GearManager gearManager;
   public static SwitchManager switchManager;
   @Instance
   private static FutureX INSTANCE;

   public FutureX() {
      INSTANCE = this;
   }

   @EventHandler
   public void init(FMLInitializationEvent event) {
      MinecraftForge.EVENT_BUS.register(this);
      (fontManager = new FontUtil()).load();
      LOGGER.info("Fonts Loaded!");
      moduleManager = new ModuleManager();
      LOGGER.info("Modules Initialized!");
      friendManager = new FriendManager();
      LOGGER.info("Friends System Initialized!");
      enemyManager = new EnemyManager();
      LOGGER.info("Enemy System Initialized!");
      componentManager = new HUDElementManager();
      LOGGER.info("HUD System Initialized!");
      Runtime.getRuntime().addShutdownHook(new Thread(() -> {
         ConfigManagerJSON.saveConfig();
         LOGGER.info("Saving Config!");
      }));
      LOGGER.info("Config System Saved!");
      ConfigManagerJSON.loadConfig();
      LOGGER.info("Config System Loaded!");
      Frame.createFrames();
      LOGGER.info("ClickGUI Frames Initialized!");
      Window.createWindows();
      LOGGER.info("ClickGUI Windows Initialized!");
      HUDFrame.createHUDFrames();
      LOGGER.info("HUD Frames Initialized!");
      commandManager = new CommandManager();
      LOGGER.info("Commands Initialized!");
      rotationManager = new RotationManager();
      LOGGER.info("Client Rotations Initialized!");
      crystalManager = new CrystalManager();
      LOGGER.info("AutoCrystal Manager Initialized!");
      tickManager = new TickManager();
      LOGGER.info("Tick System Initialized!");
      reloadManager = new ReloadManager();
      LOGGER.info("Reload System Initialized!");
      gearManager = new GearManager();
      LOGGER.info("Gear Tracking System Initialized!");
      switchManager = new SwitchManager();
      LOGGER.info("Switching System Initialized!");
   }

   @EventHandler
   public void postInit(FMLPostInitializationEvent event) {
      capeManager = new CapeManager();
      LOGGER.info("Cape System Initialized!");
      Display.setTitle(NAME + " v1.0.0");
      LOGGER.info("Changed Display Name!");
   }
}
