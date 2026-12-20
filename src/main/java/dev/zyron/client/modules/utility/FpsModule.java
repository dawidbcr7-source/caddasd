package dev.zyron.client.modules.utility;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
public final class FpsModule extends HudModule {
 public FpsModule(){super("FPS Counter","Current frames per second with color thresholds.",Category.UTILITY,0,0xFF34D399);}
 private String label(){return Minecraft.getFps()+" FPS";}
 @Override public float width(){return text(label())+4;} @Override public float height(){return 10;}
 @Override public void draw(GuiGraphics g,float pt){int fps=Minecraft.getFps();int c=fps>=60?0xFF34D399:fps>=30?0xFFFBBF24:0xFFF87171;str(g,label(),0,0,c);}
}
