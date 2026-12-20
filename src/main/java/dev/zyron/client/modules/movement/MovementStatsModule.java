package dev.zyron.client.modules.movement;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.phys.Vec3;
public final class MovementStatsModule extends HudModule {
 private double distance=0,maxSpeed=0,speedSum=0; private long samples=0,sprintTicks=0; private Vec3 last=null;
 public MovementStatsModule(){super("Movement Stats","Distance travelled, average/max speed and sprint time.",Category.MOVEMENT,0,0xFFA78BFA);}
 @Override protected void onEnable(){distance=0;maxSpeed=0;speedSum=0;samples=0;sprintTicks=0;last=null;}
 @Override public void onTick(){if(mc.player==null)return;Vec3 p=mc.player.position();if(last!=null){double dx=p.x-last.x,dz=p.z-last.z;distance+=Math.sqrt(dx*dx+dz*dz);}last=p;Vec3 d=mc.player.getDeltaMovement();double sp=Math.sqrt(d.x*d.x+d.z*d.z)*20;maxSpeed=Math.max(maxSpeed,sp);speedSum+=sp;samples++;if(mc.player.isSprinting())sprintTicks++;}
 private String l1(){return String.format("Dist %.0fm  Max %.1f",distance,maxSpeed);} private String l2(){return String.format("Avg %.1f  Sprint %ds",samples==0?0:speedSum/samples,sprintTicks/20);}
 @Override public float width(){return Math.max(text(l1()),text(l2()))+4;} @Override public float height(){return 20;}
 @Override public void draw(GuiGraphics g,float pt){str(g,l1(),0,0,color());str(g,l2(),0,11,color());}
}
