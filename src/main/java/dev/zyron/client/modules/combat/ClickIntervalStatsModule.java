package dev.zyron.client.modules.combat;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import dev.zyron.client.utils.ClickTracker;
import net.minecraft.client.gui.GuiGraphics;
public final class ClickIntervalStatsModule extends HudModule {
 private final ClickTracker tracker=new ClickTracker();
 public ClickIntervalStatsModule(){super("Click Intervals","Average, min, max and jitter of your click intervals (ms).",Category.COMBAT,0,0xFFA78BFA);}
 @Override public void onFrame(float pt){tracker.update(mc.options.keyAttack.isDown());}
 @Override protected void onDisable(){tracker.reset();}
 private String l1(){return String.format("Avg %.0fms",tracker.avgInterval());} private String l2(){return String.format("Min %d  Max %d",tracker.minInterval(),tracker.maxInterval());} private String l3(){return String.format("Jitter %.1fms",tracker.stdDev());}
 @Override public float width(){return Math.max(text(l1()),Math.max(text(l2()),text(l3())))+4;} @Override public float height(){return 31;}
 @Override public void draw(GuiGraphics g,float pt){str(g,l1(),0,0,color());str(g,l2(),0,11,color());str(g,l3(),0,22,color());}
}
