package dev.zyron.client.hud;
import dev.zyron.client.modules.Category;
import dev.zyron.client.modules.Module;
import dev.zyron.client.settings.BooleanSetting;
import dev.zyron.client.settings.ColorSetting;
import dev.zyron.client.settings.NumberSetting;
import net.minecraft.client.gui.GuiGraphics;
public abstract class HudModule extends Module {
 protected final NumberSetting scale,opacity; protected final ColorSetting color; protected final BooleanSetting background;
 protected HudModule(String n,String d,Category c,int k,int col){super(n,d,c,k);scale=getSettings().num("Scale",1.0,0.5,3.0,0.1);opacity=getSettings().num("Opacity",100,10,100,5);color=getSettings().color("Color",col);background=getSettings().bool("Background",true);}
 public abstract float width(); public abstract float height(); public abstract void draw(GuiGraphics g,float pt);
 public boolean movable(){return true;}
 public float scale(){return scale.get().floatValue();} public float opacity(){return opacity.get().floatValue()/100f;} public int color(){return color.get();} public boolean background(){return background.get();}
 protected int text(String s){return mc.font.width(s);}
 protected void str(GuiGraphics g,String s,float x,float y,int c){g.drawString(mc.font,s,(int)x,(int)y,c,false);}
}
