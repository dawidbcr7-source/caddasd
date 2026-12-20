package dev.zyron.client.settings;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
public final class ColorSetting extends Setting<Integer> {
 public ColorSetting(String name,int argb){super(name,argb);}
 public String type(){return "color";}
 public JsonElement toJson(){return new JsonPrimitive(get());}
 public void fromJson(JsonElement e){if(e.isJsonPrimitive())set(e.getAsInt());}
}
