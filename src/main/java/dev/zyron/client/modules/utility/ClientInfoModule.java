package dev.zyron.client.modules.utility;
import dev.zyron.client.ZyronClient;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import net.minecraft.client.gui.GuiGraphics;
public final class ClientInfoModule extends HudModule {
 public ClientInfoModule(){super("Client Info","Client name, version and Minecraft version.",Category.UTILITY,0,0xFF8B5CF6);}
 private String label(){return "ZYRON "+ZyronClient.VERSION+" | MC 1.21.11";}
 @Override public float width(){return text(label())+4;} @Override public float height(){return 10;}
 @Override public void draw(GuiGraphics g,float pt){str(g,label(),0,0,color());}
}
