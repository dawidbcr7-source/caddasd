package dev.zyron.client.settings;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.List;
public final class ModeSetting extends Setting<String> {
 private final List<String> modes;
 public ModeSetting(String name,String value,List<String> modes){super(name,value);this.modes=modes;}
 public List<String> modes(){return modes;}
 public void cycle(){int i=modes.indexOf(get());set(modes.get((i+1)%modes.size()));}
 public String type(){return "mode";}
 public JsonElement toJson(){return new JsonPrimitive(get());}
 public void fromJson(JsonElement e){if(e.isJsonPrimitive()&&modes.contains(e.getAsString()))set(e.getAsString());}
}
