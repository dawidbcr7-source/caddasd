package dev.zyron.client.modules.render;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.hud.HudPosition;
import dev.zyron.client.modules.Category;
import dev.zyron.client.settings.BooleanSetting;
import dev.zyron.client.settings.NumberSetting;
import dev.zyron.client.ZyronClient;
import net.minecraft.client.gui.GuiGraphics;
public final class CustomCrosshairModule extends HudModule {
 private final NumberSetting gap,length,thick; private final BooleanSetting dot;
 public CustomCrosshairModule(){super("Custom Crosshair","Vector crosshair overlay drawn over the vanilla reticle.",Category.RENDER,0,0xFFC4B5FD);gap=getSettings().num("Gap",3,0,10,1);length=getSettings().num("Length",5,1,12,1);thick=getSettings().num("Thickness",1,1,4,1);dot=getSettings().bool("Center Dot",true);}
 @Override public boolean movable(){return false;}
 @Override protected void onEnable(){ZyronClient.get().hud().setPos(getName(),new HudPosition(HudPosition.Anchor.CENTER,-span()/2f,-span()/2f));}
 private int span(){return (int)((gap.get()+length.get())*2+4);}
 @Override public float width(){return span();} @Override public float height(){return span();}
 @Override public void draw(GuiGraphics g,float pt){int c=span()/2,ga=gap.get().intValue(),le=length.get().intValue(),t=thick.get().intValue(),col=color();g.fill(c-ga-le,c-t/2,c-ga,c+t/2,col);g.fill(c+ga,c-t/2,c+ga+le,c+t/2,col);g.fill(c-t/2,c-ga-le,c+t/2,c-ga,col);g.fill(c-t/2,c+ga,c+t/2,c+ga+le,col);if(dot.get())g.fill(c-t/2,c-t/2,c+t/2+1,c+t/2+1,col);}
}
