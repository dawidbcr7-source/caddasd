package dev.zyron.client.modules.utility;
import dev.zyron.client.ZyronClient;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import dev.zyron.client.utils.TextUtil;
import net.minecraft.client.gui.GuiGraphics;
public final class SessionTimerModule extends HudModule {
 public SessionTimerModule(){super("Session Timer","Time elapsed since the client started.",Category.UTILITY,0,0xFFC4B5FD);}
 private String label(){return "Session "+TextUtil.clock(System.currentTimeMillis()-ZyronClient.get().sessionStart());}
 @Override public float width(){return text(label())+4;} @Override public float height(){return 10;}
 @Override public void draw(GuiGraphics g,float pt){str(g,label(),0,0,color());}
}
