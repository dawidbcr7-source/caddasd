package dev.zyron.client.modules.render;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import dev.zyron.client.utils.RenderUtil;
import net.minecraft.client.gui.GuiGraphics;
import java.util.ArrayList;
import java.util.List;
public final class StatusIndicatorsModule extends HudModule {
 public StatusIndicatorsModule(){super("Status Indicators","Colored chips for ground, sprint, sneak, swim and glide states.",Category.RENDER,0,0xFFC4B5FD);}
 private List<String[]> chips(){List<String[]> o=new ArrayList<>();if(mc.player==null)return o;if(mc.player.onGround())o.add(new String[]{"GND","34D399"});if(mc.player.isSprinting())o.add(new String[]{"SPR","A78BFA"});if(mc.player.isShiftKeyDown())o.add(new String[]{"SNK","C4B5FD"});if(mc.player.isSwimming())o.add(new String[]{"SWM","22D3EE"});if(mc.player.isFallFlying())o.add(new String[]{"GLD","FBBF24"});return o;}
 @Override public float width(){int w=0;for(String[] c:chips())w+=text(c[0])+10;return Math.max(w,20);} @Override public float height(){return 12;}
 @Override public void draw(GuiGraphics g,float pt){int x=0;for(String[] c:chips()){int col=Integer.parseInt(c[1],16)|0xFF000000;int w=text(c[0])+8;RenderUtil.roundedPanel(g,x,0,w,11,0xC0211633);str(g,c[0],x+4,2,col);x+=w+3;}}
}
