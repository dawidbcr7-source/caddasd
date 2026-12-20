package dev.zyron.client.modules.movement;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import dev.zyron.client.utils.RenderUtil;
import net.minecraft.client.gui.GuiGraphics;
public final class SprintStatusModule extends HudModule {
 public SprintStatusModule(){super("Sprint Status","Shows whether you are sprinting, sneaking or swimming.",Category.MOVEMENT,0,0xFF34D399);}
 private String state(){if(mc.player==null)return "IDLE";if(mc.player.isSprinting())return "SPRINTING";if(mc.player.isShiftKeyDown())return "SNEAKING";if(mc.player.isSwimming())return "SWIMMING";return "WALKING";}
 @Override public float width(){return text(state())+10;} @Override public float height(){return 12;}
 @Override public void draw(GuiGraphics g,float pt){String s=state();int c=s.equals("SPRINTING")?0xFF34D399:color();RenderUtil.rect(g,0,2,4,8,c);str(g,s,8,1,c);}
}
