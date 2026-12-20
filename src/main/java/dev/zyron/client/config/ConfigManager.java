package dev.zyron.client.config;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.zyron.client.ZyronClient;
import dev.zyron.client.hud.HudPosition;
import dev.zyron.client.modules.Module;
import dev.zyron.client.settings.Setting;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class ConfigManager {
 private static final Gson GSON=new GsonBuilder().setPrettyPrinting().create();
 private final Path root,profiles,activeFile; private String activeProfile="default"; private int themePrimary=0xFF8B5CF6; private boolean dirty=false; private int autosaveTimer=0;
 public ConfigManager(Path root){this.root=root;this.profiles=root.resolve("profiles");this.activeFile=root.resolve("active_profile.txt");
 try{Files.createDirectories(profiles);if(Files.exists(activeFile)){String s=Files.readString(activeFile,StandardCharsets.UTF_8).trim();if(!s.isEmpty())activeProfile=sanitize(s);}}catch(IOException e){ZyronClient.LOG.error("[ZYRON] config dir init failed",e);}}
 private static String sanitize(String s){String c=s.replaceAll("[^a-zA-Z0-9_-]","_");return c.isEmpty()?"default":c;}
 public String activeProfile(){return activeProfile;} public int themePrimary(){return themePrimary;} public void setThemePrimary(int c){themePrimary=c;markDirty();}
 public List<String> listProfiles(){List<String> o=new ArrayList<>();try(var s=Files.list(profiles)){s.filter(p->p.toString().endsWith(".json")).forEach(p->{String n=p.getFileName().toString();o.add(n.substring(0,n.length()-5));});}catch(IOException ignored){}if(o.isEmpty())o.add("default");return o;}
 public void createProfile(String n){activeProfile=sanitize(n);saveActive();writeActivePointer();}
 public void deleteProfile(String n){String s=sanitize(n);if(s.equals("default"))return;try{Files.deleteIfExists(profiles.resolve(s+".json"));}catch(IOException ignored){}if(activeProfile.equals(s))switchProfile("default");}
 public void switchProfile(String n){saveActive();activeProfile=sanitize(n);loadActive();writeActivePointer();}
 private void writeActivePointer(){try{Files.writeString(activeFile,activeProfile,StandardCharsets.UTF_8);}catch(IOException ignored){}}
 public void markDirty(){dirty=true;}
 public void tickAutosave(){if(!dirty)return;if(++autosaveTimer>=40){autosaveTimer=0;dirty=false;saveActive();}}
 public JsonObject buildJson(){JsonObject r=new JsonObject();r.addProperty("configVersion",1);r.addProperty("client","ZYRON "+ZyronClient.VERSION);JsonObject t=new JsonObject();t.addProperty("primary",themePrimary);r.add("theme",t);
 JsonObject mods=new JsonObject();for(Module m:ZyronClient.get().modules().getAll()){JsonObject mo=new JsonObject();mo.addProperty("enabled",m.isEnabled());JsonObject st=new JsonObject();for(Setting<?> s:m.getSettings().all())st.add(s.getName(),s.toJson());mo.add("settings",st);mods.add(m.getName(),mo);}r.add("modules",mods);
 JsonObject hud=new JsonObject();for(Map.Entry<String,HudPosition> e:ZyronClient.get().hud().all().entrySet()){JsonObject ho=new JsonObject();ho.addProperty("anchor",e.getValue().anchor.name());ho.addProperty("ox",e.getValue().ox);ho.addProperty("oy",e.getValue().oy);hud.add(e.getKey(),ho);}r.add("hud",hud);return r;}
 public void saveActive(){try{Files.createDirectories(profiles);Path target=profiles.resolve(activeProfile+".json"),tmp=profiles.resolve(activeProfile+".json.tmp");Files.writeString(tmp,GSON.toJson(buildJson()),StandardCharsets.UTF_8);try{Files.move(tmp,target,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}catch(AtomicMoveNotSupportedException e){Files.move(tmp,target,StandardCopyOption.REPLACE_EXISTING);}writeActivePointer();}catch(Exception e){ZyronClient.LOG.error("[ZYRON] config save failed",e);}}
 public void loadActive(){Path target=profiles.resolve(activeProfile+".json");if(!Files.exists(target)){saveActive();return;}
 try{JsonObject r=JsonParser.parseString(Files.readString(target,StandardCharsets.UTF_8)).getAsJsonObject();
 if(r.has("theme")&&r.getAsJsonObject("theme").has("primary"))themePrimary=r.getAsJsonObject("theme").get("primary").getAsInt();
 if(r.has("modules")){JsonObject mods=r.getAsJsonObject("modules");for(Module m:ZyronClient.get().modules().getAll()){if(!mods.has(m.getName()))continue;JsonObject mo=mods.getAsJsonObject(m.getName());if(mo.has("settings")){JsonObject st=mo.getAsJsonObject("settings");for(Setting<?> s:m.getSettings().all())if(st.has(s.getName()))try{s.fromJson(st.get(s.getName()));}catch(Exception ignored){}}if(mo.has("enabled")&&mo.get("enabled").getAsBoolean())m.setEnabled(true);}}
 if(r.has("hud")){JsonObject hud=r.getAsJsonObject("hud");for(String key:hud.keySet())try{JsonObject ho=hud.getAsJsonObject(key);HudPosition p=new HudPosition();p.anchor=HudPosition.Anchor.valueOf(ho.get("anchor").getAsString());p.ox=ho.get("ox").getAsFloat();p.oy=ho.get("oy").getAsFloat();ZyronClient.get().hud().setPos(key,p);}catch(Exception ignored){}}
 }catch(Exception e){ZyronClient.LOG.error("[ZYRON] malformed config '{}', using defaults",activeProfile,e);}}
}
