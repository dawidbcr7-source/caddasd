package dev.zyron.client.modules.combat;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import dev.zyron.client.utils.ClickTracker;
import dev.zyron.client.utils.TextUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.LivingEntity;
public final class CombatSessionStatsModule extends HudModule {
 private final ClickTracker tracker=new ClickTracker(); private boolean down=false; private int hits=0,peak=0; private long start=System.currentTimeMillis();
 public CombatSessionStatsModule(){super("Combat Session","Session clicks, peak CPS and client-side hit estimates.",Category.COMBAT,0,0xFFC4B5FD);}
 @Override protected void onEnable(){start=System.currentTimeMillis();hits=0;peak=0;tracker.reset();}
 @Override public void onFrame(float pt){boolean d=mc.options.keyAttack.isDown();if(d&&!down&&mc.crosshairPickEntity instanceof LivingEntity)hits++;down=d;tracker.update(d);peak=Math.max(peak,tracker.cps());}
 private String l1(){return "Clicks "+tracker.total()+"  Peak "+peak;} private String l2(){return "Hits "+hits+"  Time "+TextUtil.clock(System.currentTimeMillis()-start);}
 @Override public float width(){return Math.max(text(l1()),text(l2()))+4;} @Override public float height(){return 20;}
 @Override public void draw(GuiGraphics g,float pt){str(g,l1(),0,0,color());str(g,l2(),0,11,color());}
}
