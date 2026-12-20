package dev.zyron.client;
import dev.zyron.client.config.ConfigManager;
import dev.zyron.client.events.ClientEvents;
import dev.zyron.client.gui.Theme;
import dev.zyron.client.hud.HudManager;
import dev.zyron.client.modules.ModuleManager;
import dev.zyron.client.modules.ModuleRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
public final class ZyronClient implements ClientModInitializer {
 public static final String MOD_ID="zyron"; public static final String NAME="ZYRON CLIENT"; public static final String VERSION="0.1.0";
 public static final Logger LOG=LoggerFactory.getLogger("Zyron");
 private static ZyronClient instance; private ModuleManager moduleManager; private ConfigManager configManager; private HudManager hudManager; private long startTime;
 @Override public void onInitializeClient(){
 instance=this; startTime=System.currentTimeMillis();
 LOG.info("[ZYRON] Initializing {} v{}",NAME,VERSION);
 moduleManager=new ModuleManager(); hudManager=new HudManager(); ModuleRegistry.registerAll(moduleManager);
 configManager=new ConfigManager(FabricLoader.getInstance().getConfigDir().resolve("zyron")); configManager.loadActive(); Theme.applyFromConfig(); ClientEvents.register();
 LOG.info("[ZYRON] Ready: {} modules registered",moduleManager.getAll().size());
 }
 public static ZyronClient get(){return instance;}
 public ModuleManager modules(){return moduleManager;}
 public ConfigManager config(){return configManager;}
 public HudManager hud(){return hudManager;}
 public long sessionStart(){return startTime;}
}
