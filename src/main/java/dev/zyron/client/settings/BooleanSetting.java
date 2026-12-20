package dev.zyron.client.settings;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
public final class BooleanSetting extends Setting<Boolean> {
 public BooleanSetting(String name, boolean value){super(name,value);}
 public void toggle(){set(!get());}
 public String type(){return "bool";}
 public JsonElement toJson(){return new JsonPrimitive(get());}
 public void fromJson(JsonElement e){if(e.isJsonPrimitive())set(e.getAsBoolean());}
}
