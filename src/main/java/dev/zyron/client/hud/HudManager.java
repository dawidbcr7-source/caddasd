package dev.zyron.client.hud;
import dev.zyron.client.ZyronClient;
import dev.zyron.client.modules.Module;
import dev.zyron.client.utils.ColorUtil;
import dev.zyron.client.utils.RenderUtil;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import java.util.HashMap;
import java.util.Map;
public final class HudManager {
 private final Map<String,HudPosition> positions=new HashMap<>();
 public HudPosition pos(String n){return positions.computeIfAbsent(n,k->new HudPosition());}
 public void setPos(String n,HudPosition p){positions.put(n,p);}
 public Map<String,HudPosition> all(){return positions;}
 private static final Minecraft mc=Minecraft.getInstance();
 public void render(GuiGraphics g,DeltaTracker delta){
 if(mc.options.hideGui||mc.player==null)return;
 float pt=delta.getGameTimeDeltaPartialTick(true);
 ZyronClient.get().modules().frameEnabled(pt);
 int sw=mc.getWindow().getGuiScaledWidth(),sh=mc.getWindow().getGuiScaledHeight();
 for(Module m:ZyronClient.get().modules().enabled())if(m instanceof HudModule h)drawElement(g,h,sw,sh,pt,h.opacity(),false);
 }
 public void drawElement(GuiGraphics g,HudModule h,int sw,int sh,float pt,float alpha,boolean editor){
 HudPosition p=pos(h.getName()); float[] o=p.origin(sw,sh); float x=o[0]+p.ox,y=o[1]+p.oy,s=h.scale(); float w=h.width()*s,hh=h.height()*s;
 x=Math.max(0,Math.min(sw-w,x)); y=Math.max(0,Math.min(sh-hh,y));
 g.pose().pushPose(); g.pose().translate(x,y,0); g.pose().scale(s,s,1f);
 if(h.background()&&!editor)RenderUtil.roundedPanel(g,-2,-2,(int)h.width()+4,(int)h.height()+4,ColorUtil.multiplyAlpha(0xC0100B1C,alpha*0.8f));
 try{h.draw(g,pt);}catch(Exception e){ZyronClient.LOG.error("[ZYRON] draw {}",h.getName(),e);}
 g.pose().popPose();
 }
}
