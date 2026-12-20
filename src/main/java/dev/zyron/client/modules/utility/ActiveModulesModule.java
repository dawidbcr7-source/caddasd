package dev.zyron.client.modules.utility;
import dev.zyron.client.ZyronClient;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import dev.zyron.client.modules.Module;
import net.minecraft.client.gui.GuiGraphics;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
public final class ActiveModulesModule extends HudModule {
 public ActiveModulesModule(){super("Active Modules","ArrayList-style list of every enabled module.",Category.UTILITY,0,0xFFC4B5FD);}
 private List<Module> active(){List<Module> o=new ArrayList<>();for(Module m:ZyronClient.get().modules().enabled())if(m!=this)o.add(m);o.sort(Comparator.comparingInt((Module m)->text(m.getName())).reversed());return o;}
 @Override public float width(){int w=30;for(Module m:active())w=Math.max(w,text(m.getName()));return w+4;}
 @Override public float height(){return Math.max(10,active().size()*11);}
 @Override public void draw(GuiGraphics g,float pt){int y=0;for(Module m:active()){str(g,m.getName(),0,y,color());y+=11;}if(active().isEmpty())str(g,"No modules",0,0,color());}
}
