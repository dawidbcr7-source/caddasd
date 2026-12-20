package dev.zyron.client.modules;
import dev.zyron.client.ZyronClient;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
public final class ModuleManager {
 private final Map<String,Module> modules=new LinkedHashMap<>();
 public void register(Module m){String k=m.getName().toLowerCase(Locale.ROOT);if(modules.containsKey(k)){ZyronClient.LOG.warn("[ZYRON] Duplicate module ignored: {}",m.getName());return;}modules.put(k,m);}
 public Module byName(String n){return n==null?null:modules.get(n.toLowerCase(Locale.ROOT));}
 public List<Module> getAll(){return List.copyOf(modules.values());}
 public List<Module> byCategory(Category c){List<Module> o=new ArrayList<>();for(Module m:modules.values())if(m.getCategory()==c)o.add(m);return o;}
 public List<Module> search(String q){if(q==null||q.isBlank())return getAll();String s=q.toLowerCase(Locale.ROOT).trim();List<Module> o=new ArrayList<>();for(Module m:modules.values())if(m.getName().toLowerCase(Locale.ROOT).contains(s)||m.getDescription().toLowerCase(Locale.ROOT).contains(s))o.add(m);return o;}
 public List<Module> enabled(){List<Module> o=new ArrayList<>();for(Module m:modules.values())if(m.isEnabled())o.add(m);return o;}
 public void enable(String n){Module m=byName(n);if(m!=null)m.setEnabled(true);}
 public void disable(String n){Module m=byName(n);if(m!=null)m.setEnabled(false);}
 public void tickEnabled(){for(Module m:modules.values()){if(!m.isEnabled())continue;try{m.onTick();}catch(Exception e){ZyronClient.LOG.error("[ZYRON] tick {}",m.getName(),e);}}}
 public void frameEnabled(float pt){for(Module m:modules.values()){if(!m.isEnabled())continue;try{m.onFrame(pt);}catch(Exception e){ZyronClient.LOG.error("[ZYRON] frame {}",m.getName(),e);}}}
}
