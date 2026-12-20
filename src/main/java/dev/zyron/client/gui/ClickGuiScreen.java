package dev.zyron.client.gui;
import dev.zyron.client.ZyronClient;
import dev.zyron.client.modules.Category;
import dev.zyron.client.modules.Module;
import dev.zyron.client.settings.BooleanSetting;
import dev.zyron.client.settings.ColorSetting;
import dev.zyron.client.settings.KeybindSetting;
import dev.zyron.client.settings.ModeSetting;
import dev.zyron.client.settings.NumberSetting;
import dev.zyron.client.settings.Setting;
import dev.zyron.client.utils.ColorUtil;
import dev.zyron.client.utils.MathUtil;
import dev.zyron.client.utils.RenderUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;
import java.util.List;
public final class ClickGuiScreen extends Screen {
 private static final int SIDEBAR=118,CARD_H=40,ROW_H=16,GAP=6;
 private Category category=Category.COMBAT; private EditBox search; private float scroll=0,openAnim=0,closeAnim=0;
 private boolean closing=false,settingsOpen=false; private String expanded=null,keyCapture=null; private NumberSetting sliderDrag=null; private int sliderX,sliderW; private final float[] catHover=new float[Category.values().length]; private String ownerName="";
 public ClickGuiScreen(){super(Component.literal("ZYRON CLIENT"));}
 private int panelX(){return (width-560)/2;} private int panelY(){return (height-360)/2;} private int panelW(){return Math.min(560,width-20);} private int panelH(){return Math.min(360,height-20);}
 @Override protected void init(){int px=panelX(),py=panelY();search=new EditBox(font,px+SIDEBAR+14,py+34,panelW()-SIDEBAR-28,16,Component.literal("Search"));search.setMaxLength(48);search.setBordered(false);search.setTextColor(Theme.TEXT);search.setHint(Component.literal("Search modules..."));search.setResponder(s->scroll=0);addRenderableWidget(search);setFocused(search);}
 @Override public void renderBackground(GuiGraphics g,int mx,int my,float pt){g.fill(0,0,width,height,ColorUtil.multiplyAlpha(0xFF080510,0.72f*openAnim));}
 @Override public void render(GuiGraphics g,int mx,int my,float pt){
 if(!closing)openAnim=MathUtil.clamp(openAnim+pt*0.12f,0,1);else closeAnim=MathUtil.clamp(closeAnim+pt*0.16f,0,1);
 float anim=MathUtil.easeOutCubic(closing?1-closeAnim:openAnim);
 if(closing&&closeAnim>=1){minecraft.setScreen(null);return;}
 int px=panelX(),py=panelY(),pw=panelW(),ph=panelH();
 g.pose().pushPose();float sc=0.92f+0.08f*anim;g.pose().translate(px+pw/2f,py+ph/2f,0);g.pose().scale(sc,sc,1f);g.pose().translate(-(px+pw/2f),-(py+ph/2f),0);
 int alpha=Math.round(255*anim);
 RenderUtil.roundedPanel(g,px,py,pw,ph,ColorUtil.withAlpha(Theme.BG,alpha));RenderUtil.border(g,px,py,pw,ph,ColorUtil.withAlpha(Theme.BORDER,alpha));RenderUtil.rect(g,px,py,SIDEBAR,ph,ColorUtil.withAlpha(Theme.BG2,alpha));
 g.drawString(font,"ZYRON",px+14,py+14,ColorUtil.withAlpha(Theme.PRIMARY,alpha),false);g.drawString(font,"CLIENT v"+ZyronClient.VERSION,px+14,py+26,ColorUtil.withAlpha(Theme.MUTED,alpha),false);
 Category[] cats=Category.values();
 for(int i=0;i<cats.length;i++){int by=py+52+i*26;boolean sel=cats[i]==category&&!settingsOpen;boolean hov=mx>=px+8&&mx<=px+SIDEBAR-8&&my>=by&&my<=by+22;catHover[i]=MathUtil.lerp(catHover[i],hov||sel?1:0,0.25f);int bg=ColorUtil.lerp(Theme.BG2,Theme.PANEL_HOVER,catHover[i]);RenderUtil.roundedPanel(g,px+8,by,SIDEBAR-16,22,ColorUtil.withAlpha(bg,alpha));if(sel)RenderUtil.rect(g,px+8,by,2,22,ColorUtil.withAlpha(Theme.PRIMARY,alpha));g.drawString(font,cats[i].display(),px+18,by+7,ColorUtil.withAlpha(sel?Theme.TEXT:Theme.MUTED,alpha),false);}
 int sy=py+ph-30;boolean shov=mx>=px+8&&mx<=px+SIDEBAR-8&&my>=sy&&my<=sy+22;RenderUtil.roundedPanel(g,px+8,sy,SIDEBAR-16,22,ColorUtil.withAlpha(shov?Theme.PANEL_HOVER:Theme.PANEL,alpha));g.drawString(font,"Settings",px+18,sy+7,ColorUtil.withAlpha(Theme.SECONDARY,alpha),false);
 int cx=px+SIDEBAR+14;g.drawString(font,settingsOpen?"Settings":category.display(),cx,py+14,ColorUtil.withAlpha(Theme.TEXT,alpha),false);
 RenderUtil.roundedPanel(g,search.getX(),search.getY()-2,search.getWidth()+4,20,ColorUtil.withAlpha(Theme.PANEL,alpha));search.render(g,mx,my,pt);
 int listTop=py+60,listBottom=py+ph-12,listH=listBottom-listTop;g.enableScissor(cx-4,listTop,px+pw-8,listBottom);
 if(settingsOpen)renderSettings(g,cx,listTop,mx,my,alpha);else renderModules(g,cx,listTop,listH,mx,my,alpha);
 g.disableScissor();g.pose().popPose();
 }
 private List<Module> visible(){String q=search.getValue();return q==null||q.isBlank()?ZyronClient.get().modules().byCategory(category):ZyronClient.get().modules().search(q);}
 private void renderModules(GuiGraphics g,int cx,int top,int listH,int mx,int my,int alpha){
 List<Module> mods=visible();int y=top-(int)scroll;int cardW=panelW()-SIDEBAR-28;
 for(Module m:mods){int h=CARD_H+(expanded!=null&&expanded.equals(m.getName())?m.getSettings().all().size()*ROW_H+8:0);
 if(y+h>=top&&y<=top+listH){boolean hov=mx>=cx&&mx<=cx+cardW&&my>=y&&my<=y+CARD_H;RenderUtil.roundedPanel(g,cx,y,cardW,h,ColorUtil.withAlpha(hov?Theme.PANEL_HOVER:Theme.PANEL,alpha));RenderUtil.border(g,cx,y,cardW,h,ColorUtil.withAlpha(Theme.BORDER,alpha));
 g.drawString(font,m.getName(),cx+10,y+8,ColorUtil.withAlpha(Theme.TEXT,alpha),false);g.drawString(font,m.getDescription(),cx+10,y+22,ColorUtil.withAlpha(Theme.MUTED,alpha),false);
 int tx=cx+cardW-34,ty=y+10;RenderUtil.roundedPanel(g,tx,ty,26,14,ColorUtil.withAlpha(m.isEnabled()?Theme.PRIMARY:Theme.BORDER,alpha));RenderUtil.rect(g,m.isEnabled()?tx+14:tx+2,ty+2,10,10,ColorUtil.withAlpha(Theme.TEXT,alpha));
 if(expanded!=null&&expanded.equals(m.getName())){int ry=y+CARD_H+2;for(Setting<?> s:m.getSettings().all()){renderRow(g,s,cx+10,ry,cardW-20,mx,my,alpha);ry+=ROW_H;}}}
 y+=h+GAP;}
 int total=y+(int)scroll-top;float max=Math.max(0,total-listH);scroll=MathUtil.clamp(scroll,0,max);
 }
 private void renderRow(GuiGraphics g,Setting<?> s,int x,int y,int w,int mx,int my,int alpha){
 g.drawString(font,s.getName(),x,y+3,ColorUtil.withAlpha(Theme.MUTED,alpha),false);int rx=x+w-90;
 if(s instanceof BooleanSetting b){RenderUtil.roundedPanel(g,rx,y,26,12,ColorUtil.withAlpha(b.get()?Theme.PRIMARY:Theme.BORDER,alpha));RenderUtil.rect(g,b.get()?rx+15:rx+1,y+1,10,10,ColorUtil.withAlpha(Theme.TEXT,alpha));}
 else if(s instanceof NumberSetting n){RenderUtil.rect(g,rx,y+5,80,3,ColorUtil.withAlpha(Theme.BORDER,alpha));float f=(float)((n.get()-n.min())/(n.max()-n.min()));RenderUtil.rect(g,rx,y+5,(int)(80*f),3,ColorUtil.withAlpha(Theme.PRIMARY,alpha));g.drawString(font,String.format("%.1f",n.get()),rx+84,y+1,ColorUtil.withAlpha(Theme.TEXT,alpha),false);}
 else if(s instanceof ModeSetting mo){g.drawString(font,mo.get(),rx,y+3,ColorUtil.withAlpha(Theme.SECONDARY,alpha),false);}
 else if(s instanceof ColorSetting c){RenderUtil.rect(g,rx,y+1,40,10,c.get());RenderUtil.border(g,rx,y+1,40,10,ColorUtil.withAlpha(Theme.BORDER,alpha));}
 else if(s instanceof KeybindSetting k){String label=keyCapture!=null&&keyCapture.equals(ownerName)?"...":keyName(k.get());g.drawString(font,label,rx,y+3,ColorUtil.withAlpha(Theme.HIGHLIGHT,alpha),false);}
 }
 private static String keyName(int code){if(code==GLFW.GLFW_KEY_UNKNOWN)return "None";String n=GLFW.glfwGetKeyName(code,0);return n!=null?n.toUpperCase():"KEY "+code;}
 private void renderSettings(GuiGraphics g,int cx,int top,int mx,int my,int alpha){
 g.drawString(font,"Theme primary",cx,top+4,ColorUtil.withAlpha(Theme.TEXT,alpha),false);
 int[] presets={0xFF8B5CF6,0xFFA78BFA,0xFF6D28D9,0xFF9333EA,0xFF7C3AED,0xFFC026D3};
 for(int i=0;i<presets.length;i++){int sx=cx+i*30,sy=top+20;RenderUtil.rect(g,sx,sy,24,16,presets[i]);if(Theme.PRIMARY==presets[i])RenderUtil.border(g,sx-1,sy-1,26,18,ColorUtil.withAlpha(Theme.TEXT,alpha));}
 g.drawString(font,"Profile: "+ZyronClient.get().config().activeProfile(),cx,top+52,ColorUtil.withAlpha(Theme.SECONDARY,alpha),false);
 g.drawString(font,"Click a swatch to change the accent color.",cx,top+72,ColorUtil.withAlpha(Theme.MUTED,alpha),false);
 }
 @Override public boolean mouseClicked(MouseButtonInfo info,double mx,double my){
 int button=info.button();int px=panelX(),py=panelY(),pw=panelW(),ph=panelH();
 if(button==0){Category[] cats=Category.values();for(int i=0;i<cats.length;i++){int by=py+52+i*26;if(mx>=px+8&&mx<=px+SIDEBAR-8&&my>=by&&my<=by+22){category=cats[i];settingsOpen=false;scroll=0;return true;}}
 int sy=py+ph-30;if(mx>=px+8&&mx<=px+SIDEBAR-8&&my>=sy&&my<=sy+22){settingsOpen=!settingsOpen;return true;}
 if(settingsOpen){int cx=px+SIDEBAR+14,top=py+60;int[] presets={0xFF8B5CF6,0xFFA78BFA,0xFF6D28D9,0xFF9333EA,0xFF7C3AED,0xFFC026D3};for(int i=0;i<presets.length;i++){int sx=cx+i*30,syy=top+20;if(mx>=sx&&mx<=sx+24&&my>=syy&&my<=syy+16){Theme.PRIMARY=presets[i];ZyronClient.get().config().setThemePrimary(presets[i]);return true;}}return super.mouseClicked(info,mx,my);}
 int cx=px+SIDEBAR+14,top=py+60,cardW=pw-SIDEBAR-28,y=top-(int)scroll;
 for(Module m:visible()){int h=CARD_H+(expanded!=null&&expanded.equals(m.getName())?m.getSettings().all().size()*ROW_H+8:0);
 if(mx>=cx&&mx<=cx+cardW&&my>=y&&my<=y+h){if(my<=y+CARD_H){int tx=cx+cardW-34;if(mx>=tx&&mx<=tx+26){m.toggle();return true;}expanded=expanded!=null&&expanded.equals(m.getName())?null:m.getName();return true;}else{int ry=y+CARD_H+2;for(Setting<?> s:m.getSettings().all()){if(my>=ry&&my<=ry+ROW_H){handleRow(s,m,cx+10,ry,cardW-20,(int)mx);return true;}ry+=ROW_H;}}}
 y+=h+GAP;}}
 return super.mouseClicked(info,mx,my);
 }
 private void handleRow(Setting<?> s,Module m,int x,int y,int w,int mx){int rx=x+w-90;
 if(s instanceof BooleanSetting b){b.toggle();ZyronClient.get().config().markDirty();}
 else if(s instanceof NumberSetting n){sliderDrag=n;sliderX=rx;sliderW=80;applySlider(mx);}
 else if(s instanceof ModeSetting mo){mo.cycle();ZyronClient.get().config().markDirty();}
 else if(s instanceof ColorSetting c){int[] p={0xFF8B5CF6,0xFFA78BFA,0xFFC4B5FD,0xFFF5F3FF,0xFF22D3EE,0xFF34D399,0xFFFBBF24,0xFFF87171};int idx=0;for(int i=0;i<p.length;i++)if(p[i]==c.get())idx=i;c.set(p[(idx+1)%p.length]);ZyronClient.get().config().markDirty();}
 else if(s instanceof KeybindSetting){keyCapture=m.getName();ownerName=m.getName();}
 }
 private void applySlider(double mx){if(sliderDrag==null)return;float f=MathUtil.clamp((float)((mx-sliderX)/sliderW),0,1);sliderDrag.setClamped(sliderDrag.min()+f*(sliderDrag.max()-sliderDrag.min()));ZyronClient.get().config().markDirty();}
 @Override public boolean mouseReleased(MouseButtonInfo info){sliderDrag=null;return super.mouseReleased(info);}
 @Override public boolean mouseDragged(MouseButtonInfo info,double mx,double my,double dx,double dy){if(sliderDrag!=null){applySlider(mx);return true;}return super.mouseDragged(info,mx,my,dx,dy);}
 @Override public boolean mouseScrolled(double mx,double my,double sx,double sy){scroll=MathUtil.clamp(scroll-(float)(sy*18),0,4000);return true;}
 @Override public boolean keyPressed(KeyEvent event){int key=event.key();
 if(keyCapture!=null){Module m=ZyronClient.get().modules().byName(keyCapture);if(m!=null){int code=(key==GLFW.GLFW_KEY_ESCAPE||key==GLFW.GLFW_KEY_BACKSPACE)?GLFW.GLFW_KEY_UNKNOWN:key;m.getKeybind().set(code);ZyronClient.get().config().markDirty();}keyCapture=null;return true;}
 if(key==GLFW.GLFW_KEY_RIGHT_SHIFT||key==GLFW.GLFW_KEY_ESCAPE){closing=true;return true;}
 return super.keyPressed(event);
 }
 @Override public boolean isPauseScreen(){return false;}
}
