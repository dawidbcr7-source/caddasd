package dev.zyron.client.modules.utility;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import dev.zyron.client.utils.TextUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
public final class CoordinateHudModule extends HudModule {
 public CoordinateHudModule(){super("Coordinate HUD","Detailed position: XYZ, chunk, dimension and facing.",Category.UTILITY,0,0xFFA78BFA);}
 private String l1(){if(mc.player==null)return "XYZ -";return String.format("XYZ %.1f / %.1f / %.1f",mc.player.getX(),mc.player.getY(),mc.player.getZ());}
 private String l2(){if(mc.player==null)return "Chunk -";BlockPos c=mc.player.chunkPosition();return "Chunk "+c.getX()+", "+c.getZ()+"  "+TextUtil.cap(mc.player.getDirection().getName());}
 private String l3(){return mc.level==null?"":"Dim "+mc.level.dimension().location();}
 @Override public float width(){return Math.max(text(l1()),Math.max(text(l2()),text(l3())))+4;} @Override public float height(){return 31;}
 @Override public void draw(GuiGraphics g,float pt){str(g,l1(),0,0,color());str(g,l2(),0,11,color());str(g,l3(),0,22,color());}
}
