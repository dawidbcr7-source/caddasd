package dev.zyron.client.settings;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
public final class ModuleSettings {
 private final Map<String,Setting<?>> map=new LinkedHashMap<>();
 public <S extends Setting<?>> S add(S s){map.put(s.getName(),s);return s;}
 public BooleanSetting bool(String n,boolean v){return add(new BooleanSetting(n,v));}
 public NumberSetting num(String n,double v,double a,double b,double s){return add(new NumberSetting(n,v,a,b,s));}
 public ModeSetting mode(String n,String v,List<String> m){return add(new ModeSetting(n,v,m));}
 public ColorSetting color(String n,int v){return add(new ColorSetting(n,v));}
 public KeybindSetting key(String n,int v){return add(new KeybindSetting(n,v));}
 public List<Setting<?>> all(){return new ArrayList<>(map.values());}
 public Setting<?> byName(String n){return map.get(n);}
}
