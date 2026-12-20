package dev.zyron.client.modules.render;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import dev.zyron.client.utils.TextUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Direction;
public final class DirectionHudModule extends HudModule {
 public DirectionHudModule(){super("Direction HUD","Cardinal facing, axis and yaw angle.",Category.RENDER,0,0xFFA78BFA);}
 private String label(){if(mc.player==null)return "Facing -";Direction d=mc.player.getDirection();return TextUtil.cap(d.getName())+" ("+d.getAxis().getName()+")  "+Math.round(mc.player.getYHeadRot())+" deg";}
 @Override public float width(){return text(label())+4;} @Override public float height(){return 10;}
 @Override public void draw(GuiGraphics g,float pt){str(g,label(),0,0,color());}
}
