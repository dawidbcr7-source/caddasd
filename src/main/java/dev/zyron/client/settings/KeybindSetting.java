package dev.zyron.client.settings;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
public final class KeybindSetting extends Setting<Integer> {
 public KeybindSetting(String name,int glfwKey){super(name,glfwKey);}
 public String type(){return "key";}
 public JsonElement toJson(){return new JsonPrimitive(get());}
 public void fromJson(JsonElement e){if(e.isJsonPrimitive())set(e.getAsInt());}
}
