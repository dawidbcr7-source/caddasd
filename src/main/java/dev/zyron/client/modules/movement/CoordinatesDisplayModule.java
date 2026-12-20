package dev.zyron.client.modules.movement;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import net.minecraft.client.gui.GuiGraphics;
public final class CoordinatesDisplayModule extends HudModule {
 public CoordinatesDisplayModule(){super("Coordinates Display","Compact live X / Y / Z position readout.",Category.MOVEMENT,0,0xFFC4B5FD);}
 private String label(){if(mc.player==null)return "X - Y - Z -";return String.format("X %.0f  Y %.0f  Z %.0f",mc.player.getX(),mc.player.getY(),mc.player.getZ());}
 @Override public float width(){return text(label())+4;} @Override public float height(){return 10;}
 @Override public void draw(GuiGraphics g,float pt){str(g,label(),0,0,color());}
}
