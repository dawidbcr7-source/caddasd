package dev.zyron.client.settings;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
public final class NumberSetting extends Setting<Double> {
 private final double min,max,step;
 public NumberSetting(String name,double value,double min,double max,double step){super(name,clamp(value,min,max));this.min=min;this.max=max;this.step=step;}
 public static double clamp(double v,double a,double b){return Math.max(a,Math.min(b,v));}
 public double min(){return min;} public double max(){return max;} public double step(){return step;}
 public void setClamped(double v){set(clamp(Math.round(v/step)*step,min,max));}
 public String type(){return "number";}
 public JsonElement toJson(){return new JsonPrimitive(get());}
 public void fromJson(JsonElement e){if(e.isJsonPrimitive())setClamped(e.getAsDouble());}
}
