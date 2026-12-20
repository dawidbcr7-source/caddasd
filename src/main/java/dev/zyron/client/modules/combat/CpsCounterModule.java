package dev.zyron.client.modules.combat;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import dev.zyron.client.settings.ModeSetting;
import dev.zyron.client.utils.ClickTracker;
import net.minecraft.client.gui.GuiGraphics;
import java.util.List;
public final class CpsCounterModule extends HudModule {
 private final ClickTracker left=new ClickTracker(),right=new ClickTracker(); private final ModeSetting mode;
 public CpsCounterModule(){super("CPS Counter","Live clicks-per-second for left and right mouse buttons.",Category.COMBAT,0,0xFFC4B5FD);mode=getSettings().mode("Display","Both",List.of("Both","Left","Right"));}
 @Override public void onFrame(float pt){left.update(mc.options.keyAttack.isDown());right.update(mc.options.keyUse.isDown());}
 @Override protected void onDisable(){left.reset();right.reset();}
 private String label(){return switch(mode.get()){case "Left"->"CPS "+left.cps();case "Right"->"CPS "+right.cps();default->"CPS "+left.cps()+" | "+right.cps();};}
 @Override public float width(){return text(label())+4;} @Override public float height(){return 10;}
 @Override public void draw(GuiGraphics g,float pt){str(g,label(),0,0,color());}
}
