package dev.zyron.client.modules.movement;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import net.minecraft.client.gui.GuiGraphics;
public final class JumpCounterModule extends HudModule {
 private int jumps=0; private boolean wasGround=true;
 public JumpCounterModule(){super("Jump Counter","Counts jumps performed since the module was enabled.",Category.MOVEMENT,0,0xFFC4B5FD);}
 @Override protected void onEnable(){jumps=0;wasGround=true;}
 @Override public void onTick(){if(mc.player==null)return;boolean ground=mc.player.onGround();if(wasGround&&!ground&&mc.player.getDeltaMovement().y>0)jumps++;wasGround=ground;}
 private String label(){return "Jumps "+jumps;} @Override public float width(){return text(label())+4;} @Override public float height(){return 10;}
 @Override public void draw(GuiGraphics g,float pt){str(g,label(),0,0,color());}
}
