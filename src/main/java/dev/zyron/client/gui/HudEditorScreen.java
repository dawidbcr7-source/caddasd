package dev.zyron.client.gui;
import dev.zyron.client.ZyronClient;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.hud.HudPosition;
import dev.zyron.client.modules.Module;
import dev.zyron.client.utils.ColorUtil;
import dev.zyron.client.utils.MathUtil;
import dev.zyron.client.utils.RenderUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;
import java.util.ArrayList;
import java.util.List;
public final class HudEditorScreen extends Screen {
 private HudModule dragged=null,hovered=null; private float dragOffX,dragOffY;
 public HudEditorScreen(){super(Component.literal("ZYRON HUD Editor"));}
 private List<HudModule> elements(){List<HudModule> o=new ArrayList<>();for(Module m:ZyronClient.get().modules().getAll())if(m instanceof HudModule h)o.add(h);return o;}
 @Override public void renderBackground(GuiGraphics g,int mx,int my,float pt){g.fill(0,0,width,height,0xB0080510);}
 @Override public void render(GuiGraphics g,int mx,int my,float pt){
 hovered=null;
 for(HudModule h:elements()){HudPosition p=ZyronClient.get().hud().pos(h.getName());float[] o=p.origin(width,height);float x=o[0]+p.ox,y=o[1]+p.oy,w=h.width()*h.scale(),hh=h.height()*h.scale();boolean hov=mx>=x&&mx<=x+w&&my>=y&&my<=y+hh;if(hov)hovered=h;float alpha=h.isEnabled()?1f:0.35f;ZyronClient.get().hud().drawElement(g,h,width,height,pt,alpha,true);RenderUtil.border(g,(int)x-2,(int)y-2,(int)w+4,(int)hh+4,ColorUtil.withAlpha(hov?Theme.PRIMARY:Theme.BORDER,Math.round(255*alpha)));}
 RenderUtil.roundedPanel(g,8,height-58,250,50,0xE0171126);RenderUtil.border(g,8,height-58,250,50,Theme.BORDER);
 g.drawString(font,"HUD EDITOR",16,height-50,Theme.PRIMARY,false);g.drawString(font,"Drag to move | Wheel: scale | Right-click: toggle",16,height-38,Theme.MUTED,false);g.drawString(font,"R: reset hovered | ESC: save & close",16,height-26,Theme.MUTED,false);
 if(hovered!=null)g.drawString(font,hovered.getName()+"  scale "+String.format("%.1f",hovered.scale()),16,height-70,Theme.HIGHLIGHT,false);
 if(dragged!=null){HudPosition p=ZyronClient.get().hud().pos(dragged.getName());p.anchor=HudPosition.Anchor.TOP_LEFT;p.ox=MathUtil.clamp((float)mx-dragOffX,0,width-dragged.width()*dragged.scale());p.oy=MathUtil.clamp((float)my-dragOffY,0,height-dragged.height()*dragged.scale());}
 }
 @Override public boolean mouseClicked(MouseButtonInfo info,double mx,double my){
 if(info.button()==0&&hovered!=null){dragged=hovered;HudPosition p=ZyronClient.get().hud().pos(hovered.getName());float[] o=p.origin(width,height);dragOffX=(float)mx-(o[0]+p.ox);dragOffY=(float)my-(o[1]+p.oy);return true;}
 if(info.button()==1&&hovered!=null){hovered.toggle();return true;}
 return super.mouseClicked(info,mx,my);
 }
 @Override public boolean mouseReleased(MouseButtonInfo info){if(dragged!=null){dragged=null;ZyronClient.get().config().markDirty();ZyronClient.get().config().saveActive();}return super.mouseReleased(info);}
 @Override public boolean mouseScrolled(double mx,double my,double sx,double sy){if(hovered!=null){hovered.scale().setClamped(hovered.scale()+sy*0.1);ZyronClient.get().config().markDirty();return true;}return super.mouseScrolled(mx,my,sx,sy);}
 @Override public boolean keyPressed(KeyEvent event){int key=event.key();if(key==GLFW.GLFW_KEY_R&&hovered!=null){ZyronClient.get().hud().setPos(hovered.getName(),new HudPosition());hovered.scale().setClamped(1.0);ZyronClient.get().config().markDirty();return true;}if(key==GLFW.GLFW_KEY_ESCAPE||key==GLFW.GLFW_KEY_RIGHT_SHIFT){ZyronClient.get().config().saveActive();minecraft.setScreen(null);return true;}return super.keyPressed(event);}
 @Override public boolean isPauseScreen(){return false;}
}
