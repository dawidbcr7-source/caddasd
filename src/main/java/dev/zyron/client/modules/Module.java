package dev.zyron.client.modules;
import dev.zyron.client.ZyronClient;
import dev.zyron.client.settings.KeybindSetting;
import dev.zyron.client.settings.ModuleSettings;
import net.minecraft.client.Minecraft;
public abstract class Module {
 protected static final Minecraft mc=Minecraft.getInstance();
 private final String name,description; private final Category category; private final ModuleSettings settings=new ModuleSettings(); private final KeybindSetting keybind; private boolean enabled;
 protected Module(String name,String description,Category category,int defaultKey){this.name=name;this.description=description;this.category=category;this.keybind=settings.key("Keybind",defaultKey);}
 public String getName(){return name;} public String getDescription(){return description;} public Category getCategory(){return category;}
 public ModuleSettings getSettings(){return settings;} public KeybindSetting getKeybind(){return keybind;} public boolean isEnabled(){return enabled;}
 public void toggle(){setEnabled(!enabled);}
 public void setEnabled(boolean state){if(enabled==state)return;enabled=state;try{if(state)onEnable();else onDisable();}catch(Exception e){ZyronClient.LOG.error("[ZYRON] Module {} callback failed",name,e);}if(ZyronClient.get()!=null&&ZyronClient.get().config()!=null)ZyronClient.get().config().saveActive();}
 protected void onEnable(){} protected void onDisable(){} public void onTick(){} public void onFrame(float partialTick){}
}
