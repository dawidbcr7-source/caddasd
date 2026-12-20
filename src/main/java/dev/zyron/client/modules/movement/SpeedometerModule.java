package dev.zyron.client.modules.movement;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import dev.zyron.client.settings.BooleanSetting;
import dev.zyron.client.utils.MathUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.phys.Vec3;
public final class SpeedometerModule extends HudModule {
 private double speed=0,peak=0; private final BooleanSetting showPeak;
 public SpeedometerModule(){super("Speedometer","Current horizontal speed in blocks/second with peak hold.",Category.MOVEMENT,0,0xFFA78BFA);showPeak=getSettings().bool("Show Peak",true);}
 @Override public void onFrame(float pt){if(mc.player==null)return;Vec3 d=mc.player.getDeltaMovement();double inst=Math.sqrt(d.x*d.x+d.z*d.z)*20.0;speed=MathUtil.lerp((float)speed,(float)inst,0.3f);peak=Math.max(peak,speed);}
 @Override protected void onDisable(){peak=0;}
 private String l1(){return String.format("%.2f m/s",speed);} private String l2(){return String.format("Peak %.2f",peak);}
 @Override public float width(){return Math.max(text(l1()),showPeak.get()?text(l2()):0)+4;} @Override public float height(){return showPeak.get()?20:10;}
 @Override public void draw(GuiGraphics g,float pt){str(g,l1(),0,0,color());if(showPeak.get())str(g,l2(),0,11,color());}
}
